package com.ss.android.ugc.aweme.tools.infini.erase.utils;

import X.C1375940lnh;
import X.C1375950lni;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS4S0111000_9;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EraseMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("eraser_cancel", new ALambdaS893S0100000_9(creationData, 921));
    }

    public static void LJIIIIZZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("eraser_compare", new ALambdaS893S0100000_9(creationData, 922));
    }

    public static void LJIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("eraser_redo", new ALambdaS893S0100000_9(creationData, 923));
    }

    public static void LJIIJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("eraser_undo", new ALambdaS893S0100000_9(creationData, 924));
    }

    public static void LIZIZ(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_erase", new ALambdaS80S0110000_9(creationData, z, 36));
    }

    public static void LJII(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("smudge_erase", new ALambdaS80S0110000_9(creationData, z, 37));
    }

    public static void LJIIIZ(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("mosaic_erase", new ALambdaS80S0110000_9(creationData, z, 38));
    }

    public static String LIZ(C1375950lni undoRedoManager, C1375940lnh c1375940lnh) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(undoRedoManager, "undoRedoManager");
        boolean z3 = true;
        if (undoRedoManager.LJFF() || (c1375940lnh != null && c1375940lnh.LIZJ == 0)) {
            z = true;
        } else {
            z = false;
        }
        if (undoRedoManager.LJI() || (c1375940lnh != null && c1375940lnh.LIZJ == 1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!undoRedoManager.LJII() && (c1375940lnh == null || c1375940lnh.LIZJ != 2)) {
            z3 = false;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add("auto");
        }
        if (z2) {
            arrayList.add("manual");
        }
        if (z3) {
            arrayList.add("mosaic");
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static void LIZLLL(CreationData creationData, C1375950lni manager, C1375940lnh c1375940lnh) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(manager, "manager");
        CreativeMonitorExperiment.LJII("eraser_complete", new ALambdaS135S1100000_9(creationData, LIZ(manager, c1375940lnh), 69));
    }

    public static void LJIILJJIL(CreationData creationData, int i, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_erase_start", new ALambdaS4S0111000_9(creationData, i, z, 2));
    }

    public static void LJIILL(CreationData creationData, int i, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_eraser_tab", new ALambdaS4S0111000_9(creationData, i, z, 3));
    }

    public static void LJ(CreationData creationData, int i, String failedReason, C1375950lni manager, C1375940lnh c1375940lnh) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(failedReason, "failedReason");
        Intrinsics.checkNotNullParameter(manager, "manager");
        CreativeMonitorExperiment.LJII("eraser_fail", new ALambdaS4S2101000_9(creationData, i, failedReason, LIZ(manager, c1375940lnh), 4));
    }

    public static void LJFF(String creationId, int i, long j, int i2, String errorMsg, Map extra) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        CreativeMonitorExperiment.LJII("tool_performance_aigc_metric", new EraseMobUtils$mobErasePerf$1(creationId, "failed", j, i, extra, i2, errorMsg));
    }

    public static void LJI(String str, String str2, int i, long j, Map map, int i2) {
        String str3;
        Map mapEmptyMap = map;
        long j2 = j;
        if ((i2 & 8) != 0) {
            j2 = 0;
        }
        if ((i2 & 32) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        if ((i2 & 64) != 0) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        CreativeMonitorExperiment.LJII("tool_performance_aigc_metric", new EraseMobUtils$mobErasePerf$1(str, str2, j2, i, mapEmptyMap, 0, str3));
    }

    public static void LJIIL(final String str, final String str2, final long j, final boolean z, final Map map, final int i, final String str3) {
        CreativeMonitorExperiment.LJII("tool_performance_aigc_metric", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.utils.EraseMobUtils$mobSplitPerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("event_type", str2);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "split");
                creativeMobEvent.appendParam("total_cost", (int) j);
                creativeMobEvent.appendParam("is_preload_split", z ? 1 : 0);
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                }
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("error_msg", str3);
                return Unit.INSTANCE;
            }
        });
    }
}
