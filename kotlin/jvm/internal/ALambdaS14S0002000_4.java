package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS14S0002000_4 extends Lambda implements Function0 {
    public final int $t;
    public int i0;
    public int i1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0002000_4 aLambdaS14S0002000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("移动  fromPosition:");
        sb.append(aLambdaS14S0002000_4.i0);
        sb.append("  toPosition:");
        sb.append(aLambdaS14S0002000_4.i1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0002000_4 aLambdaS14S0002000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBlurViewSize,scaledWidth:");
        sb.append(aLambdaS14S0002000_4.i1);
        sb.append(",scaledHeight:");
        sb.append(aLambdaS14S0002000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS14S0002000_4 aLambdaS14S0002000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("continue wait!.current:");
        sb.append(aLambdaS14S0002000_4.i1);
        sb.append(",before:");
        sb.append(aLambdaS14S0002000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS14S0002000_4 aLambdaS14S0002000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("judge fullPreload,preloadedCount:");
        sb.append(aLambdaS14S0002000_4.i1);
        sb.append(",allowCount:");
        sb.append(aLambdaS14S0002000_4.i0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS14S0002000_4 aLambdaS14S0002000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("targetViewY:");
        sb.append(aLambdaS14S0002000_4.i1);
        sb.append("   parentViewY:");
        sb.append(aLambdaS14S0002000_4.i0);
        sb.append("  dy: ");
        sb.append(aLambdaS14S0002000_4.i1 - aLambdaS14S0002000_4.i0);
        return StringBuilderCache.release(sb);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS14S0002000_4(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r0 = 0
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r0 = 0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS14S0002000_4.<init>(int, int, int):void");
    }
}
