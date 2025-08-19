package kotlin.jvm.internal;

import X.C039G;
import android.os.Bundle;
import com.ss.android.ugc.aweme.tetris.abs.AbsComponentsManager;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ALambdaS68S0500000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0500000_48 aLambdaS68S0500000_48) {
        ((AbsComponentsManager) aLambdaS68S0500000_48.l4).LJFF((List) aLambdaS68S0500000_48.l1, aLambdaS68S0500000_48.l3, false, (Bundle) aLambdaS68S0500000_48.l0, (C039G) aLambdaS68S0500000_48.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S0500000_48 aLambdaS68S0500000_48) {
        ((AbsComponentsManager) aLambdaS68S0500000_48.l4).LJFF((List) aLambdaS68S0500000_48.l0, aLambdaS68S0500000_48.l3, true, (Bundle) aLambdaS68S0500000_48.l1, (C039G) aLambdaS68S0500000_48.l2);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS68S0500000_48(com.ss.android.ugc.aweme.tetris.abs.AbsComponentsManager r3, com.ss.android.ugc.aweme.tetris.abs.AbsComponentsManager<T> r4, java.util.List<X.C0O4I<T>> r5, T r6, android.os.Bundle r7, X.C039G r8) {
        /*
            r2 = this;
            r2.$t = r8
            if (r8 == 0) goto L14
            r1 = r2
            r1.l4 = r3
            r1.l0 = r4
            r1.l3 = r5
            r1.l1 = r6
            r1.l2 = r7
            r0 = 0
        L10:
            r1.<init>(r0)
            return
        L14:
            r1 = r2
            r1.l4 = r3
            r1.l1 = r4
            r1.l3 = r5
            r1.l0 = r6
            r1.l2 = r7
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS68S0500000_48.<init>(com.ss.android.ugc.aweme.tetris.abs.AbsComponentsManager, java.util.List, java.lang.Object, android.os.Bundle, X.039G, int):void");
    }
}
