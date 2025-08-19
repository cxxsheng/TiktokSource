package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DefaultShareInfoObj {
    public String channel;
    public String description;
    public final long hostid;
    public String query;
    public String session;
    public String templateid;
    public String title;
    public String uri;

    public final String paramErrMsg() {
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("host_id", this.hostid);
        String str = this.session;
        if (str != null) {
            jSONObject.put("session", str);
        }
        String str2 = this.title;
        if (str2 != null) {
            jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        }
        String str3 = this.description;
        if (str3 != null) {
            jSONObject.put(MiPushMessage.KEY_DESC, str3);
        }
        String str4 = this.uri;
        if (str4 != null) {
            jSONObject.put("uri", str4);
        }
        String str5 = this.query;
        if (str5 != null) {
            jSONObject.put("query", str5);
        }
        String str6 = this.channel;
        if (str6 != null) {
            jSONObject.put("channel", str6);
        }
        String str7 = this.templateid;
        if (str7 != null) {
            jSONObject.put("template_id", str7);
        }
        return jSONObject;
    }

    public DefaultShareInfoObj(long j) {
        this.hostid = j;
    }
}
