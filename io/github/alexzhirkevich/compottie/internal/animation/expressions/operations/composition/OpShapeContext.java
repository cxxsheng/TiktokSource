package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition;

import X.C0EVK;
import X.C0EWA;
import X.C0EWV;
import X.C0EXC;
import X.C370400EXj;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.shapes.EllipseShape;
import io.github.alexzhirkevich.compottie.internal.shapes.FillShape;
import io.github.alexzhirkevich.compottie.internal.shapes.PathShape;
import io.github.alexzhirkevich.compottie.internal.shapes.RectShape;
import io.github.alexzhirkevich.compottie.internal.shapes.Shape;
import io.github.alexzhirkevich.compottie.internal.shapes.TransformShape;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public abstract class OpShapeContext implements C0EWA<Shape> {
    @Override // X.C0EWA
    public final C0EWV LIZIZ(final String str, List<? extends C0EWV> list) {
        if (list != null) {
            if (Intrinsics.areEqual(str, MiPushMessage.KEY_CONTENT)) {
                C370400EXj.LIZ(1, str, list);
                return new C0EVK(this, C0EXC.LIZ(0, list));
            }
            return null;
        }
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1267206133:
                if (!str.equals("opacity")) {
                    return null;
                }
                final OpShapeContext$interpret$8 opShapeContext$interpret$8 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$8
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIILL;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$8;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case -1249320806:
                if (!str.equals("rotationX")) {
                    return null;
                }
                final OpShapeContext$interpret$3 opShapeContext$interpret$3 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIIL;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$3;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case -1249320805:
                if (!str.equals("rotationY")) {
                    return null;
                }
                final OpShapeContext$interpret$4 opShapeContext$interpret$4 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$4
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIILIIL;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$4;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case -1249320804:
                if (!str.equals("rotationZ")) {
                    return null;
                }
                final OpShapeContext$interpret$5 opShapeContext$interpret$5 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$5
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIILJJIL;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$5;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case -40300674:
                if (!str.equals("rotation")) {
                    return null;
                }
                final OpShapeContext$interpret$2 opShapeContext$interpret$2 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$2
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIIJJI;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$2;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case 3433509:
                if (!str.equals(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
                    return null;
                }
                return new C0EWV() { // from class: X.0EVY
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        C0EWV c0ewv = this;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ = c0ewv.LIZ(property, context, state);
                        if (objLIZ instanceof PathShape) {
                            return C0EVZ.LIZ(((PathShape) objLIZ).LJ.LIZIZ(state));
                        }
                        C0EXO.LIZJ(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, Reflection.getOrCreateKotlinClass(objLIZ.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case 3530753:
                if (!str.equals("size")) {
                    return null;
                }
                return new C0EWV() { // from class: X.0EVW
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        AnimatedVector2 animatedVector2;
                        C0EWV c0ewv = this;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ = c0ewv.LIZ(property, context, state);
                        if (objLIZ instanceof EllipseShape) {
                            animatedVector2 = ((EllipseShape) objLIZ).LJFF;
                        } else if (objLIZ instanceof RectShape) {
                            animatedVector2 = ((RectShape) objLIZ).LJFF;
                        } else {
                            C0EXO.LIZJ("size", Reflection.getOrCreateKotlinClass(objLIZ.getClass()).getSimpleName());
                            throw null;
                        }
                        return C0EVZ.LIZ(animatedVector2.LIZIZ(state));
                    }
                };
            case 3532042:
                if (!str.equals("skew")) {
                    return null;
                }
                final OpShapeContext$interpret$6 opShapeContext$interpret$6 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$6
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIILLIIL;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$6;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case 94842723:
                if (!str.equals("color")) {
                    return null;
                }
                return new C0EWV() { // from class: X.0EVX
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        C0EWV c0ewv = this;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ = c0ewv.LIZ(property, context, state);
                        if (objLIZ instanceof FillShape) {
                            return C0EVZ.LIZ(((FillShape) objLIZ).LJFF.LIZIZ(state));
                        }
                        C0EXO.LIZJ("color", Reflection.getOrCreateKotlinClass(objLIZ.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case 109250890:
                if (!str.equals("scale")) {
                    return null;
                }
                final OpShapeContext$interpret$1 opShapeContext$interpret$1 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIIJ;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$1;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            case 747804969:
                if (!str.equals("position")) {
                    return null;
                }
                return new C0EWV() { // from class: X.0EVV
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        AnimatedVector2 animatedVector2;
                        C0EWV c0ewv = this;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ = c0ewv.LIZ(property, context, state);
                        if (objLIZ instanceof EllipseShape) {
                            animatedVector2 = ((EllipseShape) objLIZ).LJ;
                        } else if (objLIZ instanceof RectShape) {
                            animatedVector2 = ((RectShape) objLIZ).LJ;
                        } else if (objLIZ instanceof TransformShape) {
                            animatedVector2 = ((TransformShape) objLIZ).LJIIIZ;
                        } else {
                            C0EXO.LIZJ("position", Reflection.getOrCreateKotlinClass(objLIZ.getClass()).getSimpleName());
                            throw null;
                        }
                        return C0EVZ.LIZ(animatedVector2.LIZIZ(state));
                    }
                };
            case 2036837323:
                if (!str.equals("skewAxis")) {
                    return null;
                }
                final OpShapeContext$interpret$7 opShapeContext$interpret$7 = new PropertyReference1Impl() { // from class: io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext$interpret$7
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((TransformShape) obj).LJIIZILJ;
                    }
                };
                return new C0EWV() { // from class: X.0EVp
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Object objLIZIZ;
                        Object objLIZ;
                        C0EWV c0ewv = this;
                        Function1 function1 = opShapeContext$interpret$7;
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ2 = c0ewv.LIZ(property, context, state);
                        if (objLIZ2 instanceof TransformShape) {
                            C0ET6 c0et6 = (C0ET6) function1.invoke(objLIZ2);
                            if (c0et6 == null || (objLIZIZ = c0et6.LIZIZ(state)) == null || (objLIZ = C0EVZ.LIZ(objLIZIZ)) == null) {
                                return C370390EXi.LIZ;
                            }
                            return objLIZ;
                        }
                        C0EXO.LIZJ(str2, Reflection.getOrCreateKotlinClass(objLIZ2.getClass()).getSimpleName());
                        throw null;
                    }
                };
            default:
                return null;
        }
    }
}
