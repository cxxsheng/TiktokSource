package com.ss.android.ugc.aweme.album.ilasdk;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ILASDKMobHelper$mobILAScanAssets$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ int $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILASDKMobHelper$mobILAScanAssets$1(long j, int i, int i2) {
        super(1);
        this.$duration = j;
        this.$count = i;
        this.$status = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("count", this.$count);
        creativeMobEvent.appendParam("status", this.$status);
        return Unit.INSTANCE;
    }
}
