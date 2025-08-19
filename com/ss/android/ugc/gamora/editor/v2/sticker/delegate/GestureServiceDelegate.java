package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0SPT;
import X.C2312821FYf;
import X.C743850Szs;
import X.InterfaceC680210QfQ;
import X.InterfaceC726790SWc;
import android.widget.FrameLayout;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GestureServiceDelegate implements C0SPT, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.C0SPT
    public final C2312821FYf LIZIZ() {
        return null;
    }

    @Override // X.C0SPT
    public final void LIZJ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
    }

    @Override // X.C0SPT
    public final void LJFF() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC726790SWc
    public final FrameLayout getRootView() {
        return ((InterfaceC726790SWc) this.b.getValue()).getRootView();
    }

    public GestureServiceDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1132));
    }

    @Override // X.InterfaceC726790SWc
    public final void LIZ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        C743850Szs.LIZJ.LJIILIIL("GestureService", "removeInteractView", String.valueOf(interactItem));
        ((InterfaceC726790SWc) this.b.getValue()).LIZ(interactItem);
    }

    @Override // X.InterfaceC726790SWc
    public final void LJ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        C743850Szs.LIZJ.LJIILIIL("GestureService", "addInteractView", String.valueOf(interactItem));
        ((InterfaceC726790SWc) this.b.getValue()).LJ(interactItem);
    }

    @Override // X.C0SPT
    public final void LIZLLL(String curPackUuid, C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        LJ(interactItem);
    }
}
