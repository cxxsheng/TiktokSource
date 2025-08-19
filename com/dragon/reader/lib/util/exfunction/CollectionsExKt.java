package com.dragon.reader.lib.util.exfunction;

import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class CollectionsExKt {
    public static final <T, R> R mapFirstOrNull(T[] tArr, Function1<? super T, ? extends R> function1) {
        for (T t2 : tArr) {
            R rInvoke = function1.invoke(t2);
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }
}
