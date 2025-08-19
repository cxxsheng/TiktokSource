package com.ss.android.ugc.aweme.basic.monitor;

import X.C2401111IsM;
import X.C978470bSc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyTabMonitorManager;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class NearbyTabMonitorManager {
    public static long LIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static boolean LJFF;
    public static volatile boolean LJI;
    public static Disposable LJII;
    public static boolean LIZIZ = true;
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(209));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(212));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(210));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(211));

    public static C978470bSc LIZ() {
        return (C978470bSc) LJIIIIZZ.getValue();
    }

    public static C978470bSc LIZIZ() {
        return (C978470bSc) LJIIJ.getValue();
    }

    public static C978470bSc LIZJ() {
        return (C978470bSc) LJIIJJI.getValue();
    }

    public static C978470bSc LIZLLL() {
        return (C978470bSc) LJIIIZ.getValue();
    }

    public static String LJ() {
        if (C2401111IsM.LIZIZ.LLLLLLLLLL()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static void LJI() {
        Disposable disposable;
        Disposable disposable2 = LJII;
        if (disposable2 != null && disposable2.isDisposed() && (disposable = LJII) != null) {
            disposable.dispose();
        }
    }

    public static void LJFF(final int i, final String str, final String str2) {
        if (LJI) {
            return;
        }
        LJI = true;
        final long jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0c2j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                NearbyTabMonitorManager.LIZIZ().LIZIZ("type", String.valueOf(i), NearbyMonitorParameterType.METRIC);
                NearbyTabMonitorManager.LIZIZ().LIZIZ("duration", String.valueOf(jCurrentTimeMillis), NearbyMonitorParameterType.METRIC);
                NearbyTabMonitorManager.LIZIZ().LIZIZ("cur_tab_name", str2, NearbyMonitorParameterType.METRIC);
                NearbyTabMonitorManager.LIZIZ().LIZIZ("target_tab_name", str, NearbyMonitorParameterType.METRIC);
                NearbyTabMonitorManager.LIZIZ().LIZIZ("is_reverse", NearbyTabMonitorManager.LJ(), NearbyMonitorParameterType.METRIC);
                C978470bSc c978470bScLIZIZ = NearbyTabMonitorManager.LIZIZ();
                if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                c978470bScLIZIZ.LIZIZ("location_permission", str3, NearbyMonitorParameterType.METRIC);
                NearbyTabMonitorManager.LIZIZ().LJ();
            }
        });
    }
}
