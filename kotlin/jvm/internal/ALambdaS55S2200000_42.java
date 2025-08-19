package kotlin.jvm.internal;

import X.C01OL;
import X.C20589015af;
import X.C20590215ar;
import com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod;
import com.bytedance.android.shopping.order.PublishUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class ALambdaS55S2200000_42 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S2200000_42 aLambdaS55S2200000_42, Object obj, Object obj2) throws JSONException {
        ((Boolean) obj).booleanValue();
        TransmitHandler transmitHandler = PublishUtil.LIZ;
        PublishUtil.LIZ((String) obj2, aLambdaS55S2200000_42.s1, aLambdaS55S2200000_42.s0);
        ((ECOpenVideoEditorMethod) aLambdaS55S2200000_42.l3).LIZIZ(0, (C01OL) aLambdaS55S2200000_42.l2, "成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S2200000_42 aLambdaS55S2200000_42, Object obj, Object obj2) throws JSONException {
        ((Boolean) obj).booleanValue();
        TransmitHandler transmitHandler = PublishUtil.LIZ;
        PublishUtil.LIZ((String) obj2, aLambdaS55S2200000_42.s1, aLambdaS55S2200000_42.s0);
        ((C20589015af) aLambdaS55S2200000_42.l3).LIZ(0, ((C20590215ar) aLambdaS55S2200000_42.l2).LIZIZ, "成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS55S2200000_42 aLambdaS55S2200000_42, Object obj, Object obj2) throws JSONException {
        ((Boolean) obj).booleanValue();
        TransmitHandler transmitHandler = PublishUtil.LIZ;
        PublishUtil.LIZ((String) obj2, aLambdaS55S2200000_42.s1, aLambdaS55S2200000_42.s0);
        ((C20589015af) aLambdaS55S2200000_42.l3).LIZ(0, ((C20590215ar) aLambdaS55S2200000_42.l2).LIZIZ, "成功");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S2200000_42(String str, String str2, C20589015af c20589015af, C20590215ar c20590215ar, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = c20589015af;
        this.l2 = c20590215ar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S2200000_42(String str, String str2, ECOpenVideoEditorMethod eCOpenVideoEditorMethod, C01OL c01ol, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = eCOpenVideoEditorMethod;
        this.l2 = c01ol;
    }
}
