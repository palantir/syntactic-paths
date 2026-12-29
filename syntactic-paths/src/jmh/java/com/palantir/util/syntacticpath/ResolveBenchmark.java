/*
 * (c) Copyright 2026 Palantir Technologies Inc. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.palantir.util.syntacticpath;

import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.annotations.Warmup;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
@Warmup(iterations = 2, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(1)
@Threads(Threads.MAX)
@State(Scope.Benchmark)
@SuppressWarnings({"designforextension", "NullAway"})
public class ResolveBenchmark {
    private final Path base = Paths.get("/test/foo/");
    private final Path relative = Paths.get("bar/baz");
    private final Path child = Paths.get("test/foo/bar");
    private final Path empty = Paths.get("");
    private final String deepInput = "dir/".repeat(64);
    private final Path deep = Paths.get(deepInput);

    @Benchmark
    public String resolveAndRender() {
        return Path.ROOT_PATH.resolve(child).toString();
    }

    @Benchmark
    public String resolveAndRenderDeep() {
        return Path.ROOT_PATH.resolve(deep).toString();
    }

    @Benchmark
    public Path resolve() {
        return base.resolve(relative);
    }

    @Benchmark
    public Path resolveEmpty() {
        return base.resolve(empty);
    }

    @Benchmark
    public Path toAbsolutePath() {
        return relative.toAbsolutePath();
    }

    @Benchmark
    public Path toAbsolutePathDeep() {
        return deep.toAbsolutePath();
    }

    @Benchmark
    public Path parseAndToAbsolutePathDeep() {
        return Paths.get(deepInput).toAbsolutePath();
    }
}
