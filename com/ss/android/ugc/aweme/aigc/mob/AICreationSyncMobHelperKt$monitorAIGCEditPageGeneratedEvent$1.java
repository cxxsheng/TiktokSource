package com.ss.android.ugc.aweme.aigc.mob;

import X.C418540GMn;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes2.dex */
public final class AICreationSyncMobHelperKt$monitorAIGCEditPageGeneratedEvent$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $aigcType;
    public final /* synthetic */ boolean $isCreateRole;
    public final /* synthetic */ boolean $isSyncGenerated;
    public final /* synthetic */ boolean $needGenerateSticker;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ int $status;
    public final /* synthetic */ String $stickerId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationSyncMobHelperKt$monitorAIGCEditPageGeneratedEvent$1(long j, int i, String str, int i2, boolean z, boolean z2, boolean z3) {
        super(1);
        this.$startTime = j;
        this.$status = i;
        this.$stickerId = str;
        this.$aigcType = i2;
        this.$isSyncGenerated = z;
        this.$needGenerateSticker = z2;
        this.$isCreateRole = z3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
        creativeMobEvent.appendParam("status_code", this.$status);
        creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
        String str = this.$stickerId;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("sticker_id", str);
        creativeMobEvent.appendParam("aigc_type", C418540GMn.LJJL(Integer.valueOf(this.$aigcType)));
        creativeMobEvent.appendParam("is_sync_generated", this.$isSyncGenerated ? 1 : 0);
        creativeMobEvent.appendParam("need_generate_sticker", this.$needGenerateSticker ? 1 : 0);
        creativeMobEvent.appendParam("is_create_role", this.$isCreateRole ? 1 : 0);
        return Unit.INSTANCE;
    }
}
