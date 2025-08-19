package com.ss.android.ugc.aweme.comment.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("comment_time_text_extra_regular_expression")
/* loaded from: classes.dex */
public final class TimeCommentRegexSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TimeCommentRegexSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.comment.settings.TimeCommentRegexSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("comment_time_text_extra_regular_expression", "((?<![0-9:：])([0-9]?[0-9])[：:]([0-5][0-9])[：:]([0-5][0-9])(?![0-9:：]))|((?<![0-9:：])(([0-5]?[0-9])[：:]([0-5][0-9]))(?![0-9：:]))");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
