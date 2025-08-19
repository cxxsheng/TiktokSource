package com.bytedance.ies.logic.model.api.request;

import X.C963230b42;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import io.reactivex.Single;

/* loaded from: classes42.dex */
public final class ProfileNaviUserStuffListRequest {
    public static final Api LIZ;

    public interface Api {
        @POST("/aweme/v1/virtual/avatar/stuff")
        Single<C963230b42> getUserStuffList(@Query("categories") String str, @Query("options") String str2);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        LIZ = (Api) CreativeNetworkFactory.LIZ(StringBuilderCache.release(sb), Api.class, 1012, null);
    }
}
