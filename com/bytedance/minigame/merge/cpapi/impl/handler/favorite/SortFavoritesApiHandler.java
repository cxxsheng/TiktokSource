package com.bytedance.minigame.merge.cpapi.impl.handler.favorite;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSortFavoritesApiHandler;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SortFavoritesApiHandler extends AbsSortFavoritesApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortFavoritesApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSortFavoritesApiHandler
    public void handleApi(AbsSortFavoritesApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FavoriteService favoriteService = (FavoriteService) getContext().getService(FavoriteService.class);
        String str = paramParser.appId;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.appId");
        String str2 = paramParser.pivotAppId;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.pivotAppId");
        Boolean bool = paramParser.isBefore;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.isBefore");
        Chain<DataFetchResult<JSONObject>> chainMoveInFavorites = favoriteService.moveInFavorites(str, str2, bool.booleanValue());
        chainMoveInFavorites.onLifecycleOnlyDestroy(getContext());
        chainMoveInFavorites.map(new ALambdaS948S0100000_11(this, 288)).start(new ALambdaS895S0100000_11(this, 53));
    }
}
