package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public class PoiOptionStruct implements Serializable {
    public boolean isDefault;
    public boolean isSelected;

    @SerializedName("log_value")
    public String logValue;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String name;

    @SerializedName("show_dot")
    public long showDot;
    public int type;

    @SerializedName("value")
    public String value;

    @SerializedName("img_unselected_url")
    public String imgUnselectedUrl = "";

    @SerializedName("img_dark_unselected_url")
    public String imgDarkUnselectedUrl = "";

    @SerializedName("img_selected_url")
    public String imgSelectedUrl = "";

    public String getName() {
        return this.name;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean canShowDot() {
        if (this.showDot > 0 && System.currentTimeMillis() / 1000 < this.showDot) {
            return true;
        }
        return false;
    }

    public PoiOptionStruct copySelf() {
        PoiOptionStruct poiOptionStruct = new PoiOptionStruct();
        poiOptionStruct.value = this.value;
        poiOptionStruct.name = this.name;
        poiOptionStruct.showDot = this.showDot;
        poiOptionStruct.isDefault = this.isDefault;
        poiOptionStruct.isSelected = this.isSelected;
        poiOptionStruct.logValue = this.logValue;
        return poiOptionStruct;
    }

    public PoiOptionStruct setDefault(boolean z) {
        this.isDefault = z;
        return this;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }
}
