package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS56S0010000_7 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S0010000_7 aLambdaS56S0010000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestStart  fastMode:");
        sb.append(aLambdaS56S0010000_7.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S0010000_7 aLambdaS56S0010000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEvent:横向手指往右边移  result:");
        sb.append(aLambdaS56S0010000_7.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS56S0010000_7 aLambdaS56S0010000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEvent:横向手指往左边移  result:");
        sb.append(aLambdaS56S0010000_7.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS56S0010000_7 aLambdaS56S0010000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEvent:横向手指往右边移  result:");
        sb.append(aLambdaS56S0010000_7.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS56S0010000_7 aLambdaS56S0010000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEvent:横向手指往左边移  result:");
        sb.append(aLambdaS56S0010000_7.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS56S0010000_7 aLambdaS56S0010000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestStart  fastMode:");
        sb.append(aLambdaS56S0010000_7.z0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0010000_7(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
