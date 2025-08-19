package com.bytedance.minigame.merge.cpapi.impl.handler.favorite;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowFavoriteGuideApiHandler;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShowFavoriteGuideApiHandler extends AbsShowFavoriteGuideApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowFavoriteGuideApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowFavoriteGuideApiHandler
    public void handleApi(AbsShowFavoriteGuideApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FavoriteService favoriteService = (FavoriteService) getContext().getService(FavoriteService.class);
        String str = paramParser.type;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
        String str2 = paramParser.position;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.position");
        Chain<BaseOperateResult> chainShowFavoriteGuide = favoriteService.showFavoriteGuide(str, str2, paramParser.content, new FavoriteService.ShowFavoriteGuideCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService.ShowFavoriteGuideCallback
            public void callBack(SandboxJsonObject sandboxJsonObject) {
                ShowFavoriteGuideApiHandler.this.callbackOk(sandboxJsonObject);
            }
        });
        chainShowFavoriteGuide.runOnCPU();
        chainShowFavoriteGuide.onLifecycleOnlyDestroy(getContext());
        chainShowFavoriteGuide.map(new ALambdaS587S0200000_11(paramParser, this, 119)).start(new ALambdaS895S0100000_11(this, 52));
    }
}
