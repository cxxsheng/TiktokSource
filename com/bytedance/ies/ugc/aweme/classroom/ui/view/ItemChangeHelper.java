package com.bytedance.ies.ugc.aweme.classroom.ui.view;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ItemChangeHelper {
    public final Function0<Unit> LIZ;
    public RecyclerView LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public ItemChangeHelper(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 191));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 192));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(73));
    }
}
