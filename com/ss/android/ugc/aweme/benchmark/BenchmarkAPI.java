package com.ss.android.ugc.aweme.benchmark;

import bolts.Task;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* loaded from: classes54.dex */
public interface BenchmarkAPI {
    @GET("/aweme/v1/device/benchmark/")
    Task<String> getBenchmarks(@Header("x-tt-request-tag") String str);
}
