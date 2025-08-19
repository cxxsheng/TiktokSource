package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$mobTemplateRequestCustomInfo$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $success;
    public final /* synthetic */ String $templateId;
    public final /* synthetic */ String $type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$mobTemplateRequestCustomInfo$1(long j, String str, boolean z, String str2) {
        super(1);
        this.$duration = j;
        this.$type = str;
        this.$success = z;
        this.$templateId = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("type", this.$type);
        creativeMobEvent.appendParam("success", this.$success ? 1 : 0);
        creativeMobEvent.appendParam("template_id", this.$templateId);
        return Unit.INSTANCE;
    }
}
