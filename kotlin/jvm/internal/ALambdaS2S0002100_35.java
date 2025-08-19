package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS2S0002100_35 extends Lambda implements Function0 {
    public final int $t;
    public int i0;
    public int i1;
    public long j2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0002100_35 aLambdaS2S0002100_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceContext in buildViewTree duration:");
        sb.append(aLambdaS2S0002100_35.j2);
        sb.append(",totalCount:");
        sb.append(aLambdaS2S0002100_35.i0);
        sb.append(",replacedCount:");
        sb.append(aLambdaS2S0002100_35.i1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0002100_35 aLambdaS2S0002100_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceContext in reuse duration:");
        sb.append(aLambdaS2S0002100_35.j2);
        sb.append(",totalCount:");
        sb.append(aLambdaS2S0002100_35.i1);
        sb.append(",replacedCount:");
        sb.append(aLambdaS2S0002100_35.i0);
        return StringBuilderCache.release(sb);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S0002100_35(long r3, int r5, int r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L10
            r1 = r2
            r1.j2 = r3
            r1.i1 = r5
            r1.i0 = r6
            r0 = 0
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.j2 = r3
            r1.i0 = r5
            r1.i1 = r6
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S0002100_35.<init>(long, int, int, int):void");
    }
}
