package com.bytedance.bdlocation.entity.region;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class RegionBean {
    public String asciName;
    public String code;
    public String errorCode;
    public long expireTime;
    public long geoNameID;
    public String name;
    public int source;

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.errorCode) || TextUtils.isEmpty(this.code) || this.expireTime <= 0 || System.currentTimeMillis() > this.expireTime) {
            return false;
        }
        return true;
    }

    public String parseToJsonString() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Code", this.code);
            jSONObject.put("GeoNameID", this.geoNameID);
            jSONObject.put("ASCIName", this.asciName);
            jSONObject.put("Name", this.name);
            jSONObject.put("expire_time", this.expireTime);
            jSONObject.put("source", this.source);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ent1.region.RegionBean", "parseToJsonString", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RegionBean{code='");
        sb.append(this.code);
        sb.append('\'');
        sb.append(", geoNameID=");
        sb.append(this.geoNameID);
        sb.append(", asciName='");
        sb.append(this.asciName);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", expireTime=");
        sb.append(this.expireTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static RegionBean buildFromErrorCode(String str) {
        RegionBean regionBean = new RegionBean();
        regionBean.errorCode = str;
        return regionBean;
    }

    public static RegionBean buildFromLocal(String str) {
        RegionBean regionBean = new RegionBean();
        regionBean.source = 2;
        regionBean.code = str;
        regionBean.expireTime = System.currentTimeMillis() + 21600000;
        return regionBean;
    }

    public static RegionBean buildFromJsonString(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            RegionBean regionBean = new RegionBean();
            regionBean.code = JsonUtil.safeOptString(jSONObject, "Code", null);
            regionBean.geoNameID = JsonUtil.safeOptLong(jSONObject, "GeoNameID", 0L);
            regionBean.asciName = JsonUtil.safeOptString(jSONObject, "ASCIName", null);
            regionBean.name = JsonUtil.safeOptString(jSONObject, "Name", null);
            regionBean.expireTime = JsonUtil.safeOptLong(jSONObject, "expire_time", System.currentTimeMillis() + 21600000);
            regionBean.source = i;
            return regionBean;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ent1.region.RegionBean", "buildFromJsonString", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
