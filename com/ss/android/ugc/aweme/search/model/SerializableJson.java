package com.ss.android.ugc.aweme.search.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SerializableJson implements Serializable {
    public transient JSONObject a;
    public String data;

    public final String getData() {
        String str = this.data;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = this.a;
        if (jSONObject != null) {
            return String.valueOf(jSONObject);
        }
        return null;
    }

    public final JSONObject getJSONObject() {
        JSONObject jSONObject;
        if (this.data == null) {
            return this.a;
        }
        try {
            jSONObject = new JSONObject(this.data);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.ser34", "gjsonob", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        this.a = jSONObject;
        this.data = null;
        return jSONObject;
    }

    public SerializableJson(String str) {
        this.data = str;
    }
}
