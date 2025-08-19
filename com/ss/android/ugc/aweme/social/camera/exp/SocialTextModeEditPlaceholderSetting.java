package com.ss.android.ugc.aweme.social.camera.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("social_text_mode_edit_placeholder")
/* loaded from: classes.dex */
public final class SocialTextModeEditPlaceholderSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SocialTextModeEditPlaceholderSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.social.camera.exp.SocialTextModeEditPlaceholderSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("social_text_mode_edit_placeholder", "说点什么");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
