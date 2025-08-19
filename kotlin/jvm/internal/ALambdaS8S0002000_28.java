package kotlin.jvm.internal;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS8S0002000_28 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0002000_28 aLambdaS8S0002000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = aLambdaS8S0002000_28.i0;
        configLayoutParams.width = aLambdaS8S0002000_28.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0002000_28 aLambdaS8S0002000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = aLambdaS8S0002000_28.i1;
        configLayoutParams.width = aLambdaS8S0002000_28.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0002000_28 aLambdaS8S0002000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = aLambdaS8S0002000_28.i1;
        configLayoutParams.width = aLambdaS8S0002000_28.i0;
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS8S0002000_28(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r0 = 1
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r0 = 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS8S0002000_28.<init>(int, int, int):void");
    }
}
