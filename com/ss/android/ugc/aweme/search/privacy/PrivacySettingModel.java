package com.ss.android.ugc.aweme.search.privacy;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class PrivacySettingModel implements Serializable {

    @SerializedName("setting_type")
    public int settingType;

    @SerializedName("setting_value")
    public String settingValue = "";

    public final int getSettingType() {
        return this.settingType;
    }

    public final String getSettingValue() {
        return this.settingValue;
    }

    public final void setSettingType(int i) {
        this.settingType = i;
    }

    public final void setSettingValue(String str) {
        this.settingValue = str;
    }
}
