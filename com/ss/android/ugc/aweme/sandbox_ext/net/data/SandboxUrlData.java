package com.ss.android.ugc.aweme.sandbox_ext.net.data;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SandboxUrlData implements Serializable {

    @SerializedName("URLForAndroid")
    public String urlForAndroid;

    @SerializedName("URLForiOS")
    public String urlForIOS;

    @SerializedName("Version")
    public String version;

    public String getUrlForAndroid() {
        return this.urlForAndroid;
    }

    public String getUrlForIOS() {
        return this.urlForIOS;
    }

    public String getVersion() {
        return this.version;
    }

    public JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url_for_android", this.urlForAndroid);
            jSONObject.put("url_for_ios", this.urlForIOS);
            jSONObject.put("version", this.version);
            jSONObject.put("update_time", System.currentTimeMillis());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san1.ne.dat.san3", "tjsonob", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SandboxUrlData", "", e);
            return jSONObject;
        }
    }

    public void setUrlForAndroid(String str) {
        this.urlForAndroid = str;
    }

    public void setUrlForIOS(String str) {
        this.urlForIOS = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
