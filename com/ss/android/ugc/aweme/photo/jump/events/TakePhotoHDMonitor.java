package com.ss.android.ugc.aweme.photo.jump.events;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VESize;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S0310000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TakePhotoHDMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final long j, final boolean z, final boolean z2) {
        CreativeMonitorExperiment.LJII("hd_image_take_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.events.TakePhotoHDMonitor$mobHDImageTakeResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", System.currentTimeMillis() - j);
                creativeMobEvent.appendParam("success", Boolean.valueOf(z));
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("discard", Boolean.valueOf(z2));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(final long j, final long j2, final long j3, final long j4) {
        CreativeMonitorExperiment.LJII("hd_image_take_success", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.events.TakePhotoHDMonitor$mobHDImageTakeSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("take_photo_total_duration", j2 - j);
                creativeMobEvent.appendParam("picture_take_time", j3);
                creativeMobEvent.appendParam("render_effect_time", j4);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(VESize vESize, Integer num, boolean z, List list) {
        if (vESize != null && num != null) {
            num.intValue();
            CreativeMonitorExperiment.LJII("hd_image_picture_size", new ALambdaS22S0310000_16(vESize, (VESize) num, (Integer) z, (boolean) list, (List<? extends VESize>) 0));
        }
    }
}
