package com.ss.android.ugc.aweme.mv;

import android.util.Log;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CutSameMobForOffline {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function0 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (((Number) ToolsCutsameOfflineMobConfig.LIZ.getValue()).intValue() > 0) {
            CreativeMonitorExperiment.LJII("tools_cutsame_inspect_pv", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.mv.CutSameMobForOffline$mob$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(params.invoke());
                    if (((Number) ToolsCutsameOfflineMobConfig.LIZ.getValue()).intValue() == 2) {
                        creativeMobEvent.appendParam("trance", Log.getStackTraceString(new Throwable("only for trance")));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
