package kotlin.jvm.internal;

import X.C0IZE;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS10S0200200_11 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0200200_11 aLambdaS10S0200200_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_app_config_ready");
        jSONObject.put("timestamp", aLambdaS10S0200200_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("duration", aLambdaS10S0200200_11.j3);
        jSONObject2.put("codeFortifyConfig", (JSONObject) aLambdaS10S0200200_11.l0);
        ((RouteIdData) aLambdaS10S0200200_11.l1).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0200200_11 aLambdaS10S0200200_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_double_ready");
        jSONObject.put("timestamp", aLambdaS10S0200200_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("ready_reason", ((C0IZE) aLambdaS10S0200200_11.l1).LIZ);
        jSONObject2.put("interval_duration", aLambdaS10S0200200_11.j3);
        jSONObject.put("common", new JSONObject());
        ((RouteIdData) aLambdaS10S0200200_11.l0).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0200200_11(long j, long j2, JSONObject jSONObject, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.j3 = j2;
        this.l0 = jSONObject;
        this.l1 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0200200_11(long j, C0IZE c0ize, long j2, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.l1 = c0ize;
        this.j3 = j2;
        this.l0 = routeIdData;
    }
}
