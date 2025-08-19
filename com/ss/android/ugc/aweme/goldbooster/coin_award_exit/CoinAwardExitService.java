package com.ss.android.ugc.aweme.goldbooster.coin_award_exit;

import X.C1132340fSn;
import X.C1138310fcQ;
import X.C1138330fcS;
import X.C779860Ubl;
import Y.ACallableS27S0110000_25;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CoinAwardExitService implements ICoinAwardExitService {
    public static final CoinAwardExitService LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static String LIZLLL;
    public static int LJ;
    public static String LJFF;
    public static int LJI;
    public static boolean LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static boolean LJIIJ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService
    public final boolean LIZJ() {
        return LJII;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService
    public final String LJ() {
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService
    public final boolean LIZIZ() {
        if (LIZIZ == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService
    public final boolean LJFF() {
        if (LIZJ == 1) {
            return true;
        }
        return false;
    }

    public static Keva LJI() {
        return (Keva) LJIIIIZZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r3 = this;
            kotlin.Lazy<com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM> r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM.LJFF
            com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM r0 = X.C03HC.LIZ()
            X.0tYA<X.18Vj> r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            X.18Vj r0 = (X.C21337218Vj) r0
            if (r0 == 0) goto L21
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L21
        L17:
            java.lang.String r2 = "coin_award_exit"
            if (r0 == 0) goto L23
            java.lang.String r0 = "splash is showing"
            X.C779860Ubl.LIZLLL(r2, r0)
            return
        L21:
            r0 = 0
            goto L17
        L23:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bubbleText="
            r1.append(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJFF
            r1.append(r0)
            java.lang.String r0 = ", bubbleDuration="
            r1.append(r0)
            int r0 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJI
            r1.append(r0)
            java.lang.String r0 = ", hasShow="
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJIIJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJFF
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L69
            int r0 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJI
            if (r0 <= 0) goto L69
            boolean r0 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJIIJ
            if (r0 != 0) goto L69
            r0 = 1000(0x3e8, double:4.94E-321)
            bolts.Task r2 = bolts.Task.delay(r0)
            X.0fcR<TTaskResult, TContinuationResult> r1 = new bolts.Continuation() { // from class: X.0fcR
                static {
                    /*
                        X.0fcR r0 = new X.0fcR
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0fcR<TTaskResult, TContinuationResult>) X.0fcR.a X.0fcR
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1138320fcR.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1138320fcR.<init>():void");
                }

                @Override // bolts.Continuation
                public final java.lang.Object then(bolts.Task r7) {
                    /*
                        r6 = this;
                        java.lang.Class<com.ss.android.ugc.pendant.IPendantFactory> r0 = com.ss.android.ugc.pendant.IPendantFactory.class
                        java.lang.Object r0 = com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull(r0)
                        com.ss.android.ugc.pendant.IPendantFactory r0 = (com.ss.android.ugc.pendant.IPendantFactory) r0
                        if (r0 == 0) goto L23
                        com.ss.android.ugc.pendant.IVideoPendant r5 = r0.LIZIZ()
                        if (r5 == 0) goto L23
                        java.lang.String r4 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJFF
                        int r0 = com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LJI
                        long r2 = (long) r0
                        r0 = 1000(0x3e8, double:4.94E-321)
                        long r2 = r2 * r0
                        X.0fcT r0 = new X.0fcT
                        r0.<init>()
                        r5.showPendantBubble(r4, r2, r0)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L23:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1138320fcR.then(bolts.Task):java.lang.Object");
                }
            }
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService.LIZ():void");
    }

    static {
        CoinAwardExitService coinAwardExitService = new CoinAwardExitService();
        LIZ = coinAwardExitService;
        LIZIZ = -1;
        LIZJ = -1;
        LIZLLL = "";
        LJ = -1;
        LJFF = "";
        LJI = -1;
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(279));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(278));
        LJIIJ = LJI().getBoolean("has_bubble_show", false);
        LIZIZ = LJI().getInt("coin_fold_status", -1);
        LIZJ = LJI().getInt("coin_count_stop_status", -1);
        String string = LJI().getString("coin_jump_schema_extra", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL = string;
        LJ = LJI().getInt("lucky_bag_status", -1);
        String string2 = LJI().getString("bubble_text", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LJFF = string2;
        LJI = LJI().getInt("bubble_duration", -1);
        LJII = LJI().getBoolean("block_top_view_pendant", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restoreConfigFromKeva, ");
        sb.append(coinAwardExitService);
        ALog.i("coin_award_exit", StringBuilderCache.release(sb));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("coinFoldStatus: ");
        sb2.append(LIZIZ);
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("coinCountStopStatus: ");
        sb3.append(LIZJ);
        sb3.append(", ");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("coinJumpSchema: ");
        sb4.append(LIZLLL);
        sb4.append(", ");
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("luckyBagStatus: ");
        sb5.append(LJ);
        sb5.append(", ");
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("bubbleText: ");
        sb6.append(LJFF);
        sb6.append(", ");
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("bubbleDuration: ");
        sb7.append(LJI);
        sb7.append(", ");
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("isBlockTopViewPendant: ");
        sb8.append(LJII);
        sb.append(StringBuilderCache.release(sb8));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LJII(JsonObject jsonObject) {
        String str = "";
        if (jsonObject != null) {
            try {
                Set<String> setKeySet = jsonObject.keySet();
                if (setKeySet != null) {
                    for (String str2 : setKeySet) {
                        String asString = jsonObject.get(str2).getAsString();
                        if (StringUtilsKt.isNonNullOrEmpty(str2) && StringUtilsKt.isNonNullOrEmpty(asString)) {
                            str = str + '&' + str2 + '=' + asString;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.coi21.coi22", "gqp", "java/lang/Throwable", ProfileManager.VERSION);
                C779860Ubl.LIZIZ("coin_award_exit", "getQueryParams failed, json=" + jsonObject);
            }
        }
        return str;
    }

    public static void LJIIIIZZ(C1138310fcQ c1138310fcQ) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String strLJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMemoryConfig, force=");
        boolean zBooleanValue = false;
        sb.append(false);
        sb.append(", coinTaskExitDataEmpty=");
        if (c1138310fcQ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("coin_award_exit", StringBuilderCache.release(sb));
        if (c1138310fcQ == null) {
            return;
        }
        int iLIZJ = -1;
        Integer numLJFF = c1138310fcQ.LJFF();
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = -1;
        }
        LIZIZ = iIntValue;
        Integer numLJI = c1138310fcQ.LJI();
        if (numLJI != null) {
            iIntValue2 = numLJI.intValue();
        } else {
            iIntValue2 = -1;
        }
        LIZJ = iIntValue2;
        JsonObject jsonObject = null;
        JsonElement jsonElementLIZLLL = c1138310fcQ.LIZLLL();
        if (jsonElementLIZLLL instanceof JsonObject) {
            jsonObject = (JsonObject) jsonElementLIZLLL;
        }
        LIZLLL = LJII(jsonObject);
        Integer numLJ = c1138310fcQ.LJ();
        if (numLJ != null) {
            iIntValue3 = numLJ.intValue();
        } else {
            iIntValue3 = -1;
        }
        LJ = iIntValue3;
        C1132340fSn c1132340fSnLIZJ = c1138310fcQ.LIZJ();
        if (c1132340fSnLIZJ == null || (strLJI = c1132340fSnLIZJ.LJI()) == null) {
            strLJI = "";
        }
        LJFF = strLJI;
        C1132340fSn c1132340fSnLIZJ2 = c1138310fcQ.LIZJ();
        if (c1132340fSnLIZJ2 != null) {
            iLIZJ = c1132340fSnLIZJ2.LIZJ();
        }
        LJI = iLIZJ;
        Boolean boolLIZ = c1138310fcQ.LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        }
        LJII = zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService
    public final void LIZLLL(C1138310fcQ c1138310fcQ, ICoinAwardExitService.UpdateStrategy strategy) {
        boolean zBooleanValue;
        JsonElement jsonElementLIZLLL;
        Boolean boolLIZIZ;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (c1138310fcQ != null && (boolLIZIZ = c1138310fcQ.LIZIZ()) != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object value = LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((BehaviorSubject) value).onNext(Boolean.valueOf(zBooleanValue));
        int i = C1138330fcS.LIZ[strategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJIIIIZZ(c1138310fcQ);
                    Task.callInBackground(new ACallableS27S0110000_25(c1138310fcQ, 1));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Task.callInBackground(new ACallableS27S0110000_25(c1138310fcQ, 1));
            }
        } else {
            LJIIIIZZ(c1138310fcQ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConfig, memoryConfig=");
        sb.append(this);
        sb.append(", force=");
        sb.append(false);
        sb.append(", targetConfig=");
        sb.append(c1138310fcQ);
        sb.append(", extraTaskPageJumpLink=");
        if (c1138310fcQ != null) {
            jsonElementLIZLLL = c1138310fcQ.LIZLLL();
        } else {
            jsonElementLIZLLL = null;
        }
        sb.append(jsonElementLIZLLL);
        sb.append(", strategy=");
        sb.append(strategy);
        C779860Ubl.LIZJ("coin_award_exit", StringBuilderCache.release(sb));
    }
}
