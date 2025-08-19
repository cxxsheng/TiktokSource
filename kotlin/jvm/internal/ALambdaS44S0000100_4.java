package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS44S0000100_4 extends Lambda implements Function0 {
    public final int $t;
    public long j0;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previewStayDuration: ");
        sb.append(aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomStayDuration: ");
        sb.append(aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLiveComponent duration:");
        sb.append(System.currentTimeMillis() - aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrl duration:");
        sb.append(System.currentTimeMillis() - aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("版本增加:");
        sb.append(aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取当前版本:");
        sb.append(aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTodayStart:");
        sb.append(aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS44S0000100_4 aLambdaS44S0000100_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTotalTimes:");
        sb.append(aLambdaS44S0000100_4.j0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0000100_4(long j, int i) {
        super(0);
        this.$t = i;
        this.j0 = j;
    }
}
