package com.bytedance.ies.im.core.opt;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SDKConversationNotLoadBugFixer {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(106));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(107));

    public static void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Lazy lazy = LIZIZ;
        if (((List) lazy.getValue()).size() >= 20) {
            ((List) lazy.getValue()).remove(0);
        }
        List list = (List) lazy.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(": ");
        sb.append(str);
        list.add(StringBuilderCache.release(sb));
    }
}
