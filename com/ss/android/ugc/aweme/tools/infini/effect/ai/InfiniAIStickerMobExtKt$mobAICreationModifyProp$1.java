package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class InfiniAIStickerMobExtKt$mobAICreationModifyProp$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ Integer $errorCode;
    public final /* synthetic */ boolean $isNewMultipleStyles;
    public final /* synthetic */ List<String> $keywords;
    public final /* synthetic */ int $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAIStickerMobExtKt$mobAICreationModifyProp$1(int i, long j, String str, Integer num, List<String> list, boolean z) {
        super(1);
        this.$status = i;
        this.$duration = j;
        this.$effectId = str;
        this.$errorCode = num;
        this.$keywords = list;
        this.$isNewMultipleStyles = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String strJoinToString$default;
        String str;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", this.$status);
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("effect_id", this.$effectId);
        creativeMobEvent.appendParam("error_code", this.$errorCode);
        List<String> list = this.$keywords;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        creativeMobEvent.appendParam("keywords", strJoinToString$default);
        if (this.$isNewMultipleStyles) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_multi_style", str);
        return Unit.INSTANCE;
    }
}
