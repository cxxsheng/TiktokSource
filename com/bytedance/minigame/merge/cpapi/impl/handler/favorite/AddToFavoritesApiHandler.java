package com.bytedance.minigame.merge.cpapi.impl.handler.favorite;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAddToFavoritesApiHandler;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AddToFavoritesApiHandler extends AbsAddToFavoritesApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToFavoritesApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAddToFavoritesApiHandler
    public void handleApi(AbsAddToFavoritesApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FavoriteService favoriteService = (FavoriteService) getContext().getService(FavoriteService.class);
        String str = paramParser.appId;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.appId");
        Chain<DataFetchResult<FavoriteService.AddFavoriteResult>> chainAddToFavorites = favoriteService.addToFavorites(str, new FavoriteService.AddFavoriteConfig(true, true, false, 4, null));
        chainAddToFavorites.runOnCPU();
        chainAddToFavorites.onLifecycleOnlyDestroy(getContext());
        chainAddToFavorites.map(new ALambdaS948S0100000_11(this, 284)).start(new ALambdaS895S0100000_11(this, 48));
    }
}
