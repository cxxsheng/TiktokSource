package kotlin.jvm.internal;

import X.C386430Eyk;
import X.InterfaceC371550Eak;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS1S0300001_8 extends Lambda implements Function1 {
    public final int $t;
    public float f3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0300001_8 aLambdaS1S0300001_8, Object obj) {
        C386430Eyk c386430Eyk = (C386430Eyk) obj;
        float fLIZJ = SnapFlingBehaviorKt.LIZJ(((Number) c386430Eyk.LIZIZ()).floatValue(), aLambdaS1S0300001_8.f3);
        float f = fLIZJ - ((Ref.FloatRef) aLambdaS1S0300001_8.l0).element;
        float fLIZ = ((InterfaceC371550Eak) aLambdaS1S0300001_8.l2).LIZ(f);
        ((Function1) aLambdaS1S0300001_8.l1).invoke(Float.valueOf(fLIZ));
        if (Math.abs(f - fLIZ) > 0.5f || fLIZJ != ((Number) c386430Eyk.LIZIZ()).floatValue()) {
            c386430Eyk.LIZ();
        }
        ((Ref.FloatRef) aLambdaS1S0300001_8.l0).element += fLIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0300001_8 aLambdaS1S0300001_8, Object obj) {
        C386430Eyk c386430Eyk = (C386430Eyk) obj;
        if (Math.abs(((Number) c386430Eyk.LIZIZ()).floatValue()) >= Math.abs(aLambdaS1S0300001_8.f3)) {
            float fLIZJ = SnapFlingBehaviorKt.LIZJ(((Number) c386430Eyk.LIZIZ()).floatValue(), aLambdaS1S0300001_8.f3);
            float f = fLIZJ - ((Ref.FloatRef) aLambdaS1S0300001_8.l1).element;
            InterfaceC371550Eak interfaceC371550Eak = (InterfaceC371550Eak) aLambdaS1S0300001_8.l2;
            Function1 function1 = (Function1) aLambdaS1S0300001_8.l0;
            float fLIZ = interfaceC371550Eak.LIZ(f);
            function1.invoke(Float.valueOf(fLIZ));
            if (Math.abs(f - fLIZ) > 0.5f) {
                c386430Eyk.LIZ();
            }
            c386430Eyk.LIZ();
            ((Ref.FloatRef) aLambdaS1S0300001_8.l1).element = fLIZJ;
        } else {
            float fFloatValue = ((Number) c386430Eyk.LIZIZ()).floatValue() - ((Ref.FloatRef) aLambdaS1S0300001_8.l1).element;
            InterfaceC371550Eak interfaceC371550Eak2 = (InterfaceC371550Eak) aLambdaS1S0300001_8.l2;
            Function1 function12 = (Function1) aLambdaS1S0300001_8.l0;
            float fLIZ2 = interfaceC371550Eak2.LIZ(fFloatValue);
            function12.invoke(Float.valueOf(fLIZ2));
            if (Math.abs(fFloatValue - fLIZ2) > 0.5f) {
                c386430Eyk.LIZ();
            }
            ((Ref.FloatRef) aLambdaS1S0300001_8.l1).element = ((Number) c386430Eyk.LIZIZ()).floatValue();
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S0300001_8(float r3, float r4, kotlin.jvm.internal.Ref.FloatRef r5, X.InterfaceC371550Eak r6, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.f3 = r3
            r1.l0 = r4
            r1.l2 = r5
            r1.l1 = r6
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.f3 = r3
            r1.l1 = r4
            r1.l2 = r5
            r1.l0 = r6
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0300001_8.<init>(float, kotlin.jvm.internal.Ref$FloatRef, X.0Eak, kotlin.jvm.functions.Function1, int):void");
    }
}
