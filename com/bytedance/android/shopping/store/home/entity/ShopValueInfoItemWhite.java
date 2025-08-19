package com.bytedance.android.shopping.store.home.entity;

import X.C600020NYn;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopValueInfoItemWhite implements Serializable {
    public static final C600020NYn Companion = new Object() { // from class: X.0NYn
    };
    public static final long serialVersionUID = 3;

    @SerializedName("click_event_name")
    public String clickEventName;

    @SerializedName("desc")
    public String desc;

    @SerializedName("desc_right_icon")
    public ECUrlModel descRightIcon;

    @SerializedName("desc_text_color")
    public String descTextColor;

    @SerializedName("common_event_params")
    public Map<String, String> eventParams;

    @SerializedName("icon")
    public ECUrlModel icon;

    @SerializedName("item_type")
    public Integer itemType;

    @SerializedName("show_event_name")
    public String showEventName;

    @SerializedName("url")
    public String url;

    @SerializedName("value_text")
    public String valueText;

    @SerializedName("value_text_color")
    public String valueTextColor;

    public final ShopValueInfoItemWhite copy(Integer num, String str, String str2, String str3, String str4, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, String str5, String str6, String str7, Map<String, String> map) {
        return new ShopValueInfoItemWhite(num, str, str2, str3, str4, eCUrlModel, eCUrlModel2, str5, str6, str7, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopValueInfoItemWhite)) {
            return false;
        }
        ShopValueInfoItemWhite shopValueInfoItemWhite = (ShopValueInfoItemWhite) obj;
        return Intrinsics.areEqual(this.itemType, shopValueInfoItemWhite.itemType) && Intrinsics.areEqual(this.valueText, shopValueInfoItemWhite.valueText) && Intrinsics.areEqual(this.valueTextColor, shopValueInfoItemWhite.valueTextColor) && Intrinsics.areEqual(this.desc, shopValueInfoItemWhite.desc) && Intrinsics.areEqual(this.descTextColor, shopValueInfoItemWhite.descTextColor) && Intrinsics.areEqual(this.descRightIcon, shopValueInfoItemWhite.descRightIcon) && Intrinsics.areEqual(this.icon, shopValueInfoItemWhite.icon) && Intrinsics.areEqual(this.url, shopValueInfoItemWhite.url) && Intrinsics.areEqual(this.showEventName, shopValueInfoItemWhite.showEventName) && Intrinsics.areEqual(this.clickEventName, shopValueInfoItemWhite.clickEventName) && Intrinsics.areEqual(this.eventParams, shopValueInfoItemWhite.eventParams);
    }

    public int hashCode() {
        Integer num = this.itemType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.valueText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.valueTextColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descTextColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.descRightIcon;
        int iHashCode6 = (iHashCode5 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.icon;
        int iHashCode7 = (iHashCode6 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str5 = this.url;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.showEventName;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.clickEventName;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.eventParams;
        return iHashCode10 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ShopValueInfoItemWhite(itemType=" + this.itemType + ", valueText=" + this.valueText + ", valueTextColor=" + this.valueTextColor + ", desc=" + this.desc + ", descTextColor=" + this.descTextColor + ", descRightIcon=" + this.descRightIcon + ", icon=" + this.icon + ", url=" + this.url + ", showEventName=" + this.showEventName + ", clickEventName=" + this.clickEventName + ", eventParams=" + this.eventParams + ')';
    }

    public final String getClickEventName() {
        return this.clickEventName;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final ECUrlModel getDescRightIcon() {
        return this.descRightIcon;
    }

    public final String getDescTextColor() {
        return this.descTextColor;
    }

    public final Map<String, String> getEventParams() {
        return this.eventParams;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final Integer getItemType() {
        return this.itemType;
    }

    public final String getShowEventName() {
        return this.showEventName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getValueText() {
        return this.valueText;
    }

    public final String getValueTextColor() {
        return this.valueTextColor;
    }

    public ShopValueInfoItemWhite() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setClickEventName(String str) {
        this.clickEventName = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDescRightIcon(ECUrlModel eCUrlModel) {
        this.descRightIcon = eCUrlModel;
    }

    public final void setDescTextColor(String str) {
        this.descTextColor = str;
    }

    public final void setEventParams(Map<String, String> map) {
        this.eventParams = map;
    }

    public final void setIcon(ECUrlModel eCUrlModel) {
        this.icon = eCUrlModel;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }

    public final void setShowEventName(String str) {
        this.showEventName = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setValueText(String str) {
        this.valueText = str;
    }

    public final void setValueTextColor(String str) {
        this.valueTextColor = str;
    }

    public ShopValueInfoItemWhite(Integer num, String str, String str2, String str3, String str4, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, String str5, String str6, String str7, Map<String, String> map) {
        this.itemType = num;
        this.valueText = str;
        this.valueTextColor = str2;
        this.desc = str3;
        this.descTextColor = str4;
        this.descRightIcon = eCUrlModel;
        this.icon = eCUrlModel2;
        this.url = str5;
        this.showEventName = str6;
        this.clickEventName = str7;
        this.eventParams = map;
    }
}
