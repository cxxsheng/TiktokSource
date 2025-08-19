package com.ss.android.ugc.campaign.coin.alienation.crowd_incentive;

import X.C1034203uL;
import X.C1040803vP;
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
public final class CrowdIncentiveLotteryUICreator implements InterfaceC1034303uM {
    public final CrowdIncentiveLotteryBusinessOwner LIZ;

    @Override // X.InterfaceC1034303uM
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJ(Context context) {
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

    public CrowdIncentiveLotteryUICreator(CrowdIncentiveLotteryBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040803vP c1040803vP = new C1040803vP(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040803vP, new ALambdaS885S0100000_1(this, 302));
        return c1040803vP;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06e6, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS885S0100000_1(this, 301));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.View r13, java.lang.String r14) {
        /*
            r12 = this;
            android.content.Context r7 = r13.getContext()
            if (r7 != 0) goto L7
            return
        L7:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService.LIZ
            r6 = 1
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService.LJFF = r6
            com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager r0 = com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager.LIZ()
            r2 = 0
            r0.setUserClose(r2, r2, r2)
            X.03uB<V> r0 = X.CallableC1033203uB.a
            bolts.Task.callInBackground(r0)
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner r0 = r12.LIZ
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r5 = r0.LIZ
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner r0 = r12.LIZ
            kotlin.Lazy r0 = r0.LIZLLL
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUIHandler r0 = (com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUIHandler) r0
            boolean r4 = r0.LJ
            r3 = 99987(0x18693, float:1.40112E-40)
            if (r4 == 0) goto Lb8
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r1 = r0.eventHelper()
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner r0 = r12.LIZ
            r0.getClass()
            r0 = 1
            r1.LJFF(r3, r0, r2)
        L3d:
            r10 = 0
            if (r4 == 0) goto Laf
            if (r5 == 0) goto Lb6
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r5.getBubble()
            if (r0 == 0) goto Lb6
            java.lang.String r8 = r0.getBubbleUrl()
        L4c:
            com.ss.android.ugc.campaign.log.CampaignLogger r3 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r14)
            java.lang.String r0 = " click schema:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "CrowdIncentiveLotteryUICreator"
            r3.i(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L79
            X.04CE r0 = X.C04CE.LIZIZ
            X.03vC r6 = r0.router()
            if (r6 != 0) goto La5
            java.lang.String r0 = "router is null"
            r3.e(r1, r0)
        L79:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "lottery_"
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService.LJ(r0)
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner r0 = r12.LIZ
            r0.LIZ = r10
            X.C1028103tM.LIZIZ(r0)
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService.LIZLLL = r2
            long r3 = com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService.LIZJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto La4
            X.04CE r2 = X.C04CE.LIZIZ
            long r0 = com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService.LIZJ
            r2.startTimerByBusiness(r0)
        La4:
            return
        La5:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.lang.String r9 = "coin_pendant_view"
            r11 = r10
            r6.LIZ(r7, r8, r9, r10, r11)
            goto L79
        Laf:
            if (r5 == 0) goto Lb6
            java.lang.String r8 = r5.getPendantSchema()
            goto L4c
        Lb6:
            r8 = r10
            goto L4c
        Lb8:
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r1 = r0.eventHelper()
            com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner r0 = r12.LIZ
            r0.getClass()
            r1.LJFF(r3, r6, r6)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUICreator.LJIIIIZZ(android.view.View, java.lang.String):void");
    }
}
