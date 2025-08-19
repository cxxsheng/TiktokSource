package com.bytedance.ies.ugc.aweme.commercialize.splash.util;

import X.C1279030jHO;
import X.C18TJ;
import X.C18VN;
import X.C18WQ;
import X.C18WR;
import X.C18WS;
import X.C18WZ;
import X.C777590UVm;
import Y.ARunnableS380S0100000_44;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockBrandExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeOptExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeRadicalDelay;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeRadicalOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdDowngradeController;
import com.bytedance.keva.Keva;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ad.splash.core.SplashAdRealtimeKVWrapper;
import com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdDowngradeController {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(33));
    public static boolean LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;

    /* loaded from: classes36.dex */
    public static final class DowngradeConfig implements Serializable {

        @SerializedName("delay_time")
        public final long delayTime;

        @SerializedName("end_time")
        public final long endTime;

        @SerializedName("mode")
        public final int mode;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.mode), Long.valueOf(this.endTime), Long.valueOf(this.delayTime)};
        }

        public final DowngradeConfig copy(int i, long j, long j2) {
            return new DowngradeConfig(i, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DowngradeConfig) {
                return CheckNpe.checkEqual(((DowngradeConfig) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("SplashAdDowngradeController$DowngradeConfig:%s,%s,%s", LIZ());
        }

        public final long getDelayTime() {
            return this.delayTime;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final int getMode() {
            return this.mode;
        }

        public final boolean isBlock() {
            if (this.mode == 1) {
                return true;
            }
            return false;
        }

        public final boolean isDefault() {
            if (this.mode == 0) {
                return true;
            }
            return false;
        }

        public final boolean isDelay() {
            if (this.mode == 2) {
                return true;
            }
            return false;
        }

        public DowngradeConfig(int i, long j, long j2) {
            this.mode = i;
            this.endTime = j;
            this.delayTime = j2;
        }
    }

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        long jLongValue;
        if (LIZJ == 0) {
            return false;
        }
        if (LIZLLL) {
            return true;
        }
        if (((Boolean) SplashAdBlockBrandExperiment.LIZIZ.getValue()).booleanValue()) {
            jLongValue = ((Number) SplashAdBlockBrandExperiment.LIZ.getValue()).longValue();
        } else {
            jLongValue = 0;
        }
        if (((Boolean) SplashAdDowngradeOptExperiment.LIZ.getValue()).booleanValue()) {
            jLongValue = 0;
        }
        if (((Boolean) SplashAdDowngradeRadicalOpt.LIZ.getValue()).booleanValue()) {
            jLongValue = ((Number) SplashAdDowngradeRadicalDelay.LIZ.getValue()).longValue();
        }
        if (jLongValue == 0) {
            return false;
        }
        LIZLLL = true;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        final boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.18Tb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = SplashAdDowngradeController.LIZ;
                SplashAdDowngradeController.LIZJ(zBooleanValue);
            }
        }, jLongValue, TimeUnit.MILLISECONDS);
        return true;
    }

    public static void LIZJ(boolean z) {
        SplashAdLogger.PICK.i("SplashAdDowngradeController", "sendRequest");
        C18TJ.LIZLLL("sendRequest", null);
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        SplashSDKManager splashSDKManager = C777590UVm.LIZ;
        AppContextManager.INSTANCE.getApplicationContext();
        splashSDKManager.getClass();
        C18WQ c18wq = C18VN.LIZLLL;
        if (z) {
            c18wq.getClass();
            Lazy lazy = SplashAdRealtimeKVWrapper.LIZ;
            if (SplashAdRealtimeKVWrapper.LIZ()) {
                ((SplashAdRealtimeRepertory) SplashAdRealtimeKVWrapper.LIZIZ.getValue()).LIZ();
            }
            C18WR mSplashPreloadRepertory = (C18WR) SplashAdRealtimeKVWrapper.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(mSplashPreloadRepertory, "mSplashPreloadRepertory");
            mSplashPreloadRepertory.LIZ();
            C18WR.LJII().LJI();
            C18WR c18wrLJII = C18WR.LJII();
            c18wrLJII.LIZ.LIZJ("splash_ad_has_first_refresh", true);
            c18wrLJII.LIZJ();
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("downgrade_mode", ProfileManager.VERSION));
        c18wq.getClass();
        C18WZ.LIZIZ().submit(new ARunnableS380S0100000_44(mapHashMapOf, 92));
        C18WS.LIZJ().getClass();
        C18WS.LJIIIZ(0, false);
    }
}
