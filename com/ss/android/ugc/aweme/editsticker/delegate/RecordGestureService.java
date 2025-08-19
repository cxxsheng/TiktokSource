package com.ss.android.ugc.aweme.editsticker.delegate;

import X.C0R03;
import X.C0SPT;
import X.C2312821FYf;
import X.C690170QvU;
import X.InterfaceC2312851FYi;
import X.InterfaceC680210QfQ;
import android.widget.FrameLayout;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecordGestureService implements C0SPT, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.C0SPT
    public final C2312821FYf LIZIZ() {
        return null;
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
        return (FrameLayout) this.b.getValue();
    }

    @Override // X.C0SPT
    public final void LIZJ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        LJ(interactItem);
    }

    public RecordGestureService(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(45));
    }

    @Override // X.InterfaceC726790SWc
    public final void LIZ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        C690170QvU.LJ(this, C0R03.class, new ALambdaS901S0100000_17(interactItem, 69));
    }

    @Override // X.InterfaceC726790SWc
    public final void LJ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        InterfaceC2312851FYi interfaceC2312851FYi = interactItem.d;
        if (interfaceC2312851FYi != null) {
            C690170QvU.LJ(this, C0R03.class, new ALambdaS240S0300000_17(this, interfaceC2312851FYi, interactItem, 3));
        }
    }

    @Override // X.C0SPT
    public final void LIZLLL(String curPackUuid, C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        LJ(interactItem);
    }
}
