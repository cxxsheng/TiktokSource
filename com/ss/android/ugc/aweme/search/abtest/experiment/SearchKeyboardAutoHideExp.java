package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_keyboard_auto_hide")
/* loaded from: classes20.dex */
public final class SearchKeyboardAutoHideExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(525));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
