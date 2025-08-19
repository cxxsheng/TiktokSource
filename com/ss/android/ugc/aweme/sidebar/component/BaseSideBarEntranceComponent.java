package com.ss.android.ugc.aweme.sidebar.component;

import X.C0XF5;
import X.C849520XEd;
import X.InterfaceC829820Wa9;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseSideBarEntranceComponent implements ILiteComponentLifeCycle, LifecycleOwner {
    public final C849520XEd a;
    public final Lazy b;
    public final Lazy c;
    public final CompositeDisposable d;
    public final LifecycleRegistry e;

    public abstract boolean LIZIZ();

    public boolean LJFF() {
        return false;
    }

    public void LJI(View view) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJII() {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIL() {
    }

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public void LJIILLIIL(int i) {
    }

    public abstract void LJIIZILJ(boolean z);

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.e;
    }

    public final InterfaceC829820Wa9 LIZLLL() {
        return (InterfaceC829820Wa9) this.c.getValue();
    }

    public final C0XF5 LJ() {
        return (C0XF5) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIIZ() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.d.dispose();
        LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIILIIL() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIJJI() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIJ() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        LJIIJ();
    }

    public final void LJIJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.d.add(disposable);
    }

    public BaseSideBarEntranceComponent(C849520XEd sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.a = sContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 735));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(606));
        this.d = new CompositeDisposable();
        this.e = new LifecycleRegistry(this);
    }
}
