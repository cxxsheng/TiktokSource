package com.ss.android.ugc.aweme.session.log;

import android.content.Intent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SessionEvent {
    @JvmStatic
    public static final void LIZ(Intent intent, final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (intent == null) {
            return;
        }
        final long longExtra = intent.getLongExtra("tools_intent_session_start_time", 0L);
        if (longExtra > 0) {
            CreativeMonitorExperiment.LJII("tools_intent_session", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.session.log.SessionEvent$mobIntentUnpackConsumed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("tools_intent_session_unpack_time", System.currentTimeMillis() - longExtra);
                    creativeMobEvent.appendParam("tools_intent_session_unpack_scene", scene);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
