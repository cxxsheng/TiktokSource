package kotlin.jvm.internal;

import X.InterfaceC2289701Ed3;
import android.view.View;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes46.dex */
public class ALambdaS80S0301000_49 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S0301000_49 aLambdaS80S0301000_49, Object obj, Object obj2) {
        ((FlexboxHelper) aLambdaS80S0301000_49.l2).LJIILJJIL(aLambdaS80S0301000_49.i3, ((Number) obj).intValue(), ((Number) obj2).intValue(), (View) aLambdaS80S0301000_49.l0);
        ((InterfaceC2289701Ed3) aLambdaS80S0301000_49.l1).updateViewCache(aLambdaS80S0301000_49.i3, (View) aLambdaS80S0301000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S0301000_49 aLambdaS80S0301000_49, Object obj, Object obj2) {
        ((FlexboxHelper) aLambdaS80S0301000_49.l1).LJIILJJIL(aLambdaS80S0301000_49.i3, ((Number) obj).intValue(), ((Number) obj2).intValue(), (View) aLambdaS80S0301000_49.l2);
        ((InterfaceC2289701Ed3) aLambdaS80S0301000_49.l0).updateViewCache(aLambdaS80S0301000_49.i3, (View) aLambdaS80S0301000_49.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS80S0301000_49 aLambdaS80S0301000_49, Object obj, Object obj2) {
        ((FlexboxHelper) aLambdaS80S0301000_49.l1).LJIILJJIL(aLambdaS80S0301000_49.i3, ((Number) obj).intValue(), ((Number) obj2).intValue(), (View) aLambdaS80S0301000_49.l2);
        ((InterfaceC2289701Ed3) aLambdaS80S0301000_49.l0).updateViewCache(aLambdaS80S0301000_49.i3, (View) aLambdaS80S0301000_49.l2);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS80S0301000_49(com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper r3, int r4, android.view.View r5, X.InterfaceC2289701Ed3 r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.i3 = r4
            r1.l2 = r5
            r1.l0 = r6
            r0 = 2
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.i3 = r4
            r1.l0 = r5
            r1.l1 = r6
            r0 = 2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS80S0301000_49.<init>(com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper, int, android.view.View, X.1Ed3, int):void");
    }
}
