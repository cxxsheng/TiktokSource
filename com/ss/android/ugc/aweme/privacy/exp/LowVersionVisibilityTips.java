package com.ss.android.ugc.aweme.privacy.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("low_version_visibility_tips")
/* loaded from: classes.dex */
public final class LowVersionVisibilityTips {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.privacy.exp.LowVersionVisibilityTips$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("low_version_visibility_tips", "当前作品在低版本不支持修改可见性，请升级到高版本");
        }
    });
}
