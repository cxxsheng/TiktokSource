package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.C2MonitorAction;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class ALambdaS75S0100100_13 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0100100_13 aLambdaS75S0100100_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMethodBegin: ");
        sb.append(((C2MonitorAction) aLambdaS75S0100100_13.l0).getValue());
        sb.append(", time=");
        sb.append(aLambdaS75S0100100_13.j1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0100100_13 aLambdaS75S0100100_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMethodEnd: ");
        sb.append(((C2MonitorAction) aLambdaS75S0100100_13.l0).getValue());
        sb.append(", cost time=");
        sb.append(aLambdaS75S0100100_13.j1);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0100100_13(C2MonitorAction c2MonitorAction, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2MonitorAction;
        this.j1 = j;
    }
}
