package com.ss.android.ugc.aweme.wavepublish.wavetools;

import X.InterfaceC620502Nk;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TEAReporter implements InterfaceC620502Nk {
    @Override // X.InterfaceC620502Nk
    public final void report(String spaceName, final Map<String, String> fields) {
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(fields, "fields");
        CreativeMonitorExperiment.LJII(spaceName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.wavetools.TEAReporter.report.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(fields);
                return Unit.INSTANCE;
            }
        });
    }
}
