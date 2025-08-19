package com.ss.android.ugc.aweme.shortvideo.ui.scan;

import X.C0GR3;
import X.C0GR4;
import X.C687850Qrk;
import X.C693630R2o;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429720GmN;
import X.InterfaceC684340Qm5;
import X.InterfaceC688480Qsl;
import X.InterfaceC694480R5v;
import android.content.Intent;
import android.view.KeyEvent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanLogicCallbackComponent extends LogicComponent<InterfaceC684340Qm5> implements InterfaceC684340Qm5, InterfaceC694480R5v {
    public ObjectContainer a;
    public final ScanLogicCallbackComponent b = this;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 746));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 747));
    public final MutableLiveData<C687850Qrk> e = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> f = new MutableLiveData<>();
    public final MutableLiveData<JediBooleanEvent> g = new MutableLiveData<>();
    public final MutableLiveData<C693630R2o<Pair<Boolean, Boolean>>> h = new MutableLiveData<>();
    public final MutableLiveData<Unit> i = new MutableLiveData<>();

    @Override // X.InterfaceC694500R5x
    public final boolean I() {
        return false;
    }

    @Override // X.InterfaceC694500R5x
    public final void exitRecordFragment(boolean z, boolean z2) {
    }

    @Override // X.InterfaceC694500R5x
    public final void resetRecordFragment() {
    }

    @Override // X.InterfaceC684340Qm5
    public final MutableLiveData J9() {
        return this.g;
    }

    @Override // X.InterfaceC684340Qm5
    public final MutableLiveData X6() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC684340Qm5
    public final MutableLiveData s4() {
        return this.e;
    }

    @Override // X.InterfaceC684340Qm5
    public final MutableLiveData sa() {
        return this.h;
    }

    @Override // X.C0RZJ
    public final void Mi() {
        this.f.setValue(new JediUnitEvent());
    }

    @Override // X.C0RZJ
    public final void Di(boolean z) {
        this.g.setValue(new JediBooleanEvent(z));
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).mt().LJ(listener.hashCode());
    }

    @Override // X.C0GX3
    public final void LJJLIL(final C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).mt().LIZ(listener.hashCode(), new InterfaceC429720GmN() { // from class: X.0R3r
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429720GmN
            public final boolean onKeyUp(int i, KeyEvent keyEvent) {
                return listener.onKeyDown(i, keyEvent);
            }
        });
    }

    @Override // X.C0GX3
    public final void LJL(final C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).mt().LIZ(listener.hashCode(), new InterfaceC429720GmN() { // from class: X.0R3s
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C693990R3y.LIZIZ;
            }

            @Override // X.InterfaceC429720GmN
            public final boolean onKeyUp(int i, KeyEvent keyEvent) {
                return listener.onKeyDown(i, keyEvent);
            }
        });
    }

    @Override // X.C0GX3
    public final void LLIIZ(final C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).lI().LIZ(listener.hashCode(), new InterfaceC429680GmJ() { // from class: X.0R3t
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429680GmJ
            public final boolean onActivityResult(int i, int i2, Intent intent) {
                return listener.onActivityResult(i, i2, intent);
            }
        });
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).lI().LJ(listener.hashCode());
    }

    @Override // X.C0RZJ
    public final void Ci(boolean z, boolean z2) {
        this.h.setValue(new C693630R2o<>(new Pair(Boolean.valueOf(z), Boolean.valueOf(z2))));
    }
}
