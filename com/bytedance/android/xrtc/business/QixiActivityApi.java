package com.bytedance.android.xrtc.business;

import X.C1857110yJm;
import com.ss.android.ugc.aweme.live.response.Response;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface QixiActivityApi {
    public static final C1857110yJm Companion = C1857110yJm.LIZ;

    public static final class EmptyResponse {
    }

    @POST("/magic/api/custom/dotask/watchlivetogether/")
    Observable<Response<EmptyResponse>> doAction(@Query("token") String str, @Query(MiPushMessage.KEY_EXTRA) String str2);
}
