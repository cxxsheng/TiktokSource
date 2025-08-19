package com.ss.android.ugc.aweme.sticker.channel.download;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class EffectFileDownloadResolver$mobDownloadEvent$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ String $errorCode;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ boolean $success;
    public final /* synthetic */ String $taskId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectFileDownloadResolver$mobDownloadEvent$1(String str, boolean z, long j, String str2, String str3) {
        super(1);
        this.$taskId = str;
        this.$success = z;
        this.$startTime = j;
        this.$errorCode = str2;
        this.$errorMsg = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("task_id", this.$taskId);
        creativeMobEvent.appendParam("status", !this.$success ? 1 : 0);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - this.$startTime);
        creativeMobEvent.appendParamIfNotNull("error_code", this.$errorCode);
        creativeMobEvent.appendParamIfNotNull("error_msg", this.$errorMsg);
        return Unit.INSTANCE;
    }
}
