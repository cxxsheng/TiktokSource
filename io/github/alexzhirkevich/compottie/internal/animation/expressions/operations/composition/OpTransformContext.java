package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition;

import X.C0EUU;
import X.C0EW9;
import X.C0EWA;
import X.C0EWH;
import X.C0EWV;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes54.dex */
public abstract class OpTransformContext implements C0EWV, C0EWA<C0EUU> {
    public final C0EWH LIZJ(final PropertyReference1Impl propertyReference1Impl) {
        return C0EW9.LIZ(this, new Function4() { // from class: X.0EVv
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object withContext, Object obj, Object obj2, Object obj3) {
                Object objLIZIZ;
                Object objLIZ;
                Function1 function1 = propertyReference1Impl;
                C0EV2 s = (C0EV2) obj3;
                Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                Intrinsics.checkNotNullParameter(obj, "<unused var>");
                Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                Intrinsics.checkNotNullParameter(s, "s");
                C0ET6 c0et6 = (C0ET6) function1.invoke(withContext);
                if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(s)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                    return C370390EXi.LIZ;
                }
                return objLIZ;
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.C0EWA
    public final C0EWV LIZIZ(String str, List<? extends C0EWV> list) {
        if (list == null && str != null) {
            switch (str.hashCode()) {
                case -1267206133:
                    if (str.equals("opacity")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$6
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJ();
                            }
                        });
                    }
                    break;
                case -1249320806:
                    if (str.equals("rotationX")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$2
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJII();
                            }
                        });
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$3
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJIII();
                            }
                        });
                    }
                    break;
                case -1249320804:
                    if (str.equals("rotationZ")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$4
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJIIJ();
                            }
                        });
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJIFFI();
                            }
                        });
                    }
                    break;
                case 3532042:
                    if (str.equals("skew")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$7
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJIIZ();
                            }
                        });
                    }
                    break;
                case 109250890:
                    if (str.equals("scale")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$5
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJIIJZLJL();
                            }
                        });
                    }
                    break;
                case 747804969:
                    if (str.equals("position")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$9
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJI();
                            }
                        });
                    }
                    break;
                case 2036837323:
                    if (str.equals("skewAxis")) {
                        return LIZJ(new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext$interpret$8
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0EUU) obj).LJJIIZI();
                            }
                        });
                    }
                    break;
            }
        }
        return null;
    }
}
