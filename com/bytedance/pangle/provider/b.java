package com.bytedance.pangle.provider;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    public static String a(String str, String str2, Uri uri) {
        String string;
        if (str2 == null || TextUtils.isEmpty(str2)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("process_name", str);
            jSONObject.put("plugin_pkg_name", str2);
            if (uri != null) {
                string = uri.toString();
            } else {
                string = "";
            }
            jSONObject.put("uri", string);
        } catch (Throwable unused) {
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
