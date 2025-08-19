package com.huawei.hms.kit.awareness.internal.hmscore;

import com.GlobalProxyLancet;
import com.huawei.hms.kit.awareness.b.a.c;
import com.huawei.hms.kit.awareness.quickapp.SubAppInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AwarenessInBean {
    public static final String VERSION_NAME = "versionName";
    public JSONObject mInBeanJson = new JSONObject();

    public void setInBeanJsonString(SubAppInfo subAppInfo) throws JSONException {
        try {
            this.mInBeanJson.put("subAppId", subAppInfo.getSubAppId());
            this.mInBeanJson.put("subAppPackageName", subAppInfo.getSubAppPackageName());
            this.mInBeanJson.put("urls", subAppInfo.getUrls());
            this.mInBeanJson.put(VERSION_NAME, "3.4.0.302");
        } catch (JSONException unused) {
            c.d("AwarenessInBean", "json convert failed", new Object[0]);
        }
    }

    public String toJsonString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mInBeanJson);
        return com.huawei.hms.kit.awareness.barrier.internal.f.c.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString) ? "{}" : strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
