package com.ss.android.ugc.aweme.basic.monitor;

import X.C012N;
import X.C972830bJW;
import X.C976530bPU;
import X.C978470bSc;
import X.C987580bhJ;
import X.C990170blU;
import X.C990180blV;
import X.C994500bsT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedFMPManager {
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static boolean LJIIIIZZ;
    public static volatile int LJIIIZ;
    public static volatile long LJIIJ;
    public static volatile int LJIIJJI;
    public static volatile long LJIIL;
    public static boolean LJIILJJIL;
    public static boolean LJIILL;
    public static long LJIILLIIL;
    public static String LJIIZILJ;
    public static boolean LJIJ;
    public static long LJIJI;
    public static long LJIJJ;
    public static long LJIJJLI;
    public static long LJIL;
    public static boolean LJJ;
    public static volatile boolean LJJI;
    public static volatile boolean LJJIFFI;
    public static volatile boolean LJJII;
    public static volatile boolean LJJIIJ;
    public static volatile boolean LJJIIJZLJL;
    public static final NearbyFeedFMPManager LIZ = new NearbyFeedFMPManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(206));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(205));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(207));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(208));
    public static boolean LJIILIIL = true;
    public static String LJJIII = "";
    public static final List<Function0<Unit>> LJJIIZ = new ArrayList();

    public static C978470bSc LIZIZ() {
        return (C978470bSc) LIZJ.getValue();
    }

    public static C990180blV LIZJ() {
        return (C990180blV) LIZIZ.getValue();
    }

    public static C978470bSc LIZLLL() {
        return (C978470bSc) LIZLLL.getValue();
    }

    public static C978470bSc LJ() {
        return (C978470bSc) LJ.getValue();
    }

    public static void LJII() {
        if (!LJIILL) {
            C990180blV c990180blVLIZJ = LIZJ();
            String str = LJIIZILJ;
            c990180blVLIZJ.getClass();
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                try {
                    HashMap map = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
                    Intrinsics.checkNotNull(map);
                    for (Map.Entry entry : map.entrySet()) {
                        c990180blVLIZJ.LIZIZ((String) entry.getKey(), (String) entry.getValue(), NearbyMonitorParameterType.METRIC);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.mon.nea149", "seser1lat3", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        if (C990170blU.LIZIZ && !C994500bsT.LIZ()) {
            LIZJ().LIZIZ("degradation_time", String.valueOf(C990170blU.LIZ * CameraPositionSearchWaitTime.DEFAULT), NearbyMonitorParameterType.METRIC);
        }
        LIZJ().LIZIZ("is_switch", C987580bhJ.LIZ(LJIIIIZZ), NearbyMonitorParameterType.METRIC);
        LIZJ().report();
    }

    public static void LJI(long j, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (LJJIFFI) {
            return;
        }
        LJJIFFI = true;
        LJJI = true;
        LJJIII = reason;
        if (LJII <= 0) {
            LJII = j - LJIILLIIL;
        }
        if (C012N.LIZ) {
            if (!LJJII) {
                LJIIIIZZ(2, j, reason, true);
                LJIIIZ(2, j, 1, reason, true);
            } else {
                LJIIIZ(2, j, 3, reason, true);
            }
        }
    }

    public static void LJFF(long j, InterruptedReason reason, Aweme aweme) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (LJJII) {
            return;
        }
        LJJII = true;
        long j2 = LJFF;
        if (j2 > 0) {
            long j3 = LJIILLIIL;
            if (j3 > 0 && j >= j3 && j >= j2) {
                if (LJI <= 0) {
                    LJI = j - j3;
                }
                C990180blV c990180blVLIZJ = LIZJ();
                c990180blVLIZJ.getClass();
                c990180blVLIZJ.LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                c990180blVLIZJ.LIZIZ("total_time_visible", String.valueOf(j - LJFF), NearbyMonitorParameterType.METRIC);
                c990180blVLIZJ.LIZIZ("total_time_create", String.valueOf(j - LJIILLIIL), NearbyMonitorParameterType.METRIC);
                c990180blVLIZJ.LIZIZ("interrupted_reason", reason.getValue(), NearbyMonitorParameterType.METRIC);
                if (aweme == null) {
                    c990180blVLIZJ.LIZIZ("aweme_type", GeckoXAdapter.INVALID_BUCKET_ID, NearbyMonitorParameterType.METRIC);
                } else {
                    c990180blVLIZJ.LIZIZ("aweme_type", String.valueOf(aweme.getAwemeType()), NearbyMonitorParameterType.METRIC);
                }
                LJII();
                if (C012N.LIZ) {
                    if (!LJJIFFI) {
                        LJIIIIZZ(1, j, reason.getValue(), true);
                        LJIIIZ(1, j, 1, reason.getValue(), true);
                        return;
                    } else {
                        LJIIIZ(1, j, 2, reason.getValue(), true);
                        return;
                    }
                }
                LJIIIIZZ(1, j, reason.getValue(), true);
                LJIIIZ(1, j, 1, reason.getValue(), true);
            }
        }
    }

    public final void LIZ(long j, Aweme aweme, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (LJJII) {
            return;
        }
        LJJII = true;
        long j2 = LJFF;
        if (j2 > 0) {
            long j3 = LJIILLIIL;
            if (j3 > 0 && j >= j3 && j >= j2) {
                if (LJI <= 0) {
                    LJI = j - j3;
                }
                C990180blV c990180blVLIZJ = LIZJ();
                if (aweme == null) {
                    c990180blVLIZJ.getClass();
                    c990180blVLIZJ.LIZIZ("aweme_type", GeckoXAdapter.INVALID_BUCKET_ID, NearbyMonitorParameterType.METRIC);
                } else {
                    String strValueOf = String.valueOf(aweme.getAwemeType());
                    c990180blVLIZJ.getClass();
                    c990180blVLIZJ.LIZIZ("aweme_type", strValueOf, NearbyMonitorParameterType.METRIC);
                }
                c990180blVLIZJ.getClass();
                c990180blVLIZJ.LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                c990180blVLIZJ.LIZIZ("total_time_visible", String.valueOf(j - LJFF), NearbyMonitorParameterType.METRIC);
                c990180blVLIZJ.LIZIZ("total_time_create", String.valueOf(j - LJIILLIIL), NearbyMonitorParameterType.METRIC);
                if (!LJIILL) {
                    c990180blVLIZJ.LIZIZ("request_start_time", String.valueOf(LJIJJ - LJIILLIIL), NearbyMonitorParameterType.METRIC);
                }
                c990180blVLIZJ.LIZIZ("data_show_time", String.valueOf(j - LJIJI), NearbyMonitorParameterType.METRIC);
                c990180blVLIZJ.LIZIZ("data_load_time", String.valueOf(LJIJI - LJIJJ), NearbyMonitorParameterType.METRIC);
                LJII();
                if (C012N.LIZ) {
                    if (LJJIFFI) {
                        getClass();
                        LJIIIZ(2, j, 0, "", false);
                        return;
                    } else {
                        LJIIIIZZ(1, j, "", false);
                        return;
                    }
                }
                LJIIIIZZ(1, j, "", false);
                getClass();
                LJIIIZ(1, j, 0, "", false);
            }
        }
    }

    public static void LJIIIIZZ(int i, long j, String str, boolean z) {
        String str2;
        if (LJJIIJ) {
            return;
        }
        LJJIIJ = true;
        LIZLLL().LIZIZ("area_type", String.valueOf(i), NearbyMonitorParameterType.METRIC);
        LIZLLL().LIZIZ("total_time_create", String.valueOf(j - LJIILLIIL), NearbyMonitorParameterType.METRIC);
        LIZLLL().LIZIZ("total_time_visible", String.valueOf(j - LJFF), NearbyMonitorParameterType.METRIC);
        C978470bSc c978470bScLIZLLL = LIZLLL();
        String str3 = "0";
        if (!LJIILL) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c978470bScLIZLLL.LIZIZ("is_pre_request", str2, NearbyMonitorParameterType.METRIC);
        if (z) {
            LIZLLL().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
            LIZLLL().LIZIZ("interrupted_reason", str, NearbyMonitorParameterType.METRIC);
        } else {
            LIZLLL().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
        }
        LIZLLL().LIZIZ("dual", "0", NearbyMonitorParameterType.METRIC);
        if (LJJI) {
            LIZLLL().LIZIZ("diamond_fmp_sdk_success", "0", NearbyMonitorParameterType.METRIC);
            LIZLLL().LIZIZ("diamond_fmp_sdk_result", LJJIII, NearbyMonitorParameterType.METRIC);
        } else {
            LIZLLL().LIZIZ("diamond_fmp_sdk_success", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
        }
        if (LJIILL) {
            LIZLLL().LIZIZ("pre_mode", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
        }
        C978470bSc c978470bScLIZLLL2 = LIZLLL();
        if (LJIJ) {
            str3 = "3";
        }
        c978470bScLIZLLL2.LIZIZ("cache_mode", str3, NearbyMonitorParameterType.METRIC);
        LIZLLL().LIZIZ("is_switch", C987580bhJ.LIZ(LJIIIIZZ), NearbyMonitorParameterType.METRIC);
        LIZLLL().LJ();
    }

    public static void LJIIIZ(int i, long j, int i2, String str, boolean z) {
        String str2;
        String str3;
        if (LJJIIJZLJL) {
            return;
        }
        LJJIIJZLJL = true;
        Iterator it = ((ArrayList) LJJIIZ).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        LJ().LIZIZ("area_type", String.valueOf(i), NearbyMonitorParameterType.METRIC);
        LJ().LIZIZ("total_time_create", String.valueOf(j - LJIILLIIL), NearbyMonitorParameterType.METRIC);
        LJ().LIZIZ("total_time_visible", String.valueOf(j - LJFF), NearbyMonitorParameterType.METRIC);
        C978470bSc c978470bScLJ = LJ();
        if (!LJIILL) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c978470bScLJ.LIZIZ("is_pre_request", str2, NearbyMonitorParameterType.METRIC);
        if (z) {
            LJ().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
            LJ().LIZIZ("interrupted_reason", str, NearbyMonitorParameterType.METRIC);
            LJ().LIZIZ("interrupted_scene", String.valueOf(i2), NearbyMonitorParameterType.METRIC);
            if (LJJI) {
                LJ().LIZIZ("diamond_fmp_sdk_success", "0", NearbyMonitorParameterType.METRIC);
                LJ().LIZIZ("diamond_fmp_sdk_result", LJJIII, NearbyMonitorParameterType.METRIC);
            } else {
                LJ().LIZIZ("diamond_fmp_sdk_success", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
            }
        } else {
            LJ().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
        }
        LJ().LIZIZ("dual", "0", NearbyMonitorParameterType.METRIC);
        C978470bSc c978470bScLJ2 = LJ();
        if (!LJIJ) {
            str3 = "0";
        } else {
            str3 = "3";
        }
        c978470bScLJ2.LIZIZ("cache_mode", str3, NearbyMonitorParameterType.METRIC);
        if (C012N.LIZ) {
            if (LJI > 0 && LJII > 0) {
                LJ().LIZIZ("feed_diamond_time_diff", String.valueOf(Math.abs(LJI - LJII)), NearbyMonitorParameterType.METRIC);
            }
            LJ().LIZIZ("feed_total_time", String.valueOf(LJI), NearbyMonitorParameterType.METRIC);
            LJ().LIZIZ("diamond_total_time", String.valueOf(LJII), NearbyMonitorParameterType.METRIC);
        } else {
            LJ().LIZIZ("feed_diamond_time_diff", "0", NearbyMonitorParameterType.METRIC);
            LJ().LIZIZ("feed_total_time", String.valueOf(j - LJIILLIIL), NearbyMonitorParameterType.METRIC);
            LJ().LIZIZ("diamond_total_time", String.valueOf(j - LJIILLIIL), NearbyMonitorParameterType.METRIC);
        }
        LJ().LIZIZ("is_switch", C987580bhJ.LIZ(LJIIIIZZ), NearbyMonitorParameterType.METRIC);
        LJ().LJ();
        C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
        NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(NearbyPageType.TAB_NEARBY);
        if (nearbyFeedColdCacheManagerLIZ != null) {
            nearbyFeedColdCacheManagerLIZ.LJIIJ(j - LJIILLIIL);
        }
    }
}
