package kotlin.jvm.internal;

import X.C1368780lc9;
import X.C1375870lna;
import X.C1375890lnc;
import X.C817760Vvn;
import X.InterfaceC1375820lnV;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.shortvideo.aigc.exception.AigcException;
import com.ss.android.ugc.aweme.shortvideo.aigc.manager.AigcEcgMonitor;
import java.util.HashMap;
import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS11S1200100_29 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1200100_29 aLambdaS11S1200100_29, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS11S1200100_29.j3;
        HashMap perfInfo = (HashMap) aLambdaS11S1200100_29.l2;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("erase_dag_cost", Long.valueOf(jCurrentTimeMillis));
        HashMap mapLIZ = C1375890lnc.LIZ((HashMap) aLambdaS11S1200100_29.l2);
        ((InterfaceC1375820lnV) aLambdaS11S1200100_29.l1).LIZ(C1375870lna.LIZ((C1375870lna) obj, mapLIZ));
        AigcEcgMonitor.LIZLLL(jCurrentTimeMillis, "tool_performance_erase_result", aLambdaS11S1200100_29.s0, mapLIZ, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1200100_29 aLambdaS11S1200100_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "color_filter");
        creativeMobEvent.appendParam("duration", aLambdaS11S1200100_29.j3);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("resource_id", ((C1368780lc9) aLambdaS11S1200100_29.l2).LIZ);
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        creativeMobEvent.appendParam("error_code", (Integer) aLambdaS11S1200100_29.l1);
        creativeMobEvent.appendParam("error_msg", aLambdaS11S1200100_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S1200100_29 aLambdaS11S1200100_29, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS11S1200100_29.j3;
        HashMap perfInfo = (HashMap) aLambdaS11S1200100_29.l2;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("erase_dag_cost", Long.valueOf(jCurrentTimeMillis));
        HashMap mapLIZ = C1375890lnc.LIZ((HashMap) aLambdaS11S1200100_29.l2);
        String message = th.getMessage();
        if (message == null) {
            message = "unknown";
        }
        int errorCode = -2;
        if (th instanceof TimeoutException) {
            ((InterfaceC1375820lnV) aLambdaS11S1200100_29.l1).onTimeout();
        } else if (th instanceof AigcException) {
            AigcException aigcException = (AigcException) th;
            errorCode = aigcException.getErrorCode();
            if (aigcException.getErrorCode() != -10004 && aigcException.getErrorCode() != -10005) {
                InterfaceC1375820lnV interfaceC1375820lnV = (InterfaceC1375820lnV) aLambdaS11S1200100_29.l1;
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1186a7);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                interfaceC1375820lnV.LIZIZ(strLJFF, errorCode, message, mapLIZ);
            } else {
                InterfaceC1375820lnV interfaceC1375820lnV2 = (InterfaceC1375820lnV) aLambdaS11S1200100_29.l1;
                aigcException.getErrorCode();
                String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1186a8);
                Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                interfaceC1375820lnV2.LIZIZ(strLJFF2, errorCode, message, mapLIZ);
            }
        } else {
            InterfaceC1375820lnV interfaceC1375820lnV3 = (InterfaceC1375820lnV) aLambdaS11S1200100_29.l1;
            String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f1186a7);
            Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
            interfaceC1375820lnV3.LIZIZ(strLJFF3, -2, message, mapLIZ);
        }
        AigcEcgMonitor.LIZ("tool_performance_erase_result", aLambdaS11S1200100_29.s0, jCurrentTimeMillis, Integer.valueOf(errorCode), message, false, mapLIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1200100_29(long j, C1368780lc9 c1368780lc9, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = c1368780lc9;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS11S1200100_29) (LINE:84082691) kotlin.jvm.internal.ALambdaS11S1200100_29.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS11S1200100_29) (LINE:84082693) kotlin.jvm.internal.ALambdaS11S1200100_29.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS11S1200100_29, kotlin.jvm.internal.Lambda] */
    public ALambdaS11S1200100_29(long j, long j2, HashMap<String, Object> map, InterfaceC1375820lnV<C1375870lna> interfaceC1375820lnV, String str) {
        long j3;
        Object obj;
        lambda.$t = str;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = map;
        lambda.s0 = interfaceC1375820lnV;
        ?? lambda = new Lambda(1);
    }
}
