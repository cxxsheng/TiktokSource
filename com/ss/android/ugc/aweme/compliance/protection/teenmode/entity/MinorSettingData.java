package com.ss.android.ugc.aweme.compliance.protection.teenmode.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public class MinorSettingData {

    @SerializedName("event_type")
    public int eventType;

    @SerializedName("event_value")
    public String eventValue;

    @SerializedName("password")
    public String password;

    public int getEventType() {
        return this.eventType;
    }

    public String getEventValue() {
        return this.eventValue;
    }

    public String getPassword() {
        return this.password;
    }

    public void setEventType(int i) {
        this.eventType = i;
    }

    public void setEventValue(String str) {
        this.eventValue = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }
}
