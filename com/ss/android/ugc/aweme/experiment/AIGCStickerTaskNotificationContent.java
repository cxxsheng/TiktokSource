package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tool_ai_prop_async_notification_content")
/* loaded from: classes.dex */
public final class AIGCStickerTaskNotificationContent {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AIGCStickerTaskNotificationContent$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.AIGCStickerTaskNotificationContent$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tool_ai_prop_async_notification_content", 31744, "AI 特效");
        }
    });
}
