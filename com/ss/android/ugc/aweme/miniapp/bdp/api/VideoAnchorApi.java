package com.ss.android.ugc.aweme.miniapp.bdp.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;

/* loaded from: classes30.dex */
public interface VideoAnchorApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
    }

    @POST("/api/apps/share/pre_check")
    Observable<Response<VideoPreCheckResponse>> getVideoPreCheck(@Body VideoPreCheckRequest videoPreCheckRequest);
}
