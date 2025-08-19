package com.bytedance.android.window.shop.home.presenter;

import X.C0DU9;
import X.C337470D4s;
import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECWindowCroppedStyleAnimationPresenter extends AbsECWindowPresenter {
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 643));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 644));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 645));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 646));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 648));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7326m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 642));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 641));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 647));
    public View p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7327t;
    public View u;
    public boolean v;

    public final ViewGroup m0() {
        return (ViewGroup) this.h.getValue();
    }

    public final ViewGroup n0() {
        return (ViewGroup) this.i.getValue();
    }

    public final ViewGroup o0() {
        return (ViewGroup) this.k.getValue();
    }

    public final View p0() {
        return (View) this.l.getValue();
    }

    public final void q0() {
        this.f7327t = this.r - this.s;
        C0DU9.LIZLLL((View) this.n.getValue(), this.f7327t);
        ((View) this.o.getValue()).setTranslationY(-this.f7327t);
        o0().setTranslationY(-this.f7327t);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0DU9.LJ(m0(), false, 0, W(), 0, 0);
        C337470D4s.LJI(m0(), true, 20.0f, 20.0f, 0.0f, 0.0f);
        m0().setVisibility(0);
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 289), false);
    }

    public final void k0(float f) {
        if (this.v) {
            m0().setVisibility(0);
            this.v = false;
        }
        n0().setVisibility(0);
        n0().setAlpha(f);
        p0().setVisibility(0);
        p0().setAlpha(f);
        View view = this.p;
        if (view != null) {
            view.setAlpha(1 - f);
        }
        float f2 = 1 - f;
        ((View) this.o.getValue()).setTranslationY(-(this.f7327t * f2));
        o0().setTranslationY(-(this.f7327t * f2));
    }
}
