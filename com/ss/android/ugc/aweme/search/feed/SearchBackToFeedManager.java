package com.ss.android.ugc.aweme.search.feed;

import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class SearchBackToFeedManager {
    public static int LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS324S0000000_26.get$arr$(750));
    public static String LIZJ = "";

    @JvmStatic
    public static final void LIZ(String str) {
        if (str != null) {
            ((HashSet) LIZIZ.getValue()).add(str);
        }
    }
}
