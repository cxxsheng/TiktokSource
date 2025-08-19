package com.ss.android.ugc.campaign.coin.alienation.watch_video_experience;

import X.C04CE;
import X.C04CL;
import X.C1033403uD;
import X.InterfaceC1032203u1;
import X.InterfaceC1032303u2;
import X.InterfaceC1032503u4;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import Y.AConsumerS89S0100000_1;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountDownTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS2S2100100_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WatchVideoExperienceBusinessOwner implements InterfaceC1033303uC, InterfaceC1032503u4, InterfaceC1032203u1, InterfaceC1032303u2 {
    public CoinPendantConf LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 523));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 522));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "watch_video_experience";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99993;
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
        return 90000;
    }

    @Override // X.InterfaceC1032303u2
    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return LJII();
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (WatchVideoExperienceUICreator) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if (this.LIZ == null && LJII().LIZJ == null) {
            return false;
        }
        return true;
    }

    public final WatchVideoExperienceUIHandler LJII() {
        return (WatchVideoExperienceUIHandler) this.LIZJ.getValue();
    }

    public final boolean LJIIJJI() {
        CoinCountVideoTask countVideoTask;
        Integer nextCycleCnt;
        CoinPendantConf coinPendantConf = this.LIZ;
        String nextToken = null;
        if (coinPendantConf != null) {
            countVideoTask = coinPendantConf.getCountVideoTask();
        } else {
            countVideoTask = null;
        }
        if (countVideoTask == null || (nextCycleCnt = countVideoTask.getNextCycleCnt()) == null || nextCycleCnt.intValue() <= 0) {
            return false;
        }
        if (countVideoTask != null) {
            nextToken = countVideoTask.getNextToken();
        }
        if (TextUtils.isEmpty(nextToken)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1032203u1
    public final void LIZJ() {
        String nextToken;
        CoinCountVideoTask countVideoTask;
        WatchVideoExperienceUIHandler watchVideoExperienceUIHandlerLJII = LJII();
        if (watchVideoExperienceUIHandlerLJII.LJ && watchVideoExperienceUIHandlerLJII.LJIILIIL) {
            CoinPendantConf coinPendantConf = watchVideoExperienceUIHandlerLJII.LIZJ;
            if (coinPendantConf == null || (countVideoTask = coinPendantConf.getCountVideoTask()) == null || (nextToken = countVideoTask.getNextToken()) == null) {
                nextToken = "";
            }
            if (watchVideoExperienceUIHandlerLJII.LJIIIIZZ && !TextUtils.isEmpty(nextToken) && !watchVideoExperienceUIHandlerLJII.LJII) {
                int i = watchVideoExperienceUIHandlerLJII.LJI;
                if (i == 1) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = "/aweme/ughun/incentive/count_task_done/";
                    }
                    String str = (String) callScope.getCallResult().value;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    watchVideoExperienceUIHandlerLJII.LJII = true;
                    CoinRemoteServer.LIZIZ(nextToken, LiveAudienceAvatarConfig.DEFAULT).subscribe(new AConsumerS89S0100000_1(new ALambdaS2S2100100_1(watchVideoExperienceUIHandlerLJII, "网络异常，请稍后再试", str, jCurrentTimeMillis, 6), 38), new AConsumerS89S0100000_1(new ALambdaS2S2100100_1(watchVideoExperienceUIHandlerLJII, "网络异常，请稍后再试", str, jCurrentTimeMillis, 7), 38));
                    return;
                }
                if (i <= 1) {
                    return;
                }
                watchVideoExperienceUIHandlerLJII.LJI = i - 1;
            }
        }
    }

    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinTaskResponse) {
        String guideType;
        boolean z;
        String nextToken;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        CoinPendantConf coinPendantConfLIZIZ = coinTaskResponse.LIZ().LIZIZ();
        String taskId = null;
        if (coinPendantConfLIZIZ != null) {
            guideType = coinPendantConfLIZIZ.getGuideType();
        } else {
            guideType = null;
        }
        boolean z2 = false;
        if (!Intrinsics.areEqual(guideType, "expected_construction_task")) {
            this.LIZ = null;
            this.LIZIZ = false;
            return;
        }
        this.LIZ = coinPendantConfLIZIZ;
        boolean zLJIIJJI = LJIIJJI();
        LJII().LJI(coinPendantConfLIZIZ, zLJIIJJI, false);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nowIsCountTask:");
        sb.append(LJIIJJI());
        campaignLogger.i("WatchVideoExperienceBusinessOwner", StringBuilderCache.release(sb));
        if (zLJIIJJI) {
            C04CE.LIZIZ.needSlide();
        }
        CoinCountDownTask countDownTask = coinPendantConfLIZIZ.getCountDownTask();
        if (countDownTask != null) {
            taskId = countDownTask.getTaskId();
        }
        if (Intrinsics.areEqual(taskId, "600613")) {
            CoinCountDownTask countDownTask2 = coinPendantConfLIZIZ.getCountDownTask();
            if (countDownTask2 != null && (nextToken = countDownTask2.getNextToken()) != null && nextToken.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            CoinCountDownTask countDownTask3 = coinPendantConfLIZIZ.getCountDownTask();
            if ((countDownTask3 == null || !countDownTask3.getHasNext()) && z) {
                z2 = true;
            }
            this.LIZIZ = !z2;
        }
    }
}
