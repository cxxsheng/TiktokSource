package com.huawei.agconnect.config.impl;

import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.agconnect.config.ConfigReader;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class i implements ConfigReader {
    public final JSONObject a;

    public i(InputStream inputStream, String str) throws JSONException {
        this.a = a(inputStream);
        a(str);
    }

    private JSONObject a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                return new JSONObject(Utils.toString(inputStream, "UTF-8"));
            } catch (IOException | JSONException unused) {
            }
        }
        return new JSONObject();
    }

    private void a(String str) throws JSONException {
        try {
            JSONObject jSONObjectB = b(str);
            if (jSONObjectB == null) {
                return;
            }
            String string = getString("/configuration_version", "");
            BigDecimal bigDecimal = new BigDecimal("0.0");
            try {
                bigDecimal = BigDecimal.valueOf(Double.parseDouble(string));
            } catch (NumberFormatException unused) {
            }
            if (bigDecimal.compareTo(new BigDecimal("2.0")) == 0) {
                JSONObjectProtectorUtils.getJSONObject(this.a, "client").put(Constants.APP_ID, JSONObjectProtectorUtils.getString(jSONObjectB, Constants.APP_ID));
                return;
            }
            if (bigDecimal.compareTo(new BigDecimal(UPnP.VERSION)) >= 0) {
                Iterator<String> itKeys = jSONObjectB.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!Constants.PACKAGE_NAME.equals(next)) {
                        a(next, jSONObjectB.get(next), this.a);
                    }
                }
            }
        } catch (JSONException unused2) {
        }
    }

    private void a(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (str == null || obj == null || jSONObject == null) {
            return;
        }
        if (!(obj instanceof JSONObject)) {
            jSONObject.put(str, obj);
            return;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            a(next, jSONObject2.get(next), JSONObjectProtectorUtils.getJSONObject(jSONObject, str));
        }
    }

    private JSONObject b(String str) {
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(this.a, "appInfos");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            if (JSONObjectProtectorUtils.getString(jSONObject, Constants.PACKAGE_NAME).equals(str)) {
                return jSONObject;
            }
        }
        return null;
    }

    @Override // com.huawei.agconnect.config.ConfigReader
    public String getString(String str, String str2) {
        if (str.endsWith("/")) {
            return str2;
        }
        String[] strArrSplit = str.split("/");
        try {
            JSONObject jSONObject = this.a;
            for (int i = 1; i < strArrSplit.length; i++) {
                if (i == strArrSplit.length - 1) {
                    return jSONObject.get(strArrSplit[i]).toString();
                }
                jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject, strArrSplit[i]);
            }
        } catch (JSONException unused) {
        }
        return str2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputStreamReader{config=");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.a).hashCode());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
