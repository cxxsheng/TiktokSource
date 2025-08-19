package com.bytedance.locallife.aweme.groupon.guesslike.vm;

import X.C1870200yet;
import android.content.Context;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TempoContextVM {
    public static final WeakHashMap<Context, C1870200yet> LIZJ = new WeakHashMap<>();
    public final Context LIZ;
    public final Lazy LIZIZ;

    public TempoContextVM(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 167));
    }
}
