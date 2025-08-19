package com.ss.android.ugc.aweme.school.select.config;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("same_city_school_text")
/* loaded from: classes.dex */
public final class SameCitySchoolTextSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SameCitySchoolTextSetting$result$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.school.select.config.SameCitySchoolTextSetting$result$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("same_city_school_text", "查看同城校园");
        }
    });
}
