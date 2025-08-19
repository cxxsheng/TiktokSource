package com.bytedance.bdp.cpapi.impl.handler.favorite;

import X.C0JBC;
import X.C0JBD;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShowFavoriteGuideApiHandler extends C0JBD {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowFavoriteGuideApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C0JBD
    public final void LIZ(C0JBC paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FavoriteService favoriteService = (FavoriteService) this.LIZ.getService(FavoriteService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
        String str2 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.position");
        Chain chainShowFavoriteGuide$default = FavoriteService.showFavoriteGuide$default(favoriteService, str, str2, paramParser.LIZJ, null, 8, null);
        chainShowFavoriteGuide$default.runOnCPU();
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        chainShowFavoriteGuide$default.onLifecycleOnlyDestroy(context);
        chainShowFavoriteGuide$default.map(new ALambdaS948S0100000_11(this, 226)).start(new ALambdaS895S0100000_11(this, 22));
    }
}
