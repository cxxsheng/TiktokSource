package com.ss.android.ugc.aweme.album.flow;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AwemeFaceDetectFlowControlNextService$mobPerformState$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Long $duration;
    public final /* synthetic */ Double $rate;
    public final /* synthetic */ String $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeFaceDetectFlowControlNextService$mobPerformState$1(String str, Double d, Long l) {
        super(0);
        this.$state = str;
        this.$rate = d;
        this.$duration = l;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        final String str = this.$state;
        final Double d = this.$rate;
        final Long l = this.$duration;
        CreativeMonitorExperiment.LJII("im_face_puzzle_perform_state", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.flow.AwemeFaceDetectFlowControlNextService$mobPerformState$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("action_type", "face_detect");
                creativeMobEvent.appendParam("stage", "album");
                creativeMobEvent.appendParam("state", str);
                Double d2 = d;
                if (d2 != null) {
                    creativeMobEvent.appendParam("facial_cover_rate", Double.valueOf(d2.doubleValue()));
                }
                Long l2 = l;
                if (l2 != null) {
                    creativeMobEvent.appendParam("duration", l2.longValue());
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }
}
