package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_iteration_code_settings")
/* loaded from: classes20.dex */
public final class SearchIterationCodeSettings {

    @Group(isDefault = true, value = "空")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(590));

    public static boolean LIZ() {
        return LIZIZ("fix_multi_column_ui_20240702");
    }

    public static boolean LIZIZ(String str) {
        if (str.length() != 0) {
            Lazy lazy = LIZIZ;
            if (!((List) lazy.getValue()).isEmpty()) {
                return ((List) lazy.getValue()).contains(str);
            }
        }
        return false;
    }
}
