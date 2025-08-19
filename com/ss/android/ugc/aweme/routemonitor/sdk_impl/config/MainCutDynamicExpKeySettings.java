package com.ss.android.ugc.aweme.routemonitor.sdk_impl.config;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("main_cut_dynamic_exp_key_settings")
/* loaded from: classes.dex */
public final class MainCutDynamicExpKeySettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MainCutDynamicExpKeySettings$ketSet$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.MainCutDynamicExpKeySettings$ketSet$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Lazy lazy = MainCutDynamicExpKeySettings.LIZ;
            Object[] objArr = (Object[]) settingsManager.getValueSafely("main_cut_dynamic_exp_key_settings", String[].class, null);
            if (objArr == null) {
                return null;
            }
            return ArraysKt___ArraysKt.toSet(objArr);
        }
    });
}
