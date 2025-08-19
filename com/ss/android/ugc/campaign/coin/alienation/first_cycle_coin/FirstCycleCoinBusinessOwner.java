package com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin;

import X.C04CE;
import X.C04CL;
import X.C1024003sh;
import X.C1033403uD;
import X.C1034803uR;
import X.InterfaceC1028803tT;
import X.InterfaceC1032503u4;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfAmount;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBottomArea;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinUIHandler;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FirstCycleCoinBusinessOwner implements InterfaceC1033303uC, InterfaceC1032503u4 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 473));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 472));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "first_cycle_watch_video_experience_normal_coin";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99989;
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
        return 93000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (C1024003sh) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if (((FirstCycleCoinUIHandler) this.LIZ.getValue()).LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (FirstCycleCoinUIHandler) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinTaskResponse) {
        CoinPendantConf coinPendantConfLIZIZ;
        String guideType;
        Integer rewardAmountType;
        CoinPendantConfAmount amount;
        Integer increaseCount;
        final int iIntValue;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        final FirstCycleCoinUIHandler firstCycleCoinUIHandler = (FirstCycleCoinUIHandler) this.LIZ.getValue();
        C1034803uR c1034803uRLIZ = coinTaskResponse.LIZ();
        if (c1034803uRLIZ != null) {
            coinPendantConfLIZIZ = c1034803uRLIZ.LIZIZ();
        } else {
            coinPendantConfLIZIZ = null;
        }
        firstCycleCoinUIHandler.getClass();
        if (coinPendantConfLIZIZ != null) {
            guideType = coinPendantConfLIZIZ.getGuideType();
        } else {
            guideType = null;
        }
        if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_normal_coin_end_refresh")) {
            QmiHandler.removeCallbacksAndMessages2((Handler) firstCycleCoinUIHandler.LIZJ.getValue(), null);
            CoinPendantConfAmount amount2 = coinPendantConfLIZIZ.getAmount();
            if (amount2 != null && (rewardAmountType = amount2.getRewardAmountType()) != null && rewardAmountType.intValue() == 1 && (amount = coinPendantConfLIZIZ.getAmount()) != null && (increaseCount = amount.getIncreaseCount()) != null && (iIntValue = increaseCount.intValue()) > 0) {
                C04CE c04ce = C04CE.LIZIZ;
                InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(iIntValue);
                interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb), coinPendantConfLIZIZ.getLogExtra());
                InterfaceC1028803tT interfaceC1028803tTEventHelper2 = c04ce.eventHelper();
                firstCycleCoinUIHandler.LIZ.getClass();
                interfaceC1028803tTEventHelper2.LJ(99989);
                ((Handler) firstCycleCoinUIHandler.LIZJ.getValue()).post(new Runnable() { // from class: X.03tP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseCoinManager baseCoinManager;
                        InterfaceC1107320eoR currentCoinManager = C04CE.LIZIZ.getCurrentCoinManager();
                        if ((currentCoinManager instanceof CoinPendantManager) && (baseCoinManager = (BaseCoinManager) currentCoinManager) != null) {
                            baseCoinManager.LJIJI(iIntValue);
                        }
                    }
                });
            }
            ((Handler) firstCycleCoinUIHandler.LIZJ.getValue()).postDelayed(new Runnable() { // from class: X.03sr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    firstCycleCoinUIHandler.LIZIZ = null;
                    ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
                    if (iCoinGlobalManagerLIZ != null) {
                        iCoinGlobalManagerLIZ.cancelTimer(false);
                    }
                    iCoinGlobalManagerLIZ.restartCoinTask(0L, true);
                }
            }, 100L);
            return;
        }
        if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_normal_coin")) {
            CoinPendantConfBottomArea bottomArea = coinPendantConfLIZIZ.getBottomArea();
            if (bottomArea != null && bottomArea.getBubbleTitle() != null) {
                firstCycleCoinUIHandler.LIZIZ = coinPendantConfLIZIZ;
                firstCycleCoinUIHandler.LIZLLL = true;
                return;
            } else {
                if (firstCycleCoinUIHandler.LIZIZ == null) {
                    return;
                }
                QmiHandler.removeCallbacksAndMessages2((Handler) firstCycleCoinUIHandler.LIZJ.getValue(), null);
                ((Handler) firstCycleCoinUIHandler.LIZJ.getValue()).post(new Runnable() { // from class: X.03sg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FirstCycleCoinUIHandler firstCycleCoinUIHandler2 = firstCycleCoinUIHandler;
                        firstCycleCoinUIHandler2.LIZIZ = null;
                        FirstCycleCoinBusinessOwner firstCycleCoinBusinessOwner = firstCycleCoinUIHandler2.LIZ;
                        firstCycleCoinBusinessOwner.getClass();
                        C1028103tM.LIZIZ(firstCycleCoinBusinessOwner);
                    }
                });
                return;
            }
        }
        firstCycleCoinUIHandler.LIZIZ = null;
    }
}
