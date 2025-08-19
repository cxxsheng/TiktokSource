package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0S5B;
import X.InterfaceC680210QfQ;
import X.InterfaceC737880SqF;
import X.InterfaceC739580Ssz;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditPageOtherActionDelegate implements InterfaceC737880SqF, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.InterfaceC737880SqF
    public final void LIZ() {
    }

    @Override // X.InterfaceC737880SqF
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC737880SqF
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737880SqF
    public final InterfaceC739580Ssz LIZJ() {
        return (InterfaceC739580Ssz) this.c.getValue();
    }

    @Override // X.InterfaceC737880SqF
    public final void LIZLLL() {
        C0S5B c0s5b = (C0S5B) this.b.getValue();
        if (c0s5b != null) {
            c0s5b.LJJLIIJ(null, false);
        }
    }

    public EditPageOtherActionDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZIZ(this, C0S5B.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1130));
    }
}
