package com.ss.android.ugc.aweme.im.sdk.core;

import X.InterfaceC20451414tZ;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes37.dex */
public /* synthetic */ class RepairModelProxy$reconstruct$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public RepairModelProxy$reconstruct$2(Object obj) {
        super(1, obj, RepairModelProxy.class, "repairedDBState", "repairedDBState(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        InterfaceC20451414tZ interfaceC20451414tZ;
        this.receiver.getClass();
        WeakReference<InterfaceC20451414tZ> weakReference = RepairModelProxy.LIZLLL;
        if (weakReference != null && (interfaceC20451414tZ = weakReference.get()) != null) {
            interfaceC20451414tZ.onRepairDBState(i);
        }
    }
}
