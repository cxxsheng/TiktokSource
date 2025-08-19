package com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel;

import X.C146D;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ButtonViewHolder {
    public final C146D LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final ViewGroup LIZ() {
        return (ViewGroup) this.LIZIZ.getValue();
    }

    public ButtonViewHolder(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 178));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 181));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 176));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 177));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 174));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 179));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 180));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 175));
        this.LJIIIIZZ = lazy;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ViewGroup) value).addView(LIZ());
    }
}
