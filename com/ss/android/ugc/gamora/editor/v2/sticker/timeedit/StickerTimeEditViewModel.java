package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit;

import X.C0SWV;
import X.C693740R2z;
import X.InterfaceC680210QfQ;
import X.InterfaceC726530SVc;
import X.InterfaceC732660Shp;
import X.InterfaceC734440Skh;
import X.InterfaceC735400SmF;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerTimeEditViewModel extends JediViewModel<StickerSetTimeState> implements InterfaceC734440Skh, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final Lifecycle b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new StickerSetTimeState(new C693740R2z(), null, null, null);
    }

    @Override // X.InterfaceC734440Skh
    public final void Um(C0SWV<InterfaceC726530SVc> selectedView) {
        Intrinsics.checkNotNullParameter(selectedView, "selectedView");
        ((InterfaceC732660Shp) this.c.getValue()).Xw0().LJII();
        ((InterfaceC735400SmF) this.d.getValue()).Y41();
        setState(new ALambdaS901S0100000_17(selectedView, (C0SWV<InterfaceC726530SVc>) 951));
    }

    public final void Yk1(boolean z) {
        if (z) {
            ((InterfaceC735400SmF) this.d.getValue()).fY();
        }
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(358));
        setState(AFLambdaS373S0000000_17.get$arr$(359));
    }

    public StickerTimeEditViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC735400SmF.class);
    }
}
