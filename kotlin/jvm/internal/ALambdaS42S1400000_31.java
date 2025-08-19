package kotlin.jvm.internal;

import X.C1503180p6v;
import X.C1526890pjA;
import X.C1528640plz;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.RequestParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS42S1400000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S1400000_31 aLambdaS42S1400000_31) {
        RequestParams requestParams;
        Forest forest = (Forest) aLambdaS42S1400000_31.l1;
        String str = aLambdaS42S1400000_31.s0;
        C1526890pjA c1526890pjA = (C1526890pjA) aLambdaS42S1400000_31.l2;
        if (c1526890pjA == null || (requestParams = c1526890pjA.LIZLLL) == null) {
            requestParams = new RequestParams(C1503180p6v.LIZ((PreloadType) aLambdaS42S1400000_31.l4));
        }
        forest.preload(str, requestParams, (JSONObject) aLambdaS42S1400000_31.l3, AFLambdaS389S0000000_31.get$arr$(26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S1400000_31 aLambdaS42S1400000_31) {
        Forest forest = (Forest) aLambdaS42S1400000_31.l1;
        String str = aLambdaS42S1400000_31.s0;
        RequestParams requestParams = (C1528640plz) aLambdaS42S1400000_31.l2;
        if (requestParams == null) {
            requestParams = new RequestParams(C1503180p6v.LIZ((PreloadType) aLambdaS42S1400000_31.l4));
        }
        forest.preload(str, requestParams, (JSONObject) aLambdaS42S1400000_31.l3, AFLambdaS389S0000000_31.get$arr$(28));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S1400000_31(Forest forest, Forest forest2, String str, C1528640plz<Object> c1528640plz, PreloadType preloadType, JSONObject jSONObject) {
        super(0);
        this.$t = jSONObject;
        this.l1 = forest;
        this.s0 = forest2;
        this.l2 = str;
        this.l4 = c1528640plz;
        this.l3 = preloadType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S1400000_31(Forest forest, String str, C1526890pjA c1526890pjA, PreloadType preloadType, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = forest;
        this.s0 = str;
        this.l2 = c1526890pjA;
        this.l4 = preloadType;
        this.l3 = jSONObject;
    }
}
