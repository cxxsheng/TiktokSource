package com.bytedance.ies.logic.model.api.request;

import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigUpdaterResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import io.reactivex.Single;

/* loaded from: classes42.dex */
public final class ProfileNaviUserConfigUpdaterRequest {
    public static final Api LIZ;

    public interface Api {
        @POST("/aweme/v1/virtual/character/submit/")
        Single<ProfileNaviUserConfigUpdaterResponse> updateUserConfig(@Query("config") String str, @Query("emotion_template_id") String str2, @Query("avatar_id") String str3, @Query("emotion_resource_id") String str4, @Query("auto_switch_avatar") Integer num, @Query("test_panel") Integer num2, @Query("enter_scene") String str5, @Query("test_resource_param") String str6);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        LIZ = (Api) CreativeNetworkFactory.LIZ(StringBuilderCache.release(sb), Api.class, 1012, null);
    }
}
