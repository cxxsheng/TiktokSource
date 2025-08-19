package com.bytedance.ies.logic.model.api.request;

import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigAcquirerResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import io.reactivex.Single;

/* loaded from: classes42.dex */
public final class ProfileNaviUserConfigAcquirerRequest {
    public static final Api LIZ;

    public interface Api {
        @GET("/aweme/v1/virtual/character/data/")
        Single<ProfileNaviUserConfigAcquirerResponse> getUserConfig(@Query("other_uid_list") String str, @Query("other_sec_uid_list") String str2, @Query("source") int i);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        LIZ = (Api) CreativeNetworkFactory.LIZ(StringBuilderCache.release(sb), Api.class, 1012, null);
    }
}
