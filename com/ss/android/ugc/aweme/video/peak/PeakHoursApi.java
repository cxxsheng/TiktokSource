package com.ss.android.ugc.aweme.video.peak;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.playerkit.peak.PeakResponse;

/* loaded from: classes21.dex */
public final class PeakHoursApi {
    public static final IRetrofit LIZ = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").addConverterFactory(GsonConverterFactory.create()).build();

    public interface RealApi {
        @GET("/aweme/v2/player/settings")
        ListenableFuture<PeakResponse> obtainPeakInfo(@Header("x-tt-request-tag") String str, @Query("scene_list") String str2);
    }
}
