package com.ss.android.ugc.aweme.wavepublish;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ScanSrcImageUploadTask$monitorUpload$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ Integer $errorCode;
    public final /* synthetic */ int $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanSrcImageUploadTask$monitorUpload$1(int i, long j, Integer num) {
        super(1);
        this.$status = i;
        this.$duration = j;
        this.$errorCode = num;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", this.$status);
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("code", this.$errorCode);
        return Unit.INSTANCE;
    }
}
