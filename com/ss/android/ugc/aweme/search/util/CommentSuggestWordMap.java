package com.ss.android.ugc.aweme.search.util;

import android.util.SparseArray;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class CommentSuggestWordMap {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(831));
    public static String LIZIZ;

    @JvmStatic
    public static final String LIZ(Integer num) {
        if (num == null) {
            return null;
        }
        return (String) ((SparseArray) LIZ.getValue()).get(num.intValue());
    }
}
