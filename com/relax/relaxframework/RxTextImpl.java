package com.relax.relaxframework;

import X.C948670agY;
import X.InterfaceC774620UKb;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RxTextImpl extends RxAttributedElementImpl implements InterfaceC774620UKb {
    /* JADX WARN: Illegal instructions before constructor call */
    public RxTextImpl() {
        RxElementTagName rxElementTagName = RxElementTagName.Text;
        RelaxInstance.Companion.getClass();
        super(rxElementTagName, RelaxInstance.currentInstance.getRendererFunction().LJJIL());
    }

    public final void LJIL(Long l) {
        AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = AFLambdaS377S0000000_19.get$arr$(133);
        if (l != null) {
            C948670agY c948670agY = new C948670agY();
            c948670agY.LJIL((String) aFLambdaS377S0000000_19.invoke(l));
            LJ(c948670agY);
        }
    }

    public final void LJJ(String str) {
        AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(142);
        if (str != null) {
            C948670agY c948670agY = new C948670agY();
            aFLambdaS380S0000000_22.invoke(str);
            c948670agY.LJIL(str);
            LJ(c948670agY);
        }
    }

    public final void LJJI(Function0<Long> ___val) {
        Intrinsics.checkNotNullParameter(___val, "___val");
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(57);
        C948670agY c948670agY = new C948670agY();
        RelaxFrameworkKt.LJIJI(new ALambdaS296S0300000_22((Function0) ___val, (Function0<Object>) c948670agY, (C948670agY) aFLambdaS353S0000000_1, (Function1<Object, String>) 75));
        LJ(c948670agY);
    }

    public final void LJJIFFI(Function0<String> ___val) {
        Intrinsics.checkNotNullParameter(___val, "___val");
        AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(143);
        C948670agY c948670agY = new C948670agY();
        RelaxFrameworkKt.LJIJI(new ALambdaS296S0300000_22((Function0) ___val, (Function0<Object>) c948670agY, (C948670agY) aFLambdaS380S0000000_22, (Function1<Object, String>) 75));
        LJ(c948670agY);
    }
}
