package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ai_clone_comment_guide_text")
/* loaded from: classes.dex */
public final class CommentAiGuideTextConfigSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommentAiGuideTextConfigSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.CommentAiGuideTextConfigSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("ai_clone_comment_guide_text", "评论由AI生成");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
