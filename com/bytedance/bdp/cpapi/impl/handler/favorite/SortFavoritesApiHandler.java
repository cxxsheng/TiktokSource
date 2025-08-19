package com.bytedance.bdp.cpapi.impl.handler.favorite;

import X.AbstractC1798750wne;
import X.C1798760wnf;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SortFavoritesApiHandler extends AbstractC1798750wne {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortFavoritesApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1798750wne
    public final void LIZ(C1798760wnf paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FavoriteService favoriteService = (FavoriteService) this.LIZ.getService(FavoriteService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.appId");
        String str2 = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.pivotAppId");
        Boolean bool = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.isBefore");
        Chain<DataFetchResult<JSONObject>> chainMoveInFavorites = favoriteService.moveInFavorites(str, str2, bool.booleanValue());
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        chainMoveInFavorites.onLifecycleOnlyDestroy(context);
        chainMoveInFavorites.map(new ALambdaS972S0100000_35(this, 23)).start(new ALambdaS919S0100000_35(this, 103));
    }
}
