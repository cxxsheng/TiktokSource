package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_under_age_verify_content")
/* loaded from: classes.dex */
public final class UnderAgeVerifySetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UnderAgeVerifySetting$content$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeVerifySetting$content$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("im_under_age_verify_content", "为保护你的信息和安全，需要进行实名认证后才能继续聊天，认证完成前将无法使用私信功能。");
        }
    });
}
