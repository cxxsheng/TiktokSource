package com.bytedance.bdp.cpapi.impl.handler.favorite;

import X.C0JB9;
import X.C0JBA;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AddToFavoritesApiHandler extends C0JBA {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToFavoritesApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C0JBA
    public final void LIZ(C0JB9 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FavoriteService favoriteService = (FavoriteService) this.LIZ.getService(FavoriteService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.appId");
        Chain<DataFetchResult<FavoriteService.AddFavoriteResult>> chainAddToFavorites = favoriteService.addToFavorites(str, new FavoriteService.AddFavoriteConfig(true, true, false, 4, null));
        chainAddToFavorites.runOnCPU();
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        chainAddToFavorites.onLifecycleOnlyDestroy(context);
        chainAddToFavorites.map(new ALambdaS948S0100000_11(this, 223)).start(new ALambdaS895S0100000_11(this, 19));
    }
}
