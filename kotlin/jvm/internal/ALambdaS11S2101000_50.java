package kotlin.jvm.internal;

import X.C1786910wUY;
import X.C2303321Ez1;
import X.InterfaceC2325771Fu8;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.SaveHistoryMiddleware;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS11S2101000_50 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S2101000_50 aLambdaS11S2101000_50) throws JSONException {
        PageInfo pageInfoCopy = ((PageInfo) aLambdaS11S2101000_50.l2).copy();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageInfo", pageInfoCopy.toString());
        jSONObject.put("btmPre", aLambdaS11S2101000_50.s0);
        jSONObject.put("step", aLambdaS11S2101000_50.i3);
        jSONObject.put("sourcePageId", aLambdaS11S2101000_50.s1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S2101000_50 aLambdaS11S2101000_50) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm", aLambdaS11S2101000_50.s0);
        linkedHashMap.put("error_code", Integer.valueOf(aLambdaS11S2101000_50.i3));
        linkedHashMap.put("tips", aLambdaS11S2101000_50.s1);
        JSONObject jSONObject = new JSONObject(linkedHashMap);
        jSONObject.put("extend_info", (JSONObject) aLambdaS11S2101000_50.l2);
        C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3("btm_quality", jSONObject));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS11S2101000_50 aLambdaS11S2101000_50) {
        InterfaceC2325771Fu8 interfaceC2325771Fu8LIZJ = ((SaveHistoryMiddleware) aLambdaS11S2101000_50.l2).LIZJ.LIZJ();
        String str = aLambdaS11S2101000_50.s1;
        String strLIZ = ((SaveHistoryMiddleware) aLambdaS11S2101000_50.l2).LIZ.LIZ();
        interfaceC2325771Fu8LIZJ.LJFF(new C1786910wUY(aLambdaS11S2101000_50.i3, str, 0L, System.currentTimeMillis(), strLIZ, aLambdaS11S2101000_50.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S2101000_50 aLambdaS11S2101000_50) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm", aLambdaS11S2101000_50.s0);
        linkedHashMap.put("error_code", Integer.valueOf(aLambdaS11S2101000_50.i3));
        linkedHashMap.put("tips", aLambdaS11S2101000_50.s1);
        for (Map.Entry entry : ((Map) aLambdaS11S2101000_50.l2).entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3("btm_quality", new JSONObject(linkedHashMap)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2101000_50(String str, int i, String str2, Map map, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.i3 = i;
        this.s1 = str2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2101000_50(PageInfo pageInfo, String str, int i, String str2, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = pageInfo;
        this.s0 = str;
        this.i3 = i;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2101000_50(SaveHistoryMiddleware saveHistoryMiddleware, String str, int i, String str2, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = saveHistoryMiddleware;
        this.s1 = str;
        this.i3 = i;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2101000_50(String str, int i, String str2, JSONObject jSONObject, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.i3 = i;
        this.s1 = str2;
        this.l2 = jSONObject;
    }
}
