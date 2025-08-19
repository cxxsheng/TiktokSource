package com.bytedance.bdp.app.minigame.lynx.handler;

import X.AbstractC2226401ByF;
import X.C2226371ByC;
import X.C2226381ByD;
import X.C2226391ByE;
import X.C2226471ByM;
import X.C2226751Byo;
import android.content.Context;
import com.bytedance.bdp.app.minigame.lynx.GameBullet;
import com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.model.ContainerType;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UpdateGameContainerFrameApiHandler extends AbstractC2226401ByF {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateGameContainerFrameApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2226401ByF
    public final void LIZ(C2226391ByE paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Lazy lazy = GameBullet.LIZ;
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.containerId");
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C2226381ByD c2226381ByD = new C2226381ByD();
        c2226381ByD.LIZ = paramParser.LIZJ;
        c2226381ByD.LIZIZ = paramParser.LJ;
        c2226381ByD.LIZJ = paramParser.LJI;
        c2226381ByD.LIZLLL = paramParser.LJIIIIZZ;
        c2226381ByD.LJ = paramParser.LJIIL;
        c2226381ByD.LJFF = paramParser.LJIIJ;
        c2226381ByD.LJII = paramParser.LIZLLL;
        c2226381ByD.LJIIIIZZ = paramParser.LJFF;
        c2226381ByD.LJIIIZ = paramParser.LJII;
        c2226381ByD.LJIIJ = paramParser.LJIIIZ;
        c2226381ByD.LJIIJJI = paramParser.LJIILIIL;
        c2226381ByD.LJIIL = paramParser.LJIIJJI;
        ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(this, 47);
        C2226471ByM c2226471ByMLIZ = C2226371ByC.LIZ(str);
        if (c2226471ByMLIZ == null) {
            aLambdaS931S0100000_47.invoke(ResultType.CANNOT_FIND_CONATINER_ID);
            return;
        }
        if (Intrinsics.areEqual(c2226471ByMLIZ.LIZLLL, ContainerType.LYNX_CARD.getValue())) {
            MiniGameBulletCard miniGameBulletCard = (MiniGameBulletCard) GameBullet.LIZ.getValue();
            miniGameBulletCard.getClass();
            if (c2226471ByMLIZ.LJIIIIZZ == null) {
                BdpLogger.e(miniGameBulletCard.LIZ, "card view is null, update failed");
                aLambdaS931S0100000_47.invoke(ResultType.BULLET_VIEW_IS_NOT_SHOWING);
                return;
            }
            Context context2 = context.getCurrentActivity();
            if (context2 == null) {
                context2 = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            }
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            BulletLocation bulletLocationLIZIZ = miniGameBulletCard.LIZIZ(context2, context, c2226381ByD);
            C2226751Byo c2226751Byo = c2226471ByMLIZ.LJIIIIZZ;
            Intrinsics.checkNotNull(c2226751Byo);
            miniGameBulletCard.LIZLLL(c2226471ByMLIZ, c2226751Byo, bulletLocationLIZIZ);
            return;
        }
        BdpLogger.e("GameBullet", "updateBulletContainerFrame: not support type");
    }
}
