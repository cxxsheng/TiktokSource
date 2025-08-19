package kotlin.jvm.internal;

import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS0S2420000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public boolean z6;
    public boolean z7;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2420000_36 aLambdaS0S2420000_36) {
        byte[] bytes;
        Object obj = aLambdaS0S2420000_36.l4;
        if (obj == null || (obj instanceof Map)) {
            Lazy lazy = XQNetworkUtils.LIZ;
            String str = aLambdaS0S2420000_36.s0;
            String str2 = aLambdaS0S2420000_36.s1;
            List list = (List) aLambdaS0S2420000_36.l3;
            Map map = (Map) obj;
            if (map != null && !map.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(map.entrySet())) {
                    if (indexedValue.getIndex() != 0) {
                        sb.append("&");
                    }
                    sb.append((String) ((Map.Entry) indexedValue.getValue()).getKey());
                    sb.append("=");
                    sb.append(((Map.Entry) indexedValue.getValue()).getValue());
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
            XQNetworkUtils.LIZLLL(str, str2, list, "application/x-www-form-urlencoded", bytes, (INetworkCallBack) aLambdaS0S2420000_36.l2, (Type) aLambdaS0S2420000_36.l5, aLambdaS0S2420000_36.z7, aLambdaS0S2420000_36.z6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2420000_36 aLambdaS0S2420000_36) throws JSONException {
        boolean z;
        byte[] bytes;
        Object obj = aLambdaS0S2420000_36.l4;
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof Map;
        }
        if (z) {
            Lazy lazy = XQNetworkUtils.LIZ;
            String str = aLambdaS0S2420000_36.s0;
            String str2 = aLambdaS0S2420000_36.s1;
            List list = (List) aLambdaS0S2420000_36.l3;
            Map map = (Map) obj;
            if (map != null && !map.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
            XQNetworkUtils.LIZLLL(str, str2, list, "application/json;charset=UTF-8", bytes, (INetworkCallBack) aLambdaS0S2420000_36.l2, (Type) aLambdaS0S2420000_36.l5, aLambdaS0S2420000_36.z7, aLambdaS0S2420000_36.z6);
        } else {
            Lazy lazy2 = XQNetworkUtils.LIZ;
            String str3 = aLambdaS0S2420000_36.s0;
            String str4 = aLambdaS0S2420000_36.s1;
            List list2 = (List) aLambdaS0S2420000_36.l3;
            String json = GsonProtectorUtils.toJson((Gson) XQNetworkUtils.LIZ.getValue(), aLambdaS0S2420000_36.l4);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            byte[] bytes2 = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            XQNetworkUtils.LIZLLL(str3, str4, list2, "application/json;charset=UTF-8", bytes2, (INetworkCallBack) aLambdaS0S2420000_36.l2, (Type) aLambdaS0S2420000_36.l5, aLambdaS0S2420000_36.z7, aLambdaS0S2420000_36.z6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2420000_36(Object obj, Object obj2, String str, String str2, List<? extends XQNameValuePair> list, INetworkCallBack<Object> iNetworkCallBack, Type type, boolean z, boolean z2) {
        super(0);
        this.$t = z2 ? 1 : 0;
        this.l4 = obj;
        this.s0 = obj2;
        this.s1 = str;
        this.l3 = str2;
        this.l2 = list;
        this.l5 = iNetworkCallBack;
        this.z7 = type;
        this.z6 = z;
    }
}
