package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.video;

import X.C1301750js2;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface VideoApi {
    public static final C1301750js2 LIZ = C1301750js2.LIZ;

    @GET("https://aweme.snssdk.com/aweme/v1/multi/aweme/detail/")
    Observable<BatchDetailList> getVideosDetail(@Query("aweme_ids") String str);
}
