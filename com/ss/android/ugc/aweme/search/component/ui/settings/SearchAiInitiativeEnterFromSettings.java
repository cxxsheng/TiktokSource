package com.ss.android.ugc.aweme.search.component.ui.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("search_ai_initiative_enter_from")
/* loaded from: classes.dex */
public final class SearchAiInitiativeEnterFromSettings {

    @Group(isDefault = true, value = "空")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchAiInitiativeEnterFromSettings$enabledEnterFromList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiInitiativeEnterFromSettings$enabledEnterFromList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = SearchAiInitiativeEnterFromSettings.LIZ;
            String[] strArr2 = (String[]) settingsManager.getValueSafely("search_ai_initiative_enter_from", String[].class, strArr);
            if (strArr2 == null) {
                String[] strArr3 = SearchAiInitiativeEnterFromSettings.LIZ;
                return strArr;
            }
            return strArr2;
        }
    });

    public static boolean LIZ(String str, String str2) {
        if (str != null && str.length() != 0) {
            Lazy lazy = LIZIZ;
            String[] strArr = (String[]) lazy.getValue();
            if (strArr != null && strArr.length != 0) {
                if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(':');
                    sb.append(str2);
                    str = StringBuilderCache.release(sb);
                }
                return ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), str);
            }
        }
        return false;
    }
}
