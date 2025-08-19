package com.relax.relaxframework;

import X.AbstractC948480agF;
import X.C948250afs;
import X.C948290afw;
import X.C948920agx;
import X.C949060ahB;
import X.C949240ahT;
import X.C950360ajH;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ModifierEngine {
    public static int LIZIZ;
    public static final Companion LIZ = new Companion();
    public static final Map<Integer, ArrayList<Object[]>> LIZJ = new LinkedHashMap();

    public static final class Companion {
        public static void LJ(int i, Object[] interp) {
            Intrinsics.checkNotNullParameter(interp, "interp");
            Map<Integer, ArrayList<Object[]>> map = ModifierEngine.LIZJ;
            ArrayList arrayListLJIIJJI = (ArrayList) ((LinkedHashMap) map).get(Integer.valueOf(i));
            if (arrayListLJIIJJI == null) {
                arrayListLJIIJJI = C948920agx.LJIIJJI(new Object[0][]);
                Integer numValueOf = Integer.valueOf(i);
                Intrinsics.checkNotNull(arrayListLJIIJJI);
                C950360ajH.LJ(map, numValueOf, arrayListLJIIJJI);
            }
            C948920agx.LJIIJ(interp, arrayListLJIIJJI);
            RelaxInstance.Companion.getClass();
            RelaxInstance relaxInstance = RelaxInstance.currentInstance;
            if (relaxInstance != null) {
                Intrinsics.checkNotNull(relaxInstance);
                relaxInstance.collectModifierToClean(i);
            }
        }

        public static void LIZIZ(int i, C948250afs property, C948290afw value) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(value, "value");
            Companion companion = ModifierEngine.LIZ;
            Object[] objArr = {InterpolationType.Raw, Integer.valueOf(property.LIZ), new ALambdaS853S0100000_22(value, 602), value.LIZIZ};
            companion.getClass();
            LJ(i, objArr);
        }

        public static void LIZJ(int i, C948250afs property, C949060ahB value) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(value, "value");
            Companion companion = ModifierEngine.LIZ;
            Object[] objArr = {InterpolationType.Reactive, Integer.valueOf(property.LIZ), new ALambdaS853S0100000_22(value, 603), value.LIZIZ};
            companion.getClass();
            LJ(i, objArr);
        }

        public static void LJFF(int i, C948250afs property, C949240ahT value) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(value, "value");
            double d = value.LIZ;
            int i2 = value.LIZIZ;
            double d2 = value.LIZJ;
            int i3 = value.LIZLLL;
            Companion companion = ModifierEngine.LIZ;
            ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(Double.valueOf(d), Double.valueOf(d2));
            Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Double>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.Double> }");
            ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(Integer.valueOf(i2), Integer.valueOf(i3));
            Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<kotlin.Int> }");
            companion.getClass();
            LJI(i, property, arrayListLJIIJJI, arrayListLJIIJJI2);
        }

        public static void LJI(int i, C948250afs property, ArrayList values, ArrayList patterns) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(patterns, "patterns");
            int i2 = property.LIZ;
            RelaxInstance.Companion.getClass();
            RelaxInstance.currentInstance.getRendererFunction().LJJJLL(i, i2, values, patterns);
        }

        public static void LIZ(int i, C948250afs property, AbstractC948480agF value, ModifierValuePattern pattern) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Companion companion = ModifierEngine.LIZ;
            Object[] objArr = {InterpolationType.Raw, Integer.valueOf(property.LIZ), new ALambdaS853S0100000_22(value, 601), pattern};
            companion.getClass();
            LJ(i, objArr);
        }

        public static void LIZLLL(int i, C948250afs property, Function0 value, ModifierValuePattern pattern) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Companion companion = ModifierEngine.LIZ;
            Object[] objArr = {InterpolationType.Reactive, Integer.valueOf(property.LIZ), new ALambdaS853S0100000_22(value, (Function0<Boolean>) 604), pattern};
            companion.getClass();
            LJ(i, objArr);
        }
    }
}
