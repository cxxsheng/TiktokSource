package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS12S0100200_9 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0100200_9 aLambdaS12S0100200_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fmpDuration:");
        sb.append(aLambdaS12S0100200_9.j1 - aLambdaS12S0100200_9.j2);
        sb.append(",statisticInfo:");
        sb.append((Map) aLambdaS12S0100200_9.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0100200_9 aLambdaS12S0100200_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fmpDuration:");
        sb.append(aLambdaS12S0100200_9.j1 - aLambdaS12S0100200_9.j2);
        sb.append(",statisticInfo:");
        sb.append((Map) aLambdaS12S0100200_9.l0);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS12S0100200_9) (LINE:67239939) kotlin.jvm.internal.ALambdaS12S0100200_9.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:long), (r1 I:kotlin.jvm.internal.ALambdaS12S0100200_9) (LINE:67239941) kotlin.jvm.internal.ALambdaS12S0100200_9.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0007: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS12S0100200_9) (LINE:67239943) kotlin.jvm.internal.ALambdaS12S0100200_9.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS12S0100200_9, kotlin.jvm.internal.Lambda] */
    public ALambdaS12S0100200_9(long j, long j2, long j3, Map<String, String> map) {
        long j4;
        long j5;
        Object obj;
        lambda.$t = map;
        lambda.j1 = j4;
        lambda.j2 = j5;
        lambda.l0 = obj;
        ?? lambda = new Lambda(0);
    }
}
