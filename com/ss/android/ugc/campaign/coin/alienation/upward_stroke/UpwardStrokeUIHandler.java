package com.ss.android.ugc.campaign.coin.alienation.upward_stroke;

import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.C1030803tn;
import X.C1034103uK;
import X.C21032085r;
import Y.AConsumerS89S0100000_1;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS2S2100100_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UpwardStrokeUIHandler implements C04CL {
    public final UpwardStrokeBusinessOwner LIZ;
    public volatile CoinPendantConf LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
    public final Lazy LJI;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        return false;
    }

    public final void LJ() {
        this.LIZIZ = null;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = false;
        UpwardStrokeBusinessOwner upwardStrokeBusinessOwner = this.LIZ;
        upwardStrokeBusinessOwner.LIZ = null;
        upwardStrokeBusinessOwner.LIZLLL = null;
        C1028103tM.LIZIZ(upwardStrokeBusinessOwner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() {
        String nextToken;
        CoinCountVideoTask countVideoTask;
        boolean zAreEqual = Intrinsics.areEqual(C04CE.LIZIZ.getPendantFoldState(), "0");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDYCoinSlideFinish isShowUpwardStroke:");
        sb.append(this.LJ);
        sb.append(" isInTimeStyle:");
        sb.append(this.LJFF);
        sb.append(" leftUpwardTimes:");
        sb.append(this.LIZLLL);
        sb.append(" pendantExpand:");
        sb.append(zAreEqual);
        campaignLogger.i("UpwardStrokeUIHandler", StringBuilderCache.release(sb));
        if (zAreEqual && this.LJ && this.LJFF) {
            CoinPendantConf coinPendantConf = this.LIZIZ;
            if (coinPendantConf == null || (countVideoTask = coinPendantConf.getCountVideoTask()) == null || (nextToken = countVideoTask.getNextToken()) == null) {
                nextToken = "";
            }
            if (TextUtils.isEmpty(nextToken)) {
                campaignLogger.e("UpwardStrokeUIHandler", "notifyDYCoinSlideFinish token null,need finish");
                LJ();
                return;
            }
            int i = this.LIZLLL;
            if (i == 1) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "/aweme/ughun/incentive/count_task_done/";
                }
                final String str = (String) callScope.getCallResult().value;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final String str2 = "网络异常，请稍后再试";
                CoinRemoteServer.LIZIZ(nextToken, LiveAudienceAvatarConfig.DEFAULT).subscribe(new AConsumerS89S0100000_1(new ALambdaS2S2100100_1(this, "网络异常，请稍后再试", str, jCurrentTimeMillis, 5), 37), new AConsumerS89S0100000_1(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeUIHandler$notifyDYCoinSlideFinish$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("notifyDYCoinSlideFinish doneCountTask error:");
                        sb2.append(th2);
                        campaignLogger2.i("UpwardStrokeUIHandler", StringBuilderCache.release(sb2));
                        DuxToast.showToast(UGFileUtilsKt.getContext(), str2, (Drawable) null);
                        String str3 = str;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("request error: ");
                        sb3.append(th2.getMessage());
                        C21032085r.LIZ(-1, System.currentTimeMillis() - jCurrentTimeMillis, str3, StringBuilderCache.release(sb3));
                        return Unit.INSTANCE;
                    }
                }, 37));
                return;
            }
            if (i <= 1) {
                return;
            }
            this.LIZLLL = i - 1;
            UpwardStrokeBusinessOwner upwardStrokeBusinessOwner = this.LIZ;
            upwardStrokeBusinessOwner.getClass();
            C1028103tM.LIZIZ(upwardStrokeBusinessOwner);
        }
    }

    public UpwardStrokeUIHandler(UpwardStrokeBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJFF = true;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(930));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4) {
        /*
            r3 = this;
            java.lang.String r0 = "conf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateCoinPendantConf isShowUpwardStroke:"
            r1.append(r0)
            boolean r0 = r3.LJ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "UpwardStrokeUIHandler"
            r2.i(r0, r1)
            r3.LIZIZ = r4
            int r1 = r3.LIZLLL
            r2 = 0
            r0 = 1
            if (r1 <= r0) goto L3d
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r4.getCountVideoTask()
            if (r0 == 0) goto L3d
            int r1 = r3.LIZJ
            java.lang.Integer r0 = r0.getNextCycleCnt()
            if (r0 == 0) goto L3d
            int r0 = r0.intValue()
            if (r1 != r0) goto L3d
        L3a:
            boolean r0 = r3.LJ
            return r0
        L3d:
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r4.getCountVideoTask()
            if (r0 == 0) goto L4d
            java.lang.Integer r0 = r0.getNextCycleCnt()
            if (r0 == 0) goto L4d
            int r2 = r0.intValue()
        L4d:
            r3.LIZJ = r2
            r3.LIZLLL = r2
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeUIHandler.LJI(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):boolean");
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness reason:");
        sb.append(reason);
        sb.append(" preCenterUI:");
        sb.append(view2);
        campaignLogger.i("UpwardStrokeUIHandler", StringBuilderCache.release(sb));
        int i = reason.LIZ;
        if (i == 1 || i == 4) {
            UIUtils.setViewVisibility(view2, 8);
        }
        this.LJ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r7, android.view.View r8, android.view.View r9, X.C1030803tn r10, X.C1034103uK r11) {
        /*
            r6 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "pendantState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4 = r6.LIZIZ
            if (r4 == 0) goto L21
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r4.getCountVideoTask()
        L12:
            java.lang.String r3 = "UpwardStrokeUIHandler"
            if (r0 != 0) goto L23
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "onShowBusiness: countVideoTask is null ,need finish"
            r1.i(r3, r0)
            r6.LJ()
            return
        L21:
            r0 = 0
            goto L12
        L23:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onShowBusiness: reason:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            int r1 = r10.LIZ
            r5 = 1
            if (r1 == r5) goto L86
            r0 = 2
            if (r1 == r0) goto L86
            r0 = 3
            if (r1 == r0) goto L86
            r0 = 4
            if (r1 == r0) goto L77
            r0 = 6
            if (r1 == r0) goto L86
        L49:
            r6.LJ = r5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "changePreViewState isShowUpwardStroke:"
            r1.append(r0)
            boolean r0 = r6.LJ
            r1.append(r0)
            java.lang.String r0 = " isInTimeStyle:"
            r1.append(r0)
            boolean r0 = r6.LJFF
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            boolean r0 = r6.LJ
            if (r0 == 0) goto L95
            boolean r0 = r6.LJFF
            if (r0 == 0) goto L95
            r0 = 0
            com.bytedance.common.utility.UIUtils.setViewVisibility(r8, r0)
            return
        L77:
            kotlin.Lazy r0 = r6.LJI
            java.lang.Object r1 = r0.getValue()
            int r0 = r6.LIZLLL
            r1.getClass()
            X.C1027203tD.LIZ(r8, r4, r0)
            goto L49
        L86:
            kotlin.Lazy r0 = r6.LJI
            java.lang.Object r1 = r0.getValue()
            int r0 = r6.LIZLLL
            r1.getClass()
            X.C1027203tD.LIZ(r8, r4, r0)
            goto L49
        L95:
            r0 = 8
            com.bytedance.common.utility.UIUtils.setViewVisibility(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }
}
