package com.ss.android.ugc.aweme.miniapp.bdp.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.response.Response;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes30.dex */
public interface LiveShelfApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
    }

    @GET("/webcast/microapp/get/preset_card/")
    Observable<Response<GetPresetCardResponse>> getPresetCard(@Query(Constants.APP_ID) String str, @Query("schema") String str2, @Query("source_page") String str3);
}
