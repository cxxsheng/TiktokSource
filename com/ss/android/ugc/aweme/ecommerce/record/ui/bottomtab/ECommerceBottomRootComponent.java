package com.ss.android.ugc.aweme.ecommerce.record.ui.bottomtab;

import X.InterfaceC684490QmK;
import X.InterfaceC686220Qp7;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.recorder.bottom.root.RecordBottomRootComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceBottomRootComponent extends RecordBottomRootComponent implements InterfaceC686220Qp7 {
    public final Lazy h;

    @Override // X.InterfaceC686220Qp7
    public final InterfaceC684490QmK Wz0() {
        return (InterfaceC684490QmK) this.h.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceBottomRootComponent(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer, 277));
    }
}
