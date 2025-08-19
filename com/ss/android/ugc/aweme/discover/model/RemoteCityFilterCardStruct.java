package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes20.dex */
public final class RemoteCityFilterCardStruct {

    @SerializedName("children_component")
    public List<RemoteCityFilterCardStruct> childrenComponent;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName("city_name")
    public String cityName;

    @SerializedName("condition_field")
    public String conditionField;

    @SerializedName("condition_value")
    public String conditionValue;

    @SerializedName("is_placeholder")
    public Integer isPlaceHolder = 0;
    public boolean isSelected;

    @SerializedName("linked_text")
    public String linkedText;

    @SerializedName("style_config")
    public RemoteCityStyleConfig styleConfig;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public String type;

    public final List<RemoteCityFilterCardStruct> getChildrenComponent() {
        return this.childrenComponent;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final String getConditionField() {
        return this.conditionField;
    }

    public final String getConditionValue() {
        return this.conditionValue;
    }

    public final String getLinkedText() {
        return this.linkedText;
    }

    public final RemoteCityStyleConfig getStyleConfig() {
        return this.styleConfig;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public final Integer isPlaceHolder() {
        return this.isPlaceHolder;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }
}
