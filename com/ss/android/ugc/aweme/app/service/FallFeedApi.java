package com.ss.android.ugc.aweme.app.service;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes20.dex */
public interface FallFeedApi {
    @GET("/aweme/v2/content/consume/fall/feed/cold_start")
    Observable<ColdStartResponse> fetchClodStart();
}
