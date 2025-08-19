package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS0S2110100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2110100_5 aLambdaS0S2110100_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("msg_id", String.valueOf(aLambdaS0S2110100_5.j4));
        sendEvent.put("msg_show_type", aLambdaS0S2110100_5.s1);
        if (aLambdaS0S2110100_5.s0.length() > 0) {
            sendEvent.put("anchor_id", aLambdaS0S2110100_5.s0);
        }
        Map map = (Map) aLambdaS0S2110100_5.l2;
        if (map != null) {
            sendEvent.putAll(map);
        }
        if (aLambdaS0S2110100_5.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sendEvent.put("is_anchor", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2110100_5 aLambdaS0S2110100_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("msg_id", String.valueOf(aLambdaS0S2110100_5.j4));
        sendEvent.put("msg_show_type", aLambdaS0S2110100_5.s1);
        if (aLambdaS0S2110100_5.s0.length() > 0) {
            sendEvent.put("anchor_id", aLambdaS0S2110100_5.s0);
        }
        Map map = (Map) aLambdaS0S2110100_5.l2;
        if (map != null) {
            sendEvent.putAll(map);
        }
        if (aLambdaS0S2110100_5.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sendEvent.put("is_anchor", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS0S2110100_5) (LINE:100859907) kotlin.jvm.internal.ALambdaS0S2110100_5.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS0S2110100_5) (LINE:100859909) kotlin.jvm.internal.ALambdaS0S2110100_5.s1 java.lang.String, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS0S2110100_5, kotlin.jvm.internal.Lambda] */
    public ALambdaS0S2110100_5(long j, long j2, String str, String str2, Map<String, String> map, boolean z) {
        long j3;
        String str3;
        lambda.$t = z ? 1 : 0;
        lambda.j4 = j3;
        lambda.s1 = str3;
        lambda.s0 = str;
        lambda.l2 = str2;
        lambda.z3 = map;
        ?? lambda = new Lambda(1);
    }
}
