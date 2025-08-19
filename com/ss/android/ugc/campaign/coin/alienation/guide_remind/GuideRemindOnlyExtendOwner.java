package com.ss.android.ugc.campaign.coin.alienation.guide_remind;

import X.AbstractC1019903s2;
import X.C04CL;
import X.C1028103tM;
import X.InterfaceC1030103tg;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GuideRemindOnlyExtendOwner extends AbstractC1019903s2 implements InterfaceC1030103tg {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 479));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 478));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "guide_remind_only_extend";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99995;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 199998;
    }

    @Override // X.AbstractC1019903s2
    public final CoinPendantConf LJIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if (this.LIZJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (AbsCommonExtendUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (AbsCommonExtendUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.AbstractC1019903s2
    public final void LJIIJJI(boolean z) {
        CampaignLogger.INSTANCE.i("GuideRemindOnlyExtendOwner", "finishOwner");
        if (this.LIZJ != null) {
            this.LIZJ = null;
            C1028103tM.LIZIZ(this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r2.equals("f_plan_treasure_box") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r2.equals("f_plan_withdraw_30") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r2.equals("f_plan_sign_in") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r4.getCenterLottie() != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        r3.LIZJ = r4;
        ((com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler) r3.LIZIZ.getValue()).LIZJ = true;
        X.C04CE.LIZIZ.eventHelper().LJIIIIZZ();
        X.C1028103tM.LIZIZ(r3);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC1030103tg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4) {
        /*
            r3 = this;
            java.lang.String r0 = "coinPendantConf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r2 = r4.getGuideType()
            r1 = 1
            if (r2 == 0) goto L13
            int r0 = r2.hashCode()
            switch(r0) {
                case -1221466513: goto L38;
                case -321731080: goto L41;
                case -42658038: goto L53;
                case 46070357: goto L4a;
                case 1121652310: goto L7a;
                case 1572210615: goto L83;
                default: goto L13;
            }
        L13:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie r0 = r4.getCenterLottie()
            if (r0 != 0) goto L37
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r4.getBubble()
            if (r0 == 0) goto L37
            r3.LIZJ = r4
            kotlin.Lazy r0 = r3.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler r0 = (com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler) r0
            r0.LIZJ = r1
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r0 = r0.eventHelper()
            r0.LJIIIIZZ()
            X.C1028103tM.LIZIZ(r3)
        L37:
            return
        L38:
            java.lang.String r0 = "large_amount_open_task_normal"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L37
            goto L13
        L41:
            java.lang.String r0 = "f_plan_treasure_box"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L5b
            goto L13
        L4a:
            java.lang.String r0 = "f_plan_withdraw_30"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L5b
            goto L13
        L53:
            java.lang.String r0 = "f_plan_sign_in"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
        L5b:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie r0 = r4.getCenterLottie()
            if (r0 != 0) goto L37
            r3.LIZJ = r4
            kotlin.Lazy r0 = r3.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler r0 = (com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler) r0
            r0.LIZJ = r1
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r0 = r0.eventHelper()
            r0.LJIIIIZZ()
            X.C1028103tM.LIZIZ(r3)
            return
        L7a:
            java.lang.String r0 = "f_plan_stop_round_remind"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L37
            goto L13
        L83:
            java.lang.String r0 = "large_amount_open_task"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L37
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.guide_remind.GuideRemindOnlyExtendOwner.LJII(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):void");
    }
}
