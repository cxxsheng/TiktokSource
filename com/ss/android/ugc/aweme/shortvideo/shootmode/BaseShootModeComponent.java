package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import com.bytedance.als.LogicComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class BaseShootModeComponent<T extends InterfaceC383470Ety> extends LogicComponent<T> implements InterfaceC687500QrB, InterfaceC680210QfQ {
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> a;
    public final Lazy b;

    public abstract Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0();

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        s0().invoke(t0(), this);
        super.onCreate();
    }

    public final InterfaceC687510QrC t0() {
        return (InterfaceC687510QrC) this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseShootModeComponent(Function2<? super InterfaceC687510QrC, ? super InterfaceC687500QrB, Unit> registerShootMode) {
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.a = registerShootMode;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((BaseShootModeComponent) this, 640));
    }
}
