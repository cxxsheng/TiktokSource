package com.bytedance.minigame.merge.cpapi.impl.handler.favorite;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAddToUserFavoritesApiHandler;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AddToUserFavoritesApiHandler extends AbsAddToUserFavoritesApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        SandboxAppService sandboxAppService = (SandboxAppService) getContext().getService(SandboxAppService.class);
        String appId = sandboxAppService.getAppId();
        if (appId == null) {
            callbackInternalError("appId is null");
            return;
        }
        if (sandboxAppService.isBox()) {
            callbackBoxAppNotSupport();
            return;
        }
        FavoriteService favoriteService = (FavoriteService) getContext().getService(FavoriteService.class);
        if (!favoriteService.isDisplayFavoriteEnter(false)) {
            callbackFavoritesFunctionOffline();
            return;
        }
        if (!((HostInfoService) getContext().getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
            callbackClientNotLogin();
            return;
        }
        Set<String> data = favoriteService.getFavoritesFromLocal().getData();
        if (data != null && data.contains(appId)) {
            callbackHadAddedToFavoritesList();
            return;
        }
        Chain<DataFetchResult<FavoriteService.AddFavoriteResult>> chainAddToFavorites = favoriteService.addToFavorites(appId, new FavoriteService.AddFavoriteConfig(true, false, true, 2, null));
        chainAddToFavorites.onLifecycleOnlyDestroy(getContext());
        chainAddToFavorites.runOnCPU();
        chainAddToFavorites.map(new ALambdaS948S0100000_11(this, 285)).start(new ALambdaS895S0100000_11(this, 49));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToUserFavoritesApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
