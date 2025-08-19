package kotlin.jvm.internal;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ALambdaS36S2200000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S2200000_10 aLambdaS36S2200000_10) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie((CookieManager) aLambdaS36S2200000_10.l3, aLambdaS36S2200000_10.s0, aLambdaS36S2200000_10.s1, (ValueCallback) aLambdaS36S2200000_10.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S2200000_10 aLambdaS36S2200000_10) throws JSONException {
        Map<String, String> map = InternalWatcher.LIZ.get(aLambdaS36S2200000_10.s1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sdk_version", "9.2.0");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        Map map2 = (Map) aLambdaS36S2200000_10.l2;
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                jSONObject.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        Map map3 = (Map) aLambdaS36S2200000_10.l3;
        if (map3 != null) {
            for (Map.Entry entry3 : map3.entrySet()) {
                jSONObject2.put((String) entry3.getKey(), entry3.getValue());
            }
        }
        SDKMonitorUtils.getInstance("8560").monitorEvent(aLambdaS36S2200000_10.s0, jSONObject, jSONObject2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S2200000_10(CookieManager cookieManager, String str, String str2, ValueCallback valueCallback, int i) {
        super(0);
        this.$t = i;
        this.l3 = cookieManager;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = valueCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S2200000_10(String str, String str2, String str3, Map<String, String> map, Map<String, ? extends Object> map2) {
        super(0);
        this.$t = map2;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
        this.l3 = map;
    }
}
