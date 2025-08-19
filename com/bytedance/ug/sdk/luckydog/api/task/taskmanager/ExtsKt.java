package com.bytedance.ug.sdk.luckydog.api.task.taskmanager;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public final class ExtsKt {
    public static final boolean onFalse(boolean z, Function1<? super Boolean, Unit> function1) {
        if (!z) {
            function1.invoke(Boolean.valueOf(z));
        }
        return z;
    }

    public static final boolean onTrue(boolean z, Function1<? super Boolean, Unit> function1) {
        if (z) {
            function1.invoke(Boolean.valueOf(z));
        }
        return z;
    }

    public static final String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("func: ");
        sb.append(str);
        sb.append(", exception caught: ");
        if (str2 == null) {
            str2 = "nil";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
