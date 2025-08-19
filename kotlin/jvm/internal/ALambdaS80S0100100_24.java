package kotlin.jvm.internal;

import com.bytedance.android.bcm.api.model.BcmParams;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS80S0100100_24 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        return ((JSONObject) aLambdaS80S0100100_24.l0).put("cid", aLambdaS80S0100100_24.j1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        return ((JSONObject) aLambdaS80S0100100_24.l0).put("cid", aLambdaS80S0100100_24.j1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        BcmParams bcmParams = (BcmParams) aLambdaS80S0100100_24.l0;
        bcmParams.put("cid", aLambdaS80S0100100_24.j1);
        return bcmParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        return ((JSONObject) aLambdaS80S0100100_24.l0).put("cid", aLambdaS80S0100100_24.j1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        BcmParams bcmParams = (BcmParams) aLambdaS80S0100100_24.l0;
        bcmParams.put("cid", aLambdaS80S0100100_24.j1);
        return bcmParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        return ((JSONObject) aLambdaS80S0100100_24.l0).put("cid", aLambdaS80S0100100_24.j1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        BcmParams bcmParams = (BcmParams) aLambdaS80S0100100_24.l0;
        bcmParams.put("cid", aLambdaS80S0100100_24.j1);
        return bcmParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS80S0100100_24 aLambdaS80S0100100_24) {
        return ((JSONObject) aLambdaS80S0100100_24.l0).put("cid", aLambdaS80S0100100_24.j1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0100100_24(JSONObject jSONObject, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0100100_24(BcmParams bcmParams, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = bcmParams;
        this.j1 = j;
    }
}
