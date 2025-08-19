package com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down;

import X.C04CE;
import X.C04CL;
import X.InterfaceC1032203u1;
import X.InterfaceC1032303u2;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import Y.AConsumerS89S0100000_1;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS2S2100100_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UnLoginCountDownBusinessOwner implements InterfaceC1033303uC, InterfaceC1032203u1, InterfaceC1032303u2 {
    public CoinPendantConf LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 516));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 515));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "unlogin_count_down";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99992;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 101000;
    }

    @Override // X.InterfaceC1032303u2
    public final boolean LIZIZ() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (UnLoginCountDownUICreator) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (UnLoginCountDownUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        String guideType;
        CoinPendantConf coinPendantConf = this.LIZ;
        if (coinPendantConf != null) {
            guideType = coinPendantConf.getGuideType();
        } else {
            guideType = null;
        }
        return Intrinsics.areEqual(guideType, "unlogin_count_down_task");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1032203u1
    public final void LIZJ() {
        String nextToken;
        CoinCountVideoTask countVideoTask;
        UnLoginCountDownUIHandler unLoginCountDownUIHandler = (UnLoginCountDownUIHandler) this.LIZIZ.getValue();
        CoinPendantConf coinPendantConf = unLoginCountDownUIHandler.LIZJ;
        if (coinPendantConf == null || (countVideoTask = coinPendantConf.getCountVideoTask()) == null || (nextToken = countVideoTask.getNextToken()) == null) {
            nextToken = "";
        }
        if (unLoginCountDownUIHandler.LJI && !TextUtils.isEmpty(nextToken) && !unLoginCountDownUIHandler.LJFF) {
            if (unLoginCountDownUIHandler.LJIIJ) {
                ALog.i("UnLoginCountDownUIHandler", "center Lottie is animating");
                return;
            }
            if (unLoginCountDownUIHandler.LJIIIZ) {
                ALog.i("UnLoginCountDownUIHandler", "bubble is Showing");
                return;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "/aweme/ughun/incentive/count_task_done/";
            }
            String str = (String) callScope.getCallResult().value;
            long jCurrentTimeMillis = System.currentTimeMillis();
            unLoginCountDownUIHandler.LJFF = true;
            CoinRemoteServer.LIZIZ(nextToken, LiveAudienceAvatarConfig.DEFAULT).subscribe(new AConsumerS89S0100000_1(new ALambdaS2S2100100_1(unLoginCountDownUIHandler, "网络异常，请稍后再试", str, jCurrentTimeMillis, 3), 36), new AConsumerS89S0100000_1(new ALambdaS2S2100100_1(unLoginCountDownUIHandler, "网络异常，请稍后再试", str, jCurrentTimeMillis, 4), 36));
        }
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        CoinCountVideoTask countVideoTask;
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        String nextToken = null;
        if (!Intrinsics.areEqual(coinPendantConf.getGuideType(), "unlogin_count_down_task")) {
            this.LIZ = null;
            ALog.e("UnLoginCountDownBusinessOwner", "currentCoinTaskResponse set null");
            return;
        }
        this.LIZ = coinPendantConf;
        ((UnLoginCountDownUIHandler) this.LIZIZ.getValue()).LJ(coinPendantConf, true, false);
        C04CE.LIZIZ.needDispatchUnLoginSlide();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nowIsCountTask:");
        CoinPendantConf coinPendantConf2 = this.LIZ;
        if (coinPendantConf2 != null && (countVideoTask = coinPendantConf2.getCountVideoTask()) != null) {
            nextToken = countVideoTask.getNextToken();
        }
        sb.append(!TextUtils.isEmpty(nextToken));
        ALog.e("UnLoginCountDownBusinessOwner", StringBuilderCache.release(sb));
    }
}
