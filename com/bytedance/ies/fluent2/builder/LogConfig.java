package com.bytedance.ies.fluent2.builder;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LogConfig<Item> {
    public final Function1<Item, String> LIZ;
    public final Function2<String, String, Unit> LIZIZ;

    /* loaded from: classes40.dex */
    public static final class Builder<Item> {
        public final Function1<? super Item, String> LIZ = AFLambdaS403S0000000_44.get$arr$(4);
        public Function2<? super String, ? super String, Unit> LIZIZ;
    }

    public LogConfig(Function1 function1, Function2 function2) {
        this.LIZ = function1;
        this.LIZIZ = function2;
    }

    public final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Function2<String, String, Unit> function2 = this.LIZIZ;
        if (function2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(tag);
            sb.append(']');
            function2.invoke(StringBuilderCache.release(sb), msg);
        }
    }
}
