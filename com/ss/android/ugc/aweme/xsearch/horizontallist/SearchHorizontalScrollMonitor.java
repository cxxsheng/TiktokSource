package com.ss.android.ugc.aweme.xsearch.horizontallist;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchHorizontalScrollMonitor {
    public final Context LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public Function0<Unit> LIZLLL;

    public SearchHorizontalScrollMonitor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_horizontal_");
        sb.append(hashCode());
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1065));
    }
}
