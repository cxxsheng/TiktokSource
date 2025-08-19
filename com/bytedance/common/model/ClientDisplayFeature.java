package com.bytedance.common.model;

import com.bytedance.common.push.BaseJson;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ClientDisplayFeature extends BaseJson {
    public JSONObject extraParams;
    public String fontScale;
    public Boolean isDarkMode;
    public Boolean isFontFollowSystem;
    public Boolean isLargeMode;

    public JSONObject getExtraParams() {
        return this.extraParams;
    }

    public String getFontScale() {
        return this.fontScale;
    }

    public Boolean isDarkMode() {
        return this.isDarkMode;
    }

    public Boolean isFontFollowSystem() {
        return this.isFontFollowSystem;
    }

    public Boolean isLargeMode() {
        return this.isLargeMode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ClientDisplayFeature() {
        Boolean bool = Boolean.FALSE;
        this("", bool, bool, bool);
    }

    public void setDarkMode(Boolean bool) {
        this.isDarkMode = bool;
    }

    public void setExtraParams(JSONObject jSONObject) {
        this.extraParams = jSONObject;
    }

    public void setFontFollowSystem(Boolean bool) {
        this.isFontFollowSystem = bool;
    }

    public void setFontScale(String str) {
        this.fontScale = str;
    }

    public void setLargeMode(Boolean bool) {
        this.isLargeMode = bool;
    }

    public ClientDisplayFeature(String str, Boolean bool, Boolean bool2, Boolean bool3) {
        this(str, bool, bool2, bool3, new JSONObject());
    }

    public ClientDisplayFeature(String str, Boolean bool, Boolean bool2, Boolean bool3, JSONObject jSONObject) {
        this.fontScale = str;
        this.isFontFollowSystem = bool;
        this.isLargeMode = bool2;
        this.isDarkMode = bool3;
        this.extraParams = jSONObject;
    }
}
