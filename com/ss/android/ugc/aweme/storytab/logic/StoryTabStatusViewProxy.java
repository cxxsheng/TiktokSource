package com.ss.android.ugc.aweme.storytab.logic;

import X.InterfaceC2253441D1v;
import android.view.View;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryTabStatusViewProxy {
    public final InterfaceC2253441D1v LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final View LIZ() {
        return this.LIZ.getView();
    }

    public final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        View view = (View) this.LIZLLL.getValue();
        if (view != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS888S0100000_4(block, (Function0<Unit>) 713));
        }
    }

    public StoryTabStatusViewProxy(InterfaceC2253441D1v delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 563));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 565));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 564));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 566));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 567));
    }
}
