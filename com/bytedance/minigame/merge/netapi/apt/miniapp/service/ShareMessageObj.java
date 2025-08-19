package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShareMessageObj {
    public String channel;
    public String description;
    public final long hostid;
    public String query;
    public String queryAnchorname;
    public Integer queryContentscenario;
    public Integer queryMountscenario;
    public String secuid;
    public String session;
    public String sharechannel;
    public JSONObject shareextra;
    public String templateid;
    public String title;
    public String uid;
    public String uri;
    public boolean useDynamicShare;
    public Boolean useGenImg;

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
        String str6 = this.sharechannel;
        if (str6 != null) {
            jSONObject.put("share_channel", str6);
        }
        String str7 = this.channel;
        if (str7 != null) {
            jSONObject.put("channel", str7);
        }
        String str8 = this.templateid;
        if (str8 != null) {
            jSONObject.put("template_id", str8);
        }
        String str9 = this.uid;
        if (str9 != null) {
            jSONObject.put("uid", str9);
        }
        String str10 = this.secuid;
        if (str10 != null) {
            jSONObject.put("sec_uid", str10);
        }
        JSONObject jSONObject2 = this.shareextra;
        if (jSONObject2 != null) {
            jSONObject.put("share_extra", jSONObject2);
        }
        Integer num = this.queryMountscenario;
        if (num != null) {
            jSONObject.put("mount_scenario", num.intValue());
        }
        Integer num2 = this.queryContentscenario;
        if (num2 != null) {
            jSONObject.put("content_scenario", num2.intValue());
        }
        String str11 = this.queryAnchorname;
        if (str11 != null) {
            jSONObject.put("anchor_name", str11);
        }
        jSONObject.put("use_dynamic_share", this.useDynamicShare);
        Boolean bool = this.useGenImg;
        if (bool != null) {
            jSONObject.put("use_gen_img", bool.booleanValue());
        }
        return jSONObject;
    }

    public ShareMessageObj(long j) {
        this.hostid = j;
    }
}
