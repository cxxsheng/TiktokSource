package com.huawei.hms.kit.awareness.donate.message;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.huawei.hms.kit.awareness.b.a.c;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class Session {
    public static long lastMessageId = 1;
    public String deviceCategory;
    public String deviceModel;
    public String deviceName;
    public boolean isAgreePrivacy;
    public String messageId;
    public String messageName;
    public String messageVersion;
    public String packageName;

    public String getDeviceCategory() {
        return this.deviceCategory;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getMessageName() {
        return this.messageName;
    }

    public String getMessageVersion() {
        return this.messageVersion;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setAgreePrivacy(boolean z) {
        this.isAgreePrivacy = z;
    }

    public void setDeviceCategory(String str) {
        this.deviceCategory = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageName(String str) {
        this.messageName = str;
    }

    public void setMessageVersion(String str) {
        this.messageVersion = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toJsonString() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("messageName", this.messageName).put(MiPushMessage.KEY_MESSAGE_ID, this.messageId).put("messageVersion", this.messageVersion).put("deviceModel", this.deviceModel).put("deviceCategory", this.deviceCategory).put("deviceName", this.deviceName).put("packageName", this.packageName).put("sourceType", ProfileManager.VERSION).put("isAgreePrivacy", this.isAgreePrivacy));
        } catch (JSONException unused) {
            c.d("Session", "Invalid session", new Object[0]);
            return "";
        }
    }
}
