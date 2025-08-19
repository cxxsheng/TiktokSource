package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxElement implements Serializable {

    @SerializedName("bottom_margin")
    public final Integer bottomMargin;

    @SerializedName("config")
    public final ConfigModel config;

    @SerializedName("height")
    public final ComponentSize height;

    @SerializedName("left_margin")
    public final Integer leftMargin;

    @SerializedName("location")
    public final Map<String, Object> location;

    @SerializedName("lynx_id")
    public final String lynxId;

    @SerializedName("mega_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String megaData;

    @SerializedName("query_data")
    public final Map<String, Object> queryData;

    @SerializedName("right_margin")
    public final Integer rightMargin;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("top_margin")
    public final Integer topMargin;

    @SerializedName("width")
    public final ComponentSize width;

    public final LynxElement copy(String str, String str2, Map<String, ? extends Object> map, ComponentSize componentSize, ComponentSize componentSize2, String str3, Integer num, Integer num2, Integer num3, Map<String, ? extends Object> map2, Integer num4, ConfigModel configModel) {
        return new LynxElement(str, str2, map, componentSize, componentSize2, str3, num, num2, num3, map2, num4, configModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxElement)) {
            return false;
        }
        LynxElement lynxElement = (LynxElement) obj;
        return Intrinsics.areEqual(this.schema, lynxElement.schema) && Intrinsics.areEqual(this.megaData, lynxElement.megaData) && Intrinsics.areEqual(this.queryData, lynxElement.queryData) && Intrinsics.areEqual(this.width, lynxElement.width) && Intrinsics.areEqual(this.height, lynxElement.height) && Intrinsics.areEqual(this.lynxId, lynxElement.lynxId) && Intrinsics.areEqual(this.bottomMargin, lynxElement.bottomMargin) && Intrinsics.areEqual(this.leftMargin, lynxElement.leftMargin) && Intrinsics.areEqual(this.rightMargin, lynxElement.rightMargin) && Intrinsics.areEqual(this.location, lynxElement.location) && Intrinsics.areEqual(this.topMargin, lynxElement.topMargin) && Intrinsics.areEqual(this.config, lynxElement.config);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.megaData;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.queryData;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        ComponentSize componentSize = this.width;
        int iHashCode4 = (iHashCode3 + (componentSize == null ? 0 : componentSize.hashCode())) * 31;
        ComponentSize componentSize2 = this.height;
        int iHashCode5 = (iHashCode4 + (componentSize2 == null ? 0 : componentSize2.hashCode())) * 31;
        String str3 = this.lynxId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.bottomMargin;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.leftMargin;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rightMargin;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Map<String, Object> map2 = this.location;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num4 = this.topMargin;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        ConfigModel configModel = this.config;
        return iHashCode11 + (configModel != null ? configModel.hashCode() : 0);
    }

    public String toString() {
        return "LynxElement(schema=" + this.schema + ", megaData=" + this.megaData + ", queryData=" + this.queryData + ", width=" + this.width + ", height=" + this.height + ", lynxId=" + this.lynxId + ", bottomMargin=" + this.bottomMargin + ", leftMargin=" + this.leftMargin + ", rightMargin=" + this.rightMargin + ", location=" + this.location + ", topMargin=" + this.topMargin + ", config=" + this.config + ')';
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public final ConfigModel getConfig() {
        return this.config;
    }

    public final ComponentSize getHeight() {
        return this.height;
    }

    public final Integer getLeftMargin() {
        return this.leftMargin;
    }

    public final Map<String, Object> getLocation() {
        return this.location;
    }

    public final String getLynxId() {
        return this.lynxId;
    }

    public final String getMegaData() {
        return this.megaData;
    }

    public final Map<String, Object> getQueryData() {
        return this.queryData;
    }

    public final Integer getRightMargin() {
        return this.rightMargin;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    public final ComponentSize getWidth() {
        return this.width;
    }

    public LynxElement() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public LynxElement(String str, String str2, Map<String, ? extends Object> map, ComponentSize componentSize, ComponentSize componentSize2, String str3, Integer num, Integer num2, Integer num3, Map<String, ? extends Object> map2, Integer num4, ConfigModel configModel) {
        this.schema = str;
        this.megaData = str2;
        this.queryData = map;
        this.width = componentSize;
        this.height = componentSize2;
        this.lynxId = str3;
        this.bottomMargin = num;
        this.leftMargin = num2;
        this.rightMargin = num3;
        this.location = map2;
        this.topMargin = num4;
        this.config = configModel;
    }
}
