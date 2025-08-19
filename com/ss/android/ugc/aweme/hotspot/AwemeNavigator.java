package com.ss.android.ugc.aweme.hotspot;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AwemeNavigator {
    public boolean LIZ;
    public final WeakReference<Context> LIZIZ;
    public final Lazy LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public AwemeNavigator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = new WeakReference<>(context);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 295));
    }
}
