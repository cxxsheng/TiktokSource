package com.ss.android.ugc.gamora.editor.ktv.tuning;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class KtvTuningDefaultConfig$monitorFetchReverberationPanel$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ int $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvTuningDefaultConfig$monitorFetchReverberationPanel$1(int i, long j, String str) {
        super(1);
        this.$status = i;
        this.$duration = j;
        this.$errorMsg = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", this.$status);
        creativeMobEvent.appendParam("duration", this.$duration);
        String str = this.$errorMsg;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("error_msg", str);
        return Unit.INSTANCE;
    }
}
