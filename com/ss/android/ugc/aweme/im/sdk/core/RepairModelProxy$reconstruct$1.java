package com.ss.android.ugc.aweme.im.sdk.core;

import X.InterfaceC20451314tY;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes37.dex */
public /* synthetic */ class RepairModelProxy$reconstruct$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public RepairModelProxy$reconstruct$1(Object obj) {
        super(1, obj, RepairModelProxy.class, "onResult", "onResult(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InterfaceC20451314tY interfaceC20451314tY;
        this.receiver.getClass();
        WeakReference<InterfaceC20451314tY> weakReference = RepairModelProxy.LIZJ;
        if (weakReference != null && (interfaceC20451314tY = weakReference.get()) != null) {
            interfaceC20451314tY.onResult(z);
        }
    }
}
