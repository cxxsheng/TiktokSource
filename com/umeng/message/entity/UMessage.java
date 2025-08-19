package com.umeng.message.entity;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UMessage {
    public String activity;
    public String after_open;
    public String bar_image;
    public int builder_id;
    public String custom;
    public String display_type;
    public String expand_image;
    public Map<String, String> extra;
    public String icon;
    public String img;
    public String largeIcon;
    public String msg_id;
    public boolean play_lights;
    public boolean play_sound;
    public boolean play_vibrate;
    public final JSONObject rawJson;
    public String recall;
    public boolean screen_on;
    public String sound;
    public String text;
    public String ticker;
    public String title;
    public String url;

    public JSONObject getRaw() {
        return this.rawJson;
    }

    public UMessage(JSONObject jSONObject) {
        this.rawJson = jSONObject;
        this.msg_id = jSONObject.optString("msg_id");
        this.display_type = jSONObject.optString("display_type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("body");
        if (jSONObjectOptJSONObject != null) {
            this.ticker = jSONObjectOptJSONObject.optString("ticker");
            this.title = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
            this.text = jSONObjectOptJSONObject.optString("text");
            this.play_vibrate = jSONObjectOptJSONObject.optBoolean("play_vibrate", true);
            this.play_lights = jSONObjectOptJSONObject.optBoolean("play_lights", true);
            this.play_sound = jSONObjectOptJSONObject.optBoolean("play_sound", true);
            this.screen_on = jSONObjectOptJSONObject.optBoolean("screen_on", false);
            this.url = jSONObjectOptJSONObject.optString("url");
            this.img = jSONObjectOptJSONObject.optString("img");
            this.sound = jSONObjectOptJSONObject.optString("sound");
            this.icon = jSONObjectOptJSONObject.optString("icon");
            this.after_open = jSONObjectOptJSONObject.optString("after_open");
            this.largeIcon = jSONObjectOptJSONObject.optString("largeIcon");
            this.activity = jSONObjectOptJSONObject.optString("activity");
            this.custom = jSONObjectOptJSONObject.optString("custom");
            this.recall = jSONObjectOptJSONObject.optString("recall");
            this.bar_image = jSONObjectOptJSONObject.optString("bar_image");
            this.expand_image = jSONObjectOptJSONObject.optString("expand_image");
            this.builder_id = jSONObjectOptJSONObject.optInt("builder_id", 0);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject2 != null) {
            this.extra = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.extra.put(next, jSONObjectOptJSONObject2.optString(next));
            }
        }
    }
}
