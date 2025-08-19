package kotlin.jvm.internal;

import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS70S0010000_39 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0010000_39 aLambdaS70S0010000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("is_target_page", Boolean.valueOf(aLambdaS70S0010000_39.z0));
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S0010000_39 aLambdaS70S0010000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("is_next_page", Boolean.valueOf(aLambdaS70S0010000_39.z0));
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0010000_39(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
