package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("ecom_search_middle_back_show_keyboard")
/* loaded from: classes20.dex */
public final class SearchIntermediateKeyboardSettings {
    public static final SearchIntermediateKeyboardSettings INSTANCE = new SearchIntermediateKeyboardSettings();
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    public final boolean isAlways() {
        return LIZIZ;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(989));
        LIZ = lazy;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        boolean z = true;
        if (iIntValue != 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
