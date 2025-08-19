package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_ug_code_settings")
/* loaded from: classes.dex */
public final class SearchUgCodeSettings {

    @Group(isDefault = true, value = "空")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchUgCodeSettings$disabledFeatures$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.search.abtest.settings.SearchUgCodeSettings$disabledFeatures$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = SearchUgCodeSettings.LIZ;
            ?? r0 = (Object[]) settingsManager.getValueSafely("search_ug_code_settings", String[].class, strArr);
            if (r0 == 0) {
                String[] strArr2 = SearchUgCodeSettings.LIZ;
            } else {
                strArr = r0;
            }
            return ArraysKt___ArraysKt.toList(strArr);
        }
    });
}
