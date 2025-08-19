package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class KtvRestoreHandler$Companion$monitorResDownloadFailed$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $msg;
    public final /* synthetic */ String $source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRestoreHandler$Companion$monitorResDownloadFailed$1(String str, String str2, long j) {
        super(1);
        this.$msg = str;
        this.$source = str2;
        this.$duration = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("errorMsg", this.$msg);
        creativeMobEvent.appendParam("source", this.$source);
        creativeMobEvent.appendParam("duration", String.valueOf(this.$duration));
        return Unit.INSTANCE;
    }
}
