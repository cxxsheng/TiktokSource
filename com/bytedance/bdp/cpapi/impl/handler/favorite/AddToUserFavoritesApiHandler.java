package com.bytedance.bdp.cpapi.impl.handler.favorite;

import X.C0JB7;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AddToUserFavoritesApiHandler extends C0JB7 {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        SandboxAppService sandboxAppService = (SandboxAppService) this.LIZ.getService(SandboxAppService.class);
        String appId = sandboxAppService.getAppId();
        if (appId == null) {
            callbackInternalError("appId is null");
            return;
        }
        if (sandboxAppService.isBox()) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "box app not support", 21000, 1, "D").build());
            return;
        }
        FavoriteService favoriteService = (FavoriteService) this.LIZ.getService(FavoriteService.class);
        if (!favoriteService.isDisplayFavoriteEnter(false)) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "favorites function offline", 21001, 2, "D").build());
            return;
        }
        if (!((HostInfoService) this.LIZ.getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Client NOT login", 21003, 96, "D").build());
            return;
        }
        Set<String> data = favoriteService.getFavoritesFromLocal().getData();
        if (data != null && data.contains(appId)) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "had added to favorites list", 21002, 4, "D").build());
            return;
        }
        Chain<DataFetchResult<FavoriteService.AddFavoriteResult>> chainAddToFavorites = favoriteService.addToFavorites(appId, new FavoriteService.AddFavoriteConfig(true, false, true, 2, null));
        chainAddToFavorites.runOnCPU();
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        chainAddToFavorites.onLifecycleOnlyDestroy(context);
        chainAddToFavorites.map(new ALambdaS948S0100000_11(this, 224)).start(new ALambdaS895S0100000_11(this, 20));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToUserFavoritesApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
