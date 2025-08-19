package com.ss.android.ugc.aweme.compliance.protection.timelock.config;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("teen_content_preference_lynx_url")
/* loaded from: classes.dex */
public final class TeenContentPreferenceLynxSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TeenContentPreferenceLynxSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.compliance.protection.timelock.config.TeenContentPreferenceLynxSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("teen_content_preference_lynx_url", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/ky/fe/lynx/ky_fe_content_adjust_lynx/lynx/kyApp/pages/ContentAdjust/template.js");
        }
    });
}
