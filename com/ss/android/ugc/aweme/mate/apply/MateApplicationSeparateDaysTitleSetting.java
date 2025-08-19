package com.ss.android.ugc.aweme.mate.apply;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("mate_application_separate_days_title")
/* loaded from: classes.dex */
public final class MateApplicationSeparateDaysTitleSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.mate.apply.MateApplicationSeparateDaysTitleSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Lazy lazy = MateApplicationSeparateDaysTitleSetting.LIZ;
            Object[] objArr = (Object[]) settingsManager.getValueSafely("mate_application_separate_days_title", String[].class, null);
            if (objArr == null) {
                return null;
            }
            return ArraysKt___ArraysKt.toList(objArr);
        }
    });
}
