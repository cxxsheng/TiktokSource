package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("comment_protection_mode_title")
/* loaded from: classes.dex */
public final class CommentProtectionModeTitleSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommentProtectionModeTitleSettings$title$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.CommentProtectionModeTitleSettings$title$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("comment_protection_mode_title", "评论区保护模式");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
