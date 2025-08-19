package kotlin.jvm.internal;

import X.C0LF4;
import X.C0LF9;
import X.C0LFF;
import android.net.Uri;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.FlowableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes5.dex */
public class ALambdaS8S1301000_12 extends Lambda implements Function3 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1301000_12 aLambdaS8S1301000_12, Object obj, Object obj2, Object obj3) {
        String checkType = (String) obj;
        ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        if (!zBooleanValue) {
            ((C0LFF) aLambdaS8S1301000_12.l2).LJIIJJI = true;
        }
        ((C0LFF) aLambdaS8S1301000_12.l2).LJ().add(new C0LF9(aLambdaS8S1301000_12.i4, (Uri) aLambdaS8S1301000_12.l3, UGCMonitor.TYPE_VIDEO, aLambdaS8S1301000_12.s0));
        FlowableEmitter flowableEmitter = (FlowableEmitter) aLambdaS8S1301000_12.l1;
        Intrinsics.checkNotNull(flowableEmitter);
        FlowableEmitter flowableEmitterLIZ = C0LF4.LIZ(flowableEmitter);
        if (flowableEmitterLIZ != null) {
            flowableEmitterLIZ.onNext(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1301000_12 aLambdaS8S1301000_12, Object obj, Object obj2, Object obj3) {
        String checkType = (String) obj;
        ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        if (!zBooleanValue) {
            ((C0LFF) aLambdaS8S1301000_12.l2).LJIIJJI = true;
        }
        ((C0LFF) aLambdaS8S1301000_12.l2).LJ().add(new C0LF9(aLambdaS8S1301000_12.i4, (Uri) aLambdaS8S1301000_12.l3, UGCMonitor.TYPE_VIDEO, aLambdaS8S1301000_12.s0));
        FlowableEmitter flowableEmitter = (FlowableEmitter) aLambdaS8S1301000_12.l1;
        Intrinsics.checkNotNull(flowableEmitter);
        FlowableEmitter flowableEmitterLIZ = C0LF4.LIZ(flowableEmitter);
        if (flowableEmitterLIZ != null) {
            flowableEmitterLIZ.onNext(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S1301000_12(C0LFF c0lff, C0LFF c0lff2, Uri uri, String str, int i, FlowableEmitter<Boolean> flowableEmitter) {
        super(3);
        this.$t = flowableEmitter;
        this.l2 = c0lff;
        this.l3 = c0lff2;
        this.s0 = uri;
        this.i4 = str;
        this.l1 = i;
    }
}
