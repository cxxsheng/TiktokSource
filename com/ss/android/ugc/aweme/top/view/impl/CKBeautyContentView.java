package com.ss.android.ugc.aweme.top.view.impl;

import X.C1391150mCE;
import X.InterfaceC696820REv;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CKBeautyContentView {
    public final ViewGroup LIZ;
    public final C1391150mCE LIZIZ;
    public final InterfaceC696820REv LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public FrameLayout LJFF;
    public FrameLayout LJI;
    public FrameLayout LJII;
    public final ViewGroup LJIIIIZZ;

    public CKBeautyContentView(ViewGroup parentContainer, C1391150mCE viewConfig, InterfaceC696820REv transitionListener) {
        Intrinsics.checkNotNullParameter(parentContainer, "parentContainer");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(transitionListener, "transitionListener");
        this.LIZ = parentContainer;
        this.LIZIZ = viewConfig;
        this.LIZJ = transitionListener;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1152));
        this.LIZLLL = lazy;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1153));
        this.LJIIIIZZ = (ViewGroup) lazy.getValue();
    }
}
