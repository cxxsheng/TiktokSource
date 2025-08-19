package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.random;

import X.C0ET8;
import X.C0EV2;
import X.C0EWK;
import X.C0EWQ;
import X.C0EWV;
import X.C0EX9;
import Y.AObjectS176S0300000_8;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class OpTemporalWiggle implements C0EWV {
    public final C0EWV LIZ;
    public final C0EWV LIZIZ;
    public final C0EWV LIZJ;
    public final C0EWV LIZLLL;
    public final C0EWV LJ;
    public final Map<Integer, Long> LJFF;
    public final Map<Integer, Object> LJI;
    public final Map<Integer, Object> LJII;

    @Override // X.C0EWV
    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EWV c0ewv = this.LJ;
        if (c0ewv == null) {
            return LIZJ(property, context, state);
        }
        Object objLIZ = c0ewv.LIZ(property, context, state);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Number");
        return state.LJ(((Number) objLIZ).floatValue(), new AObjectS176S0300000_8(this, property, context, 9));
    }

    public final Object LIZJ(C0ET8<? extends Object> c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
        Object objLIZ;
        Integer numValueOf;
        Object objLIZ2;
        Float fValueOf;
        Object objLIZ3;
        Number number;
        OpTemporalWiggle$wiggle$1 opTemporalWiggle$wiggle$1 = new OpTemporalWiggle$wiggle$1(C0EWK.LIZ);
        Object objLIZ4 = this.LIZ.LIZ(c0et8, c0ex9, c0ev2);
        Intrinsics.checkNotNull(objLIZ4, "null cannot be cast to non-null type kotlin.Number");
        float fFloatValue = ((Number) objLIZ4).floatValue();
        Object objLIZ5 = this.LIZIZ.LIZ(c0et8, c0ex9, c0ev2);
        Intrinsics.checkNotNull(objLIZ5, "null cannot be cast to non-null type kotlin.Number");
        float fFloatValue2 = ((Number) objLIZ5).floatValue();
        C0EWV c0ewv = this.LIZJ;
        Float fValueOf2 = null;
        if (c0ewv != null) {
            objLIZ = c0ewv.LIZ(c0et8, c0ex9, c0ev2);
        } else {
            objLIZ = null;
        }
        Number number2 = (Number) objLIZ;
        if (number2 != null) {
            numValueOf = Integer.valueOf(number2.intValue());
        } else {
            numValueOf = null;
        }
        C0EWV c0ewv2 = this.LIZLLL;
        if (c0ewv2 != null) {
            objLIZ2 = c0ewv2.LIZ(c0et8, c0ex9, c0ev2);
        } else {
            objLIZ2 = null;
        }
        Number number3 = (Number) objLIZ2;
        if (number3 != null) {
            fValueOf = Float.valueOf(number3.floatValue());
        } else {
            fValueOf = null;
        }
        C0EWV c0ewv3 = this.LJ;
        if (c0ewv3 != null) {
            objLIZ3 = c0ewv3.LIZ(c0et8, c0ex9, c0ev2);
        } else {
            objLIZ3 = null;
        }
        if ((objLIZ3 instanceof Number) && (number = (Number) objLIZ3) != null) {
            fValueOf2 = Float.valueOf(number.floatValue());
        }
        return C0EWQ.LIZ(opTemporalWiggle$wiggle$1, fFloatValue, fFloatValue2, numValueOf, fValueOf, fValueOf2, c0ev2, this.LJFF, this.LJI, this.LJII);
    }

    public OpTemporalWiggle(C0EWV freq, C0EWV amp, C0EWV c0ewv, C0EWV c0ewv2, C0EWV c0ewv3) {
        Intrinsics.checkNotNullParameter(freq, "freq");
        Intrinsics.checkNotNullParameter(amp, "amp");
        this.LIZ = freq;
        this.LIZIZ = amp;
        this.LIZJ = c0ewv;
        this.LIZLLL = c0ewv2;
        this.LJ = c0ewv3;
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
    }
}
