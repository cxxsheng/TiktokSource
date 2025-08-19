package com.ss.android.ugc.aweme.trends.network;

import X.C0G0K;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface TrendsDetailMusicCollectApiRx {
    public static final C0G0K LIZ = C0G0K.LIZ;

    @GET("/aweme/v1/music/collect/")
    Observable<BaseResponse> collectMusic(@Query("music_id") String str, @Query("action") Integer num, @Query("type") Integer num2, @Query("aweme_id") String str2);
}
