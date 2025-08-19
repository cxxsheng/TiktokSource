package kotlin.jvm.internal;

import X.C1387490m6K;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS45S2000000_29 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS45S2000000_29 aLambdaS45S2000000_29) {
        C1387490m6K.LIZIZ(aLambdaS45S2000000_29.s0, aLambdaS45S2000000_29.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS45S2000000_29 aLambdaS45S2000000_29) {
        C1387490m6K.LIZIZ(aLambdaS45S2000000_29.s0, aLambdaS45S2000000_29.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S2000000_29 aLambdaS45S2000000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view: ");
        sb.append(aLambdaS45S2000000_29.s1);
        sb.append('\n');
        sb.append("btm: ");
        sb.append(aLambdaS45S2000000_29.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S2000000_29 aLambdaS45S2000000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view: ");
        sb.append(aLambdaS45S2000000_29.s1);
        sb.append('\n');
        sb.append("btm: ");
        sb.append(aLambdaS45S2000000_29.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S2000000_29 aLambdaS45S2000000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment: ");
        sb.append(aLambdaS45S2000000_29.s0);
        sb.append('\n');
        sb.append("view: ");
        sb.append(aLambdaS45S2000000_29.s1);
        return StringBuilderCache.release(sb);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS45S2000000_29(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS45S2000000_29.<init>(java.lang.String, java.lang.String, int):void");
    }
}
