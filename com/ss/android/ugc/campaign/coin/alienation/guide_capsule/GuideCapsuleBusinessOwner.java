package com.ss.android.ugc.campaign.coin.alienation.guide_capsule;

import X.C04CL;
import X.C1024303sk;
import X.C1028103tM;
import X.InterfaceC1030103tg;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBottomArea;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.coin.alienation.guide_capsule.GuideCapsuleBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.guide_capsule.GuideCapsuleUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GuideCapsuleBusinessOwner implements InterfaceC1033303uC, InterfaceC1030103tg {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 477));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 476));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "guide_capsule";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99990;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 175000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (C1024303sk) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if (((GuideCapsuleUIHandler) this.LIZ.getValue()).LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (GuideCapsuleUIHandler) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1030103tg
    public final void LJII(CoinPendantConf coinPendantConf) {
        CoinPendantConfBottomArea bottomArea;
        int iIntValue;
        int iIntValue2;
        Integer bubbleShowSeconds;
        Integer bubbleShowSeconds2;
        CoinPendantConfBubble bubble;
        Integer bubbleShowSeconds3;
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        final GuideCapsuleUIHandler guideCapsuleUIHandler = (GuideCapsuleUIHandler) this.LIZ.getValue();
        guideCapsuleUIHandler.getClass();
        if (Intrinsics.areEqual(coinPendantConf.getGuideType(), "f_plan_watch_video_first_count_reward") && (bottomArea = coinPendantConf.getBottomArea()) != null && bottomArea.getBubbleTitle() != null) {
            guideCapsuleUIHandler.LIZIZ = coinPendantConf;
            guideCapsuleUIHandler.LIZLLL = true;
            GuideCapsuleBusinessOwner guideCapsuleBusinessOwner = guideCapsuleUIHandler.LIZ;
            guideCapsuleBusinessOwner.getClass();
            C1028103tM.LIZIZ(guideCapsuleBusinessOwner);
            QmiHandler.removeCallbacksAndMessages2((Handler) guideCapsuleUIHandler.LIZJ.getValue(), null);
            int iIntValue3 = 0;
            if (coinPendantConf.getBubble() != null && (bubble = coinPendantConf.getBubble()) != null && (bubbleShowSeconds3 = bubble.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds3.intValue();
            } else {
                iIntValue = 0;
            }
            Handler handler = (Handler) guideCapsuleUIHandler.LIZJ.getValue();
            Runnable runnable = new Runnable() { // from class: X.03sj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GuideCapsuleUIHandler guideCapsuleUIHandler2 = guideCapsuleUIHandler;
                    guideCapsuleUIHandler2.LIZIZ = null;
                    GuideCapsuleBusinessOwner guideCapsuleBusinessOwner2 = guideCapsuleUIHandler2.LIZ;
                    guideCapsuleBusinessOwner2.getClass();
                    C1028103tM.LIZIZ(guideCapsuleBusinessOwner2);
                }
            };
            CoinPendantConfBottomArea bottomArea2 = coinPendantConf.getBottomArea();
            if (bottomArea2 != null && (bubbleShowSeconds2 = bottomArea2.getBubbleShowSeconds()) != null) {
                iIntValue2 = bubbleShowSeconds2.intValue();
            } else {
                iIntValue2 = 0;
            }
            handler.postDelayed(runnable, (iIntValue2 + iIntValue) * 1000);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dealConf ");
            CoinPendantConfBottomArea bottomArea3 = coinPendantConf.getBottomArea();
            if (bottomArea3 != null && (bubbleShowSeconds = bottomArea3.getBubbleShowSeconds()) != null) {
                iIntValue3 = bubbleShowSeconds.intValue();
            }
            sb.append(iIntValue3);
            campaignLogger.i("GuideCapsuleUIHandler", StringBuilderCache.release(sb));
        }
    }
}
