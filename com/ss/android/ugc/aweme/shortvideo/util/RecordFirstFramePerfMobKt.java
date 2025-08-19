package com.ss.android.ugc.aweme.shortvideo.util;

import X.C515460K3h;
import X.C8182031l;
import com.ss.android.ugc.aweme.property.ToolRecordFirstFrameEndNumber;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.vesdk.VEInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class RecordFirstFramePerfMobKt {
    public static final C515460K3h LIZ() {
        final ArrayList arrayList = new ArrayList();
        return new C515460K3h(new Function4<Integer, Integer, Float, Long, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.RecordFirstFramePerfMobKt$provideMobRecordCommonBack$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Float f, Long l) {
                RecordFirstFramePerfMobKt.LIZIZ(num.intValue(), num2.intValue(), f.floatValue(), l.longValue(), arrayList, false);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(int i, int i2, float f, long j, ArrayList<C8182031l> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (i == 1000) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 9));
            return;
        }
        if (i == VEInfo.TE_INFO_EFFECT_INIT_START) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 10));
            return;
        }
        if (i == VEInfo.TE_INFO_EFFECT_INIT_FINISH) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 11));
            return;
        }
        if (i == VEInfo.TE_INFO_PREVIEW_SET_SURFACE_DONE) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 12));
            return;
        }
        if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN_TRACK) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 13));
            return;
        }
        if (i == VEInfo.TE_INFO_PREVIEW_NO_EFFECT_FRAME_RENDER_START) {
            return;
        }
        if (i == VEInfo.TE_INFO_PREVIEW_NO_EFFECT_FRAME_RENDER_END) {
            LIZJ(list, i, i2, f, j, z, false);
            return;
        }
        if (i == VEInfo.TE_INFO_PREVIEW_EFFECT_FRAME_RENDER_START) {
            return;
        }
        if (i == VEInfo.TE_INFO_PREVIEW_EFFECT_FRAME_RENDER_END) {
            LIZJ(list, i, i2, f, j, z, true);
            return;
        }
        if (i == 2147473561) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 14));
            return;
        }
        if (i == 2147473562) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 15));
        } else if (i == 2147473563) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 16));
        } else {
            if (i != 2147473564) {
                return;
            }
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(j, 17));
        }
    }

    public static final void LIZJ(ArrayList<C8182031l> arrayList, int i, int i2, float f, long j, boolean z, boolean z2) {
        arrayList.add(new C8182031l(j, i, i2, f, z2));
        if (i2 == ((Number) ToolRecordFirstFrameEndNumber.LIZ.getValue()).intValue()) {
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS44S0210000_16(CollectionsKt___CollectionsKt.toList(arrayList), (List<C8182031l>) z, (boolean) new Ref.LongRef(), (Ref.LongRef) 14));
        }
    }
}
