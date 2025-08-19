package com.ss.android.ugc.aweme.social.camera.exp;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("social_camera_bottom_tab_hint_color")
/* loaded from: classes.dex */
public final class SocialCameraBottomTabHintColorSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SocialCameraBottomTabHintColorSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.social.camera.exp.SocialCameraBottomTabHintColorSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("social_camera_bottom_tab_hint_color", "#13C14A");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^#([0-9a-fA-F]{6})$");
}
