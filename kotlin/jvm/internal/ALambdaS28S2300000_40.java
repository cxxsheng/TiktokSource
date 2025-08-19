package kotlin.jvm.internal;

import com.bytedance.android.ec.core.clientai.ClientAIServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS28S2300000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S2300000_40 aLambdaS28S2300000_40) {
        ((Function1) aLambdaS28S2300000_40.l2).invoke(((ClientAIServiceImpl) aLambdaS28S2300000_40.l4).getSingleDictFeatureSync(aLambdaS28S2300000_40.s1, aLambdaS28S2300000_40.s0, (JSONObject) aLambdaS28S2300000_40.l3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S2300000_40 aLambdaS28S2300000_40) {
        ((Function1) aLambdaS28S2300000_40.l2).invoke(((ClientAIServiceImpl) aLambdaS28S2300000_40.l4).getSingleNumericFeatureSync(aLambdaS28S2300000_40.s1, aLambdaS28S2300000_40.s0, (JSONObject) aLambdaS28S2300000_40.l3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S2300000_40 aLambdaS28S2300000_40) {
        ((Function1) aLambdaS28S2300000_40.l2).invoke(((ClientAIServiceImpl) aLambdaS28S2300000_40.l4).getSingleSeqFeatureSync(aLambdaS28S2300000_40.s1, aLambdaS28S2300000_40.s0, (JSONObject) aLambdaS28S2300000_40.l3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S2300000_40 aLambdaS28S2300000_40) {
        ((Function1) aLambdaS28S2300000_40.l2).invoke(((ClientAIServiceImpl) aLambdaS28S2300000_40.l4).getSingleStringFeatureSync(aLambdaS28S2300000_40.s1, aLambdaS28S2300000_40.s0, (JSONObject) aLambdaS28S2300000_40.l3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S2300000_40(ClientAIServiceImpl clientAIServiceImpl, ClientAIServiceImpl clientAIServiceImpl2, String str, String str2, JSONObject jSONObject, Function1<? super JSONObject, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l4 = clientAIServiceImpl;
        this.s1 = clientAIServiceImpl2;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = jSONObject;
    }
}
