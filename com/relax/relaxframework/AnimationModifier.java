package com.relax.relaxframework;

import X.C948660agX;
import X.C948810agm;
import X.C948880agt;
import X.C948920agx;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS483S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AnimationModifier extends C948810agm {
    public double LIZJ;
    public double LIZLLL;
    public Integer LJ;
    public int LJFF;
    public final int LJI;
    public final int LJII;
    public int LJIIIIZZ;
    public ArrayList<C948660agX> LJIIIZ;
    public final ArrayList<Function0<C948660agX>> LJIIJ;
    public final ArrayList<Function0<C948660agX>> LJIIJJI;

    public AnimationModifier() {
        LIZ(BuiltinModifierState.Init);
        this.LIZJ = 0.0d;
        this.LIZLLL = 0.0d;
        this.LJFF = ModifierValue_AnimationFillMode.None.getValue();
        this.LJI = ModifierValue_AnimationDirection.Normal.getValue();
        this.LJII = ModifierValue_AnimationPlayState.Running.getValue();
        this.LJIIIIZZ = 1;
        this.LJIIIZ = C948920agx.LJIIJJI(new C948660agX[0]);
        this.LJIIJ = C948920agx.LJIIJJI(new Function0[0]);
        this.LJIIJJI = C948920agx.LJIIJJI(new Function0[0]);
    }

    @Override // X.C948810agm, X.InterfaceC949340ahd
    public final void apply() {
        BuiltinModifierState builtinModifierState = this.LIZIZ;
        ArrayList<C948660agX> arrayList = null;
        if (builtinModifierState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            builtinModifierState = null;
        }
        BuiltinModifierState builtinModifierState2 = BuiltinModifierState.Locked;
        if (builtinModifierState == builtinModifierState2) {
            return;
        }
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        ArrayList<C948660agX> arrayList2 = this.LJIIIZ;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyframeValues");
            arrayList2 = null;
        }
        int iLJ = C948920agx.LJ(arrayList2);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        if (iLJ == 0) {
            ArrayList<Function0<C948660agX>> arrayList3 = this.LJIIJ;
            if (arrayList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reactiveKeyframeValues");
                arrayList3 = null;
            }
            if (C948920agx.LJ(arrayList3) == 0) {
                ArrayList<Function0<C948660agX>> arrayList4 = this.LJIIJJI;
                if (arrayList4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("newReactiveKeyframeValues");
                    arrayList4 = null;
                }
                if (C948920agx.LJ(arrayList4) == 0) {
                    return;
                }
            }
        }
        if (this.LJ == null) {
            this.LJ = Integer.valueOf(RelaxFrameworkKt.LJI());
        }
        ArrayList<Function0<C948660agX>> arrayList5 = this.LJIIJ;
        if (arrayList5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reactiveKeyframeValues");
            arrayList5 = null;
        }
        if (C948920agx.LJ(arrayList5) != 0) {
            RelaxFrameworkKt.LJIJI(new ALambdaS853S0100000_22(this, 595));
            return;
        }
        ArrayList<Function0<C948660agX>> arrayList6 = this.LJIIJJI;
        if (arrayList6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("newReactiveKeyframeValues");
            arrayList6 = null;
        }
        if (C948920agx.LJ(arrayList6) != 0) {
            RelaxFrameworkKt.LJIJI(new ALambdaS853S0100000_22(this, 596));
            return;
        }
        ArrayList<C948660agX> arrayList7 = this.LJIIIZ;
        if (arrayList7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyframeValues");
        } else {
            arrayList = arrayList7;
        }
        ArrayList arrayListLJIIIIZZ = C948920agx.LJIIIIZZ(arrayList, AFLambdaS483S0000000_22.get$arr$(12));
        int i = this.LIZ;
        double d = this.LIZLLL;
        Integer num = this.LJ;
        Intrinsics.checkNotNull(num);
        C948880agt.LIZIZ(i, d, num.intValue(), this.LIZJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, arrayListLJIIIIZZ);
        LIZ(builtinModifierState2);
    }

    public final void LIZJ(ArrayList keyframes) {
        Intrinsics.checkNotNullParameter(keyframes, "keyframes");
        this.LJIIIZ = keyframes;
    }

    public final void LIZIZ(ModifierValue_AnimationFillMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJFF = value.getValue();
    }

    public final void LIZLLL(int i) {
        Intrinsics.checkNotNull(Integer.valueOf(i), "null cannot be cast to non-null type kotlin.Int");
        this.LJ = Integer.valueOf(i);
    }
}
