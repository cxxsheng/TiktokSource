package kotlin.jvm.internal;

import X.C813260VoX;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS43S2000000_19 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S2000000_19 aLambdaS43S2000000_19) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("source_btm_token", aLambdaS43S2000000_19.s0);
        jSONObject.putOpt("message", "get pre from sourceBtmToken fail");
        jSONObject.putOpt("type", aLambdaS43S2000000_19.s1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S2000000_19 aLambdaS43S2000000_19) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ticket", C813260VoX.LIZ(aLambdaS43S2000000_19.s0));
        jSONObject.put("ts_sign", C813260VoX.LIZ(aLambdaS43S2000000_19.s1));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S2000000_19(String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
