package com.relax.relaxframework;

import X.C948920agx;
import X.InterfaceC949780aiL;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class OwnerImpl implements InterfaceC949780aiL {
    public static OwnerImpl LJFF;
    public ReactiveRuntime LIZ;
    public RelaxInstance LIZIZ;
    public Map<Integer, Object> LIZJ;
    public ArrayList<OwnerImpl> LIZLLL;
    public ArrayList<Function0<Unit>> LJ;

    @Override // X.InterfaceC949780aiL
    public void dispose() {
        LIZ();
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public final void LIZ() {
        ArrayList<OwnerImpl> arrayList = this.LIZLLL;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            this.LIZLLL = null;
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ = C948920agx.LJ(arrayList);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            for (int i = iLJ - 1; i >= 0; i--) {
                arrayList.get(i).dispose();
            }
        }
        ArrayList<Function0<Unit>> arrayList2 = this.LJ;
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(arrayList2);
            this.LJ = null;
            RelaxFrameworkKt.LJJIIZ(this.LIZIZ, new ALambdaS547S0200000_22(this, (OwnerImpl) arrayList2, (ArrayList<Function0<Unit>>) 155));
        }
    }

    public OwnerImpl(OwnerImpl ownerImpl, boolean z) {
        RelaxInstance relaxInstance;
        ReactiveRuntime reactiveRuntime;
        this.LIZ = (ownerImpl == null || (reactiveRuntime = ownerImpl.LIZ) == null) ? RelaxFrameworkKt.LJIL() : reactiveRuntime;
        if (ownerImpl != null) {
            relaxInstance = ownerImpl.LIZIZ;
        } else {
            relaxInstance = null;
        }
        this.LIZIZ = relaxInstance;
        this.LIZJ = ownerImpl != null ? ownerImpl.LIZJ : null;
        if (!z && ownerImpl != null) {
            if (ownerImpl.LIZLLL == null) {
                ownerImpl.LIZLLL = C948920agx.LJIIJJI(new OwnerImpl[0]);
            }
            ArrayList<OwnerImpl> arrayList = ownerImpl.LIZLLL;
            Intrinsics.checkNotNull(arrayList);
            C948920agx.LJIIJ(this, arrayList);
        }
    }
}
