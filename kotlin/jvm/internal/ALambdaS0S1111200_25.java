package kotlin.jvm.internal;

import X.C1127440fKt;
import X.C1139710feg;
import X.C21031085q;
import X.InterfaceC1139630feY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeAckData;
import com.ss.android.ugc.aweme.task.tribute.report.PayTributeReportManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS0S1111200_25 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public long j5;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1111200_25 aLambdaS0S1111200_25, Object obj) {
        Throwable th = (Throwable) obj;
        if (aLambdaS0S1111200_25.z2) {
            C1127440fKt.LIZ.LIZIZ("PayTributeReportManager", "reporterProgress callback");
            InterfaceC1139630feY interfaceC1139630feY = (InterfaceC1139630feY) aLambdaS0S1111200_25.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("重试失败e:");
            sb.append(th);
            interfaceC1139630feY.onFail(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request error: ");
            sb2.append(th.getMessage());
            C21031085q.LIZ(-1, System.currentTimeMillis() - aLambdaS0S1111200_25.j4, "/luckycat/crossover/v1/general_ack_time/", StringBuilderCache.release(sb2));
        } else {
            C1127440fKt.LIZ.LIZIZ("PayTributeReportManager", "retry reporterProgress");
            PayTributeReportManager.LIZ(aLambdaS0S1111200_25.s0, aLambdaS0S1111200_25.i3, aLambdaS0S1111200_25.j5, (InterfaceC1139630feY) aLambdaS0S1111200_25.l1, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1111200_25 aLambdaS0S1111200_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL()) {
            PayTributeAckData payTributeAckData = (PayTributeAckData) c1139710feg.LIZ();
            if (payTributeAckData != null) {
                ((InterfaceC1139630feY) aLambdaS0S1111200_25.l1).LIZ(payTributeAckData);
            } else {
                C1127440fKt c1127440fKt = C1127440fKt.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("data null token:");
                sb.append(aLambdaS0S1111200_25.s0);
                c1127440fKt.LIZ("PayTributeReportManager", StringBuilderCache.release(sb));
            }
        } else if (aLambdaS0S1111200_25.z2) {
            C1127440fKt.LIZ.LIZIZ("PayTributeReportManager", "reporterProgress callback");
            InterfaceC1139630feY interfaceC1139630feY = (InterfaceC1139630feY) aLambdaS0S1111200_25.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("业务失败e:");
            sb2.append(c1139710feg.getErrorMsg());
            interfaceC1139630feY.onFail(StringBuilderCache.release(sb2));
        } else {
            C1127440fKt.LIZ.LIZIZ("PayTributeReportManager", "retry reporterProgress");
            PayTributeReportManager.LIZ(aLambdaS0S1111200_25.s0, aLambdaS0S1111200_25.i3, aLambdaS0S1111200_25.j5, (InterfaceC1139630feY) aLambdaS0S1111200_25.l1, true);
        }
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ = c1139710feg.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C21031085q.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS0S1111200_25.j4, "/luckycat/crossover/v1/general_ack_time/", strLIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1111200_25(String str, boolean z, InterfaceC1139630feY interfaceC1139630feY, int i, long j, long j2, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.z2 = z;
        this.l1 = interfaceC1139630feY;
        this.i3 = i;
        this.j5 = j;
        this.j4 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1111200_25(boolean z, InterfaceC1139630feY interfaceC1139630feY, long j, String str, int i, long j2, int i2) {
        super(1);
        this.$t = i2;
        this.z2 = z;
        this.l1 = interfaceC1139630feY;
        this.j4 = j;
        this.s0 = str;
        this.i3 = i;
        this.j5 = j2;
    }
}
