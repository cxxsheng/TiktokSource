package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public class PoiOptionStruct implements Serializable {

    @SerializedName("code")
    public long code;
    public boolean isDefault;
    public boolean isSelected;

    @SerializedName("name")
    public String name;
    public int type;

    public long getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setCode(long j) {
        this.code = j;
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

    public void setType(int i) {
        this.type = i;
    }
}
