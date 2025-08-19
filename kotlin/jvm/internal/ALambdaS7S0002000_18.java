package kotlin.jvm.internal;

import X.C0U9R;
import X.C693630R2o;
import X.C761230Tmo;
import X.C771820U9h;
import X.InterfaceC428940Gl7;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS7S0002000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S0002000_18 aLambdaS7S0002000_18, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZJ(aLambdaS7S0002000_18.i0, aLambdaS7S0002000_18.i1, C761230Tmo.LIZ(RenderBuz.ADVANCED_EDIT, RenderOp.SWAP));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0002000_18 aLambdaS7S0002000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, Integer.valueOf(aLambdaS7S0002000_18.i0), new Pair(Integer.valueOf(aLambdaS7S0002000_18.i0), Integer.valueOf(aLambdaS7S0002000_18.i1)), new C693630R2o(Unit.INSTANCE), null, 199);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0002000_18 aLambdaS7S0002000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(Integer.valueOf(aLambdaS7S0002000_18.i0), Integer.valueOf(aLambdaS7S0002000_18.i1)), null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0002000_18 aLambdaS7S0002000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(Integer.valueOf(aLambdaS7S0002000_18.i1), Integer.valueOf(aLambdaS7S0002000_18.i0)), null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0002000_18 aLambdaS7S0002000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, new C693630R2o(new Triple(-1, Integer.valueOf(aLambdaS7S0002000_18.i1), Integer.valueOf(aLambdaS7S0002000_18.i0))), null, null, null, null, null, null, 32511);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS7S0002000_18(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto L5;
                case 4: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S0002000_18.<init>(int, int, int):void");
    }
}
