package kotlin.jvm.internal;

import X.C0E0O;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS14S0120000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0120000_7 aLambdaS14S0120000_7) {
        String logId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestEnd  fastMode:");
        sb.append(aLambdaS14S0120000_7.z1);
        sb.append(" success:");
        sb.append(aLambdaS14S0120000_7.z2);
        sb.append(" logId:");
        DownLinkDataResponse downLinkDataResponseLIZLLL = ((C0E0O) aLambdaS14S0120000_7.l0).LIZLLL();
        if (downLinkDataResponseLIZLLL != null) {
            logId = downLinkDataResponseLIZLLL.getLogId();
        } else {
            logId = null;
        }
        sb.append(logId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0120000_7 aLambdaS14S0120000_7) {
        String logId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestEnd  fastMode:");
        sb.append(aLambdaS14S0120000_7.z1);
        sb.append(" success:");
        sb.append(aLambdaS14S0120000_7.z2);
        sb.append("  logId:");
        DownLinkDataResponse downLinkDataResponseLIZLLL = ((C0E0O) aLambdaS14S0120000_7.l0).LIZLLL();
        if (downLinkDataResponseLIZLLL != null) {
            logId = downLinkDataResponseLIZLLL.getLogId();
        } else {
            logId = null;
        }
        sb.append(logId);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0120000_7(boolean z, boolean z2, C0E0O c0e0o, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.z2 = z2;
        this.l0 = c0e0o;
    }
}
