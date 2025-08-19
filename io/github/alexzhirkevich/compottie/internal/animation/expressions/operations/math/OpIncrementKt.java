package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import X.C0EWV;
import X.C0EX7;
import X.C0EXA;
import X.C0EXB;
import X.C0EXP;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class OpIncrementKt {
    public static final C0EWV LIZ(C0EWV variable) {
        Intrinsics.checkNotNullParameter(variable, "variable");
        return LIZIZ(variable, OpIncrementKt$OpDecrement$1.INSTANCE, "decrement");
    }

    public static final C0EWV LIZJ(C0EWV variable) {
        Intrinsics.checkNotNullParameter(variable, "variable");
        return LIZIZ(variable, OpIncrementKt$OpIncrement$1.INSTANCE, "increment");
    }

    public static final boolean LIZLLL(C0EWV c0ewv) {
        Intrinsics.checkNotNullParameter(c0ewv, "<this>");
        if (!(c0ewv instanceof C0EX7) || ((C0EX7) c0ewv).LIZIZ != null) {
            if ((c0ewv instanceof C0EXP) && (((C0EXP) c0ewv).LIZ instanceof C0EX7)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final C0EWV LIZIZ(final C0EWV c0ewv, final Function1<Object, ? extends Object> function1, String str) {
        if (c0ewv instanceof C0EX7) {
            C0EX7 c0ex7 = (C0EX7) c0ewv;
            if (c0ex7.LIZIZ == null) {
                return new C0EXB(null, c0ex7.LIZ, new C0EWV() { // from class: X.0EX8
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Function1 function12 = function1;
                        C0EWV c0ewv2 = c0ewv;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        return function12.invoke(((C0EX7) c0ewv2).LIZ(property, context, state));
                    }
                }, null);
            }
        }
        if (c0ewv instanceof C0EXP) {
            C0EXP c0exp = (C0EXP) c0ewv;
            C0EWV c0ewv2 = c0exp.LIZ;
            if (c0ewv2 instanceof C0EX7) {
                return new C0EXA(((C0EX7) c0ewv2).LIZ, null, c0exp.LIZIZ, new C0EWV() { // from class: X.0EXQ
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Function1 function12 = function1;
                        C0EWV c0ewv3 = c0ewv;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        return function12.invoke(((C0EXP) c0ewv3).LIZ(property, context, state));
                    }
                }, null);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't ");
        sb.append(str);
        sb.append(' ');
        sb.append(c0ewv);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
