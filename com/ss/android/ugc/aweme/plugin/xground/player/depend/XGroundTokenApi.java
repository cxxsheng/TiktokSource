package com.ss.android.ugc.aweme.plugin.xground.player.depend;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface XGroundTokenApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
    }

    @GET("/cloud/gen_x_token")
    Observable<XGroundXTokenResponseV2> getToken(@Query(Constants.APP_ID) String str, @Query("device_id") String str2, @Query("game_id") String str3);
}
