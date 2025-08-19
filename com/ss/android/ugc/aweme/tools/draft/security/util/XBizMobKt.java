package com.ss.android.ugc.aweme.tools.draft.security.util;

import X.AbstractC2383301IBh;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS3S2110100_50;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class XBizMobKt {
    public static final void LJII() {
        CreativeMonitorExperiment.LJII("xbiz_event_upload_perf", AFLambdaS395S0000000_37.get$arr$(120));
    }

    public static final void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        CreativeMonitorExperiment.LJII("xbiz_db_read_perf", new ALambdaS67S1000000_16(tag, 38));
    }

    public static final void LJFF(XBizEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CreativeMonitorExperiment.LJII("xbiz_event_push_perf", new ALambdaS902S0100000_18(event, 428));
    }

    public static final void LIZJ(AbstractC2383301IBh data, String tag) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tag, "tag");
        CreativeMonitorExperiment.LJII("xbiz_db_write_perf", new ALambdaS174S1100000_50(data, tag, 25));
    }

    public static final void LJ(XBizEvent event, long j) {
        Intrinsics.checkNotNullParameter(event, "event");
        CreativeMonitorExperiment.LJII("xbiz_event_push_done_perf", new ALambdaS46S0100100_18(event, j, 8));
    }

    public static final void LIZIZ(final long j, final String tag, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        CreativeMonitorExperiment.LJII("xbiz_db_read_done_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.util.XBizMobKt$mobDBReadDone$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("tag", tag);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("is_success", ObjectExtKt.toInt(z));
                creativeMobEvent.appendParam("error_reason", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJI(final int i, final long j, final int i2, final String str, final boolean z) {
        CreativeMonitorExperiment.LJII("xbiz_event_upload_done_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.util.XBizMobKt$mobEventUploadDonePerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("event_count", i);
                creativeMobEvent.appendParam("success_count", i2);
                creativeMobEvent.appendParam("is_success", ObjectExtKt.toInt(z));
                creativeMobEvent.appendParam("error_reason", str);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZLLL(AbstractC2383301IBh data, String tag, long j, boolean z, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tag, "tag");
        CreativeMonitorExperiment.LJII("xbiz_db_write_done_perf", new ALambdaS3S2110100_50(data, tag, j, z, str, 2));
    }
}
