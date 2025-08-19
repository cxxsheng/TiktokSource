package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MultiScreenUILayoutPresenter {
    public final NewPadMultiScreenDrawerLayout LIZ;
    public Boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public int LJI;

    public final View LIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public MultiScreenUILayoutPresenter(Context context, NewPadMultiScreenDrawerLayout drawerLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawerLayout, "drawerLayout");
        this.LIZ = drawerLayout;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 166));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 167));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 168));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 169));
        this.LJI = -1;
    }
}
