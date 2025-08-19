package com.ss.android.ugc.aweme.search.component.ui.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_ai_voice_search_source")
/* loaded from: classes20.dex */
public final class SearchAiVoiceSearchSourceSettings {

    @Group(isDefault = true, value = "空")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(704));

    public static boolean LIZ(String str) {
        if (str.length() != 0) {
            Lazy lazy = LIZIZ;
            String[] strArr = (String[]) lazy.getValue();
            if (strArr != null && strArr.length != 0) {
                return ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), str);
            }
        }
        return false;
    }
}
