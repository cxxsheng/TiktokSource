package com.ss.android.ugc.aweme.familiar.friends_story.vm;

import X.C1170404bD;
import X.C1B2O;
import X.InterfaceC1025530cgW;
import X.InterfaceC973003kT;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StoryFragmentViewModel extends ViewModel implements InterfaceC973003kT {
    public final MutableLiveData<Boolean> a;
    public final Lazy b;
    public LifecycleOwner c;
    public final MutableLiveData d;
    public long e;
    public boolean f;

    @Override // X.InterfaceC973003kT
    public final long VA0() {
        return this.e;
    }

    @Override // X.InterfaceC973003kT
    public final boolean getCanPlay() {
        return this.f;
    }

    @Override // X.InterfaceC973003kT
    public final MutableLiveData qj() {
        return this.d;
    }

    @Override // X.InterfaceC973003kT
    public final void PN0() {
        C1B2O c1b2o = (C1B2O) this.b.getValue();
        if (c1b2o != null) {
            c1b2o.nf(false);
        }
    }

    public StoryFragmentViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.a = mutableLiveData;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 356));
        this.d = mutableLiveData;
        this.f = true;
    }

    @Override // X.InterfaceC973003kT
    public final void Mx0(boolean z) {
        this.f = z;
    }

    @Override // X.InterfaceC973003kT
    public final void lJ0(InterfaceC1025530cgW observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LifecycleOwner lifecycleOwner = this.c;
        if (lifecycleOwner != null) {
            this.d.observe(lifecycleOwner, new C1170404bD(new ALambdaS907S0100000_23(observer, 369)));
        }
    }
}
