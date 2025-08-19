package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class InfiniAIStickerMobExtKt$mobAICreationMultipleStylesSingleDownload$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ boolean $isNewMultipleStyles;
    public final /* synthetic */ int $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAIStickerMobExtKt$mobAICreationMultipleStylesSingleDownload$1(long j, String str, int i, boolean z) {
        super(1);
        this.$duration = j;
        this.$effectId = str;
        this.$status = i;
        this.$isNewMultipleStyles = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String str;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("effect_id", this.$effectId);
        creativeMobEvent.appendParam("status", this.$status);
        if (this.$isNewMultipleStyles) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_multi_style", str);
        return Unit.INSTANCE;
    }
}
