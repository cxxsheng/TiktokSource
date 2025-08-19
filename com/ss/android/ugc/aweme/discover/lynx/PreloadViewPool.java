package com.ss.android.ugc.aweme.discover.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PreloadViewPool<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(177));

    public final synchronized void LIZ(String viewKey, T t2) {
        Intrinsics.checkNotNullParameter(viewKey, "viewKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("put pool:");
        sb.append(hashCode());
        sb.append("  key: ");
        sb.append(viewKey);
        sb.append(" view: ");
        sb.append(t2.hashCode());
        StringBuilderCache.release(sb);
        Stack stack = (Stack) ((Map) this.LIZ.getValue()).get(viewKey);
        if (stack == null) {
            stack = new Stack();
            ((Map) this.LIZ.getValue()).put(viewKey, stack);
        }
        stack.push(t2);
    }
}
