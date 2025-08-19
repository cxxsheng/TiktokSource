package kotlin.jvm.internal;

import com.bytedance.locallife.tempo2.vmruntime.impl.bridge.TempoBaseModule;
import com.bytedance.locallife.tempo2.vmruntime.impl.bridge.TempoDefaultModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ALambdaS20S0300100_31 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0300100_31 aLambdaS20S0300100_31, Object obj) {
        ((Callback) aLambdaS20S0300100_31.l1).invoke(0);
        TempoBaseModule.syncToDevTool$default((TempoDefaultModule) aLambdaS20S0300100_31.l2, "updateData", aLambdaS20S0300100_31.j3, (Map) aLambdaS20S0300100_31.l0, 0, null, null, 48, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0300100_31 aLambdaS20S0300100_31, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            String message = th.getMessage();
            ((Callback) aLambdaS20S0300100_31.l1).invoke(102, message);
            TempoBaseModule.syncToDevTool$default((TempoDefaultModule) aLambdaS20S0300100_31.l2, "updateData", aLambdaS20S0300100_31.j3, (Map) aLambdaS20S0300100_31.l0, 102, message, null, 32, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S0300100_31 aLambdaS20S0300100_31, Object obj) {
        ((Callback) aLambdaS20S0300100_31.l1).invoke(0);
        TempoBaseModule.syncToDevTool$default((TempoDefaultModule) aLambdaS20S0300100_31.l2, "updateData", aLambdaS20S0300100_31.j3, (Map) aLambdaS20S0300100_31.l0, 0, null, null, 48, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S0300100_31 aLambdaS20S0300100_31, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            String message = th.getMessage();
            ((Callback) aLambdaS20S0300100_31.l1).invoke(102, message);
            TempoBaseModule.syncToDevTool$default((TempoDefaultModule) aLambdaS20S0300100_31.l2, "updateData", aLambdaS20S0300100_31.j3, (Map) aLambdaS20S0300100_31.l0, 102, message, null, 32, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS20S0300100_31) (LINE:84017161) kotlin.jvm.internal.ALambdaS20S0300100_31.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS20S0300100_31(Callback callback, Callback callback2, TempoDefaultModule tempoDefaultModule, long j, Map<String, ? extends Object> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l1 = callback;
        this.l2 = callback2;
        this.j3 = tempoDefaultModule;
        this.l0 = obj;
    }
}
