package com.ss.android.ugc.aweme.main.screenburn;

import X.C1252480iaZ;
import X.C1252490iaa;
import X.C1ITI;
import X.C2209831BUc;
import X.InterfaceC1000603ov;
import X.InterfaceC1340580ksf;
import X.InterfaceC2254961D7r;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;

/* loaded from: classes49.dex */
public final class ScreenInBurnManager {
    public static final Keva LIZ = Keva.getRepo("in_burn");
    public static final Integer[] LIZIZ = {-3, 0, 3};
    public static final long[] LIZJ = new long[3];
    public static int LIZLLL;

    public static int LIZIZ() {
        long[] jArr = LIZJ;
        long j = jArr[0];
        int length = jArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            long j2 = LIZJ[i2];
            if (j > j2) {
                i = i2;
                j = j2;
            }
        }
        LIZLLL = i;
        return LIZIZ[i].intValue();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.03ov, X.1ITI] */
    public static void LIZ() {
        if (1 == ABManager.getInstance().getIntValue(true, "in_burn_strategy", 31744, 0)) {
            int length = LIZJ.length;
            for (int i = 0; i < length; i++) {
                long[] jArr = LIZJ;
                Keva keva = LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("POSTION_$");
                sb.append(i);
                jArr[i] = keva.getLong(StringBuilderCache.release(sb), 0L);
            }
            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
            int iLIZIZ = LIZIZ();
            InterfaceC2254961D7r interfaceC2254961D7rLJIIIZ = C2209831BUc.LJIIIZ();
            if (interfaceC2254961D7rLJIIIZ != null) {
                interfaceC2254961D7rLJIIIZ.lw0(iLIZIZ);
            }
            C1252490iaa c1252490iaa = new C1252490iaa(0, 1800000L, (Function0) AFLambdaS350S0000000_52.get$arr$(372), 0, true, (Function1) AFLambdaS412S0000000_52.get$arr$(38), 64);
            C1252480iaZ.a.getClass();
            C1252480iaZ.LIZIZ(c1252490iaa);
            return;
        }
        if (2 == ABManager.getInstance().getIntValue(true, "in_burn_strategy", 31744, 0)) {
            InterfaceC2254961D7r interfaceC2254961D7rLJIIIZ2 = C2209831BUc.LJIIIZ();
            if (interfaceC2254961D7rLJIIIZ2 != null) {
                interfaceC2254961D7rLJIIIZ2.sP0();
            }
            final C1252490iaa c1252490iaa2 = new C1252490iaa(3, 600000L, (Function0) AFLambdaS350S0000000_52.get$arr$(373), 0, false, (Function1) null, 112);
            ?? r2 = new InterfaceC1000603ov() { // from class: X.1ITI
                @Override // X.InterfaceC1000603ov
                public final /* synthetic */ void LIZ() {
                }

                @Override // X.InterfaceC1000603ov
                public final /* synthetic */ void LIZIZ() {
                }

                @Override // X.InterfaceC1000603ov
                public final /* synthetic */ void onDestroy() {
                }

                @Override // X.InterfaceC1000603ov
                public final void onPause() {
                }

                @Override // X.InterfaceC1000603ov
                public final void onResume() {
                    Keva keva2 = ScreenInBurnManager.LIZ;
                    InterfaceC2254961D7r interfaceC2254961D7rLJIIIZ3 = C2209831BUc.LJIIIZ();
                    if (interfaceC2254961D7rLJIIIZ3 != null) {
                        interfaceC2254961D7rLJIIIZ3.sP0();
                    }
                    C1252480iaZ c1252480iaZ = C1252480iaZ.a;
                    C1252490iaa c1252490iaa3 = c1252490iaa2;
                    c1252480iaZ.getClass();
                    C1252480iaZ.LIZIZ(c1252490iaa3);
                }

                @Override // X.InterfaceC1000603ov
                public final void LIZJ(String str) {
                    Keva keva2 = ScreenInBurnManager.LIZ;
                    InterfaceC2254961D7r interfaceC2254961D7rLJIIIZ3 = C2209831BUc.LJIIIZ();
                    if (interfaceC2254961D7rLJIIIZ3 != null) {
                        interfaceC2254961D7rLJIIIZ3.sP0();
                    }
                    C1252480iaZ c1252480iaZ = C1252480iaZ.a;
                    C1252490iaa c1252490iaa3 = c1252490iaa2;
                    c1252480iaZ.getClass();
                    C1252480iaZ.LIZIZ(c1252490iaa3);
                }
            };
            C1252490iaa c1252490iaa3 = new C1252490iaa(1, 3600000L, (Function0) new ALambdaS883S0100000_52((C1ITI) r2, 153), 2, false, (Function1) null, 112);
            C1252490iaa c1252490iaa4 = new C1252490iaa(2, 720000000L, (Function0) new ALambdaS883S0100000_52((C1ITI) r2, 152), 3, false, (Function1) null, 112);
            C1252480iaZ.a.getClass();
            boolean zLIZJ = C1252480iaZ.LIZJ(c1252490iaa4, false);
            boolean zLIZJ2 = C1252480iaZ.LIZJ(c1252490iaa3, false);
            if (zLIZJ) {
                C1252480iaZ.LIZIZ(c1252490iaa2);
                C1252480iaZ.LIZ(r2);
            } else if (zLIZJ2) {
                C1252480iaZ.LIZIZ(c1252490iaa2);
                C1252480iaZ.LIZIZ(c1252490iaa4);
                C1252480iaZ.LIZ(r2);
            } else {
                C1252480iaZ.LIZIZ(c1252490iaa3);
                C1252480iaZ.LIZIZ(c1252490iaa4);
            }
        }
    }
}
