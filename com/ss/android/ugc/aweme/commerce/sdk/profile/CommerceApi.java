package com.ss.android.ugc.aweme.commerce.sdk.profile;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;

/* loaded from: classes26.dex */
public final class CommerceApi {
    public static final IRetrofitService LIZ;
    public static final IRetrofit LIZIZ;

    public interface RealApi {
        @GET("/aweme/v2/shop/user/message/list/")
        ListenableFuture<ShopUserMessage> getShopUserMessage();
    }

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        LIZ = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin;
        LIZIZ = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(Api.LIZIZ);
    }
}
