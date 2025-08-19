package com.ss.android.ugc.aweme.feed.api;

import X.C2318308vy;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.feed.model.TopViewLiveInfo;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface FeedTopViewLiveApi {
    public static final C2318308vy LIZ = C2318308vy.LIZ;

    @GET("/aweme/v1/topview/live/")
    Observable<TopViewLiveInfo> getTopViewLiveInfo(@Query("sec_uid") String str, @Header("x-tt-request-tag") String str2);
}
