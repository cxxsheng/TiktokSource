package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class InfiniAIStickerMobExtKt$mobAICreationEditLoading$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ String $aiSuiteType;
    public final /* synthetic */ String $aiType;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ boolean $fromDraft;
    public final /* synthetic */ boolean $isNewMultipleStyles;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAIStickerMobExtKt$mobAICreationEditLoading$1(long j, String str, boolean z, String str2, String str3, boolean z2) {
        super(1);
        this.$duration = j;
        this.$effectId = str;
        this.$fromDraft = z;
        this.$aiType = str2;
        this.$aiSuiteType = str3;
        this.$isNewMultipleStyles = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String str;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("effect_id", this.$effectId);
        creativeMobEvent.appendParam("is_draft", this.$fromDraft ? 1 : 0);
        String str2 = this.$aiType;
        if (str2 != null) {
            creativeMobEvent.appendParam("ai_type", str2);
        }
        String str3 = this.$aiSuiteType;
        if (str3 != null) {
            creativeMobEvent.appendParam("ai_suite_type", str3);
        }
        if (this.$isNewMultipleStyles) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_multi_style", str);
        return Unit.INSTANCE;
    }
}
