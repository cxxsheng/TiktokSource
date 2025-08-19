package com.relax.relaxframework;

import X.C948870ags;
import X.C948920agx;
import X.C949880aiV;
import X.InterfaceC949810aiO;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ReactiveRuntime {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public OwnerImpl LJFF;
    public ArrayList<C948870ags> LJ = C948920agx.LJIIJJI(new C948870ags[0]);
    public C949880aiV LIZ = new C949880aiV(new ALambdaS853S0100000_22(this, 605));

    public final void LIZ() {
        int i;
        if (this.LIZLLL) {
            return;
        }
        this.LIZJ = true;
        while (true) {
            i = 0;
            if (!this.LIZIZ) {
                break;
            }
            this.LIZIZ = false;
            C949880aiV c949880aiV = this.LIZ;
            Intrinsics.checkNotNull(c949880aiV);
            ArrayList<InterfaceC949810aiO> arrayList = c949880aiV.LIZJ;
            c949880aiV.LIZJ = C948920agx.LJIIJJI(new InterfaceC949810aiO[0]);
            C948920agx.LJIILL(arrayList, RelaxFrameworkKt.LIZLLL);
            while (true) {
                IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                int size = arrayList.size();
                Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
                if (i < size) {
                    InterfaceC949810aiO interfaceC949810aiO = arrayList.get(i);
                    Intrinsics.checkNotNull(interfaceC949810aiO, "null cannot be cast to non-null type com.relax.relaxframework.EffectComputed");
                    C948870ags c948870ags = ((EffectComputed) interfaceC949810aiO).LJIIIIZZ;
                    if (c948870ags == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("effect");
                        c948870ags = null;
                    }
                    c948870ags.LIZIZ();
                    i++;
                }
            }
        }
        this.LIZJ = false;
        OwnerImpl ownerImpl = this.LJFF;
        if (ownerImpl != null) {
            Intrinsics.checkNotNull(ownerImpl);
            RelaxFrameworkKt.LJJIIZ(ownerImpl.LIZIZ, AFLambdaS320S0000000_22.get$arr$(648));
        }
        IntCompanionObject intCompanionObject2 = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(this.LJ);
        Intrinsics.checkNotNullParameter(intCompanionObject2, "<this>");
        if (iLJ > 0) {
            ArrayList<C948870ags> arrayList2 = this.LJ;
            this.LJ = C948920agx.LJIIJJI(new C948870ags[0]);
            while (true) {
                IntCompanionObject intCompanionObject3 = IntCompanionObject.INSTANCE;
                int iLJ2 = C948920agx.LJ(arrayList2);
                Intrinsics.checkNotNullParameter(intCompanionObject3, "<this>");
                if (i < iLJ2) {
                    C948870ags c948870ags2 = arrayList2.get(i);
                    Intrinsics.checkNotNullExpressionValue(c948870ags2, "pendingEffects[Int32.toInt(i)]");
                    LIZIZ(c948870ags2);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void LIZIZ(C948870ags effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C949880aiV c949880aiV = this.LIZ;
        if (c949880aiV != null) {
            Intrinsics.checkNotNull(c949880aiV);
            effect.getClass();
            if (!effect.LJI) {
                effect.LJIIIIZZ = c949880aiV;
                effect.LJIIIZ = new EffectComputed(effect);
                effect.LIZIZ();
                EffectComputed effectComputed = effect.LJIIIZ;
                Intrinsics.checkNotNull(effectComputed);
                c949880aiV.LIZIZ(effectComputed);
            }
        }
    }
}
