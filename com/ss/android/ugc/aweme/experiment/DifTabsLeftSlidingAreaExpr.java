package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("left_sliding_area_widths_of_different_tabs")
/* loaded from: classes.dex */
public final class DifTabsLeftSlidingAreaExpr {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DifTabsLeftSlidingAreaExpr$leftSlidingAreaWidthsConfig$2) new Function0<Map<String, ? extends Double>>() { // from class: com.ss.android.ugc.aweme.experiment.DifTabsLeftSlidingAreaExpr$leftSlidingAreaWidthsConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Double> invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                Lazy lazy = DifTabsLeftSlidingAreaExpr.LIZ;
                return (Map) aBManager.getValueSafely(true, "left_sliding_area_widths_of_different_tabs", 31744, Map.class, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.DifTabsLeftSlidingAreaExpr$leftSlidingAreaWidthsConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy2 = DifTabsLeftSlidingAreaExpr.LIZ;
                return null;
            }
        }
    });

    public static Map LIZ() {
        return (Map) LIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        Map mapLIZ;
        Map mapLIZ2;
        Map mapLIZ3;
        Double d;
        Double d2 = null;
        if (str == null) {
            try {
                Map mapLIZ4 = LIZ();
                if (mapLIZ4 != null) {
                    d2 = (Double) mapLIZ4.get("enable");
                }
                if (Intrinsics.areEqual(d2, 1.0d) && (mapLIZ = LIZ()) != null) {
                    if (mapLIZ.size() > 2) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.dif2", "isop", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        if (LIZ() != null) {
            Map mapLIZ5 = LIZ();
            if (mapLIZ5 != null) {
                d2 = (Double) mapLIZ5.get("enable");
            }
            if (Intrinsics.areEqual(d2, 1.0d) && (mapLIZ2 = LIZ()) != null && mapLIZ2.size() > 2 && (mapLIZ3 = LIZ()) != null && (d = (Double) mapLIZ3.get(str)) != null && d.doubleValue() > 0.0d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
