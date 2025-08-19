package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.random;

import X.C0ET8;
import X.C0EV2;
import X.C0EWA;
import X.C0EWK;
import X.C0EWQ;
import X.C0EWV;
import X.C0EX9;
import Y.AObjectS176S0300000_8;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class OpWiggle implements C0EWV {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final C0EWV LIZ;
    public final C0EWV LIZIZ;
    public final C0EWV LIZJ;
    public final C0EWV LIZLLL;
    public final C0EWV LJ;
    public final C0EWV LJFF;
    public final Map<Integer, Long> LJI;
    public final Map<Integer, Object> LJII;
    public final Map<Integer, Object> LJIIIIZZ;

    @Override // X.C0EWV
    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EWV c0ewv = this.LJFF;
        if ((!(c0ewv instanceof C0EWK)) && c0ewv != null) {
            Object objLIZ = c0ewv.LIZ(property, context, state);
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Number");
            return state.LJ(((Number) objLIZ).floatValue(), new AObjectS176S0300000_8(this, property, context, 10));
        }
        return LIZJ(property, context, state);
    }

    public final Object LIZJ(C0ET8<? extends Object> c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
        Object objLIZ;
        Integer numValueOf;
        Object objLIZ2;
        Float fValueOf;
        Object objLIZ3;
        Number number;
        Object objLIZ4 = this.LIZ.LIZ(c0et8, c0ex9, c0ev2);
        Intrinsics.checkNotNull(objLIZ4, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.animation.RawProperty<kotlin.Any>");
        OpWiggle$wiggle$1 opWiggle$wiggle$1 = new OpWiggle$wiggle$1(objLIZ4);
        Object objLIZ5 = this.LIZIZ.LIZ(c0et8, c0ex9, c0ev2);
        Intrinsics.checkNotNull(objLIZ5, "null cannot be cast to non-null type kotlin.Number");
        float fFloatValue = ((Number) objLIZ5).floatValue();
        Object objLIZ6 = this.LIZJ.LIZ(c0et8, c0ex9, c0ev2);
        Intrinsics.checkNotNull(objLIZ6, "null cannot be cast to non-null type kotlin.Number");
        float fFloatValue2 = ((Number) objLIZ6).floatValue();
        C0EWV c0ewv = this.LIZLLL;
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
        C0EWV c0ewv2 = this.LJ;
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
        C0EWV c0ewv3 = this.LJFF;
        if (c0ewv3 != null) {
            objLIZ3 = c0ewv3.LIZ(c0et8, c0ex9, c0ev2);
        } else {
            objLIZ3 = null;
        }
        if ((objLIZ3 instanceof Number) && (number = (Number) objLIZ3) != null) {
            fValueOf2 = Float.valueOf(number.floatValue());
        }
        return C0EWQ.LIZ(opWiggle$wiggle$1, fFloatValue, fFloatValue2, numValueOf, fValueOf, fValueOf2, c0ev2, this.LJI, this.LJII, this.LJIIIIZZ);
    }

    public OpWiggle(C0EWA property, C0EWV freq, C0EWV amp, C0EWV c0ewv, C0EWV c0ewv2, C0EWV c0ewv3) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(freq, "freq");
        Intrinsics.checkNotNullParameter(amp, "amp");
        this.LIZ = property;
        this.LIZIZ = freq;
        this.LIZJ = amp;
        this.LIZLLL = c0ewv;
        this.LJ = c0ewv2;
        this.LJFF = c0ewv3;
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
    }
}
