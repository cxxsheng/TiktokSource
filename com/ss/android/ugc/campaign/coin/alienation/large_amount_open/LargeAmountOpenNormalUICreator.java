package com.ss.android.ugc.campaign.coin.alienation.large_amount_open;

import X.C1034203uL;
import X.C1040703vO;
import X.InterfaceC1034303uM;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LargeAmountOpenNormalUICreator implements InterfaceC1034303uM {
    public final LargeAmountOpenNormalBusinessOwner LIZ;

    @Override // X.InterfaceC1034303uM
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean showCloseBtn() {
        return false;
    }

    public LargeAmountOpenNormalUICreator(LargeAmountOpenNormalBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040703vO c1040703vO = new C1040703vO(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040703vO, new ALambdaS885S0100000_1(this, 305));
        return c1040703vO;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06ee, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS885S0100000_1(this, 306));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.View r12, java.lang.String r13) {
        /*
            r11 = this;
            android.content.Context r6 = r12.getContext()
            if (r6 != 0) goto L7
            return
        L7:
            com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalBusinessOwner r0 = r11.LIZ
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r5 = r0.LIZJ
            com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalBusinessOwner r0 = r11.LIZ
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler r0 = (com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler) r0
            boolean r4 = r0.LIZIZ
            r3 = 99983(0x1868f, float:1.40106E-40)
            if (r4 == 0) goto L83
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r2 = r0.eventHelper()
            com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalBusinessOwner r0 = r11.LIZ
            r0.getClass()
            r1 = 0
            r0 = 1
            r2.LJFF(r3, r0, r1)
        L2c:
            r9 = 0
            if (r4 == 0) goto L7a
            if (r5 == 0) goto L81
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r5.getBubble()
            if (r0 == 0) goto L81
            java.lang.String r7 = r0.getBubbleUrl()
        L3b:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r13)
            java.lang.String r0 = " click schema:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "LargeAmountOpenUICreator"
            r2.i(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L68
            X.04CE r0 = X.C04CE.LIZIZ
            X.03vC r5 = r0.router()
            if (r5 != 0) goto L70
            java.lang.String r0 = "router is null"
            r2.e(r1, r0)
        L68:
            com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalBusinessOwner r0 = r11.LIZ
            r0.LIZJ = r9
            X.C1028103tM.LIZIZ(r0)
            return
        L70:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.String r8 = "coin_pendant_view"
            r10 = r9
            r5.LIZ(r6, r7, r8, r9, r10)
            goto L68
        L7a:
            if (r5 == 0) goto L81
            java.lang.String r7 = r5.getPendantSchema()
            goto L3b
        L81:
            r7 = r9
            goto L3b
        L83:
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r1 = r0.eventHelper()
            com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalBusinessOwner r0 = r11.LIZ
            r0.getClass()
            r0 = 1
            r1.LJFF(r3, r0, r0)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUICreator.LJIIIIZZ(android.view.View, java.lang.String):void");
    }
}
