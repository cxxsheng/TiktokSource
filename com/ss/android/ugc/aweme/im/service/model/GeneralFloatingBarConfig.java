package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GeneralFloatingBarConfig {

    @SerializedName("badge_place")
    public final String badgePlace;

    @SerializedName("bar_icon_dark")
    public final String barIconDark;

    @SerializedName("bar_icon_light")
    public final String barIconLight;

    @SerializedName("bar_mob_event")
    public final Map<String, String> barMobEvent;

    @SerializedName("bar_right_option")
    public final Integer barRightOption;

    @SerializedName("bar_text")
    public final String barText;

    @SerializedName("bar_type")
    public final Integer barType;

    @SerializedName("btn_text")
    public final String btnText;

    @SerializedName("need_user_visibility_check")
    public final boolean doubleCheck;

    @SerializedName("bar_lines_limit")
    public final int lineLimit;

    @SerializedName("schema_prefix")
    public final String schemaPrefix;

    @SerializedName("template_id")
    public final String templateId;

    public final GeneralFloatingBarConfig copy(String templateId, Integer num, String str, String str2, String str3, String str4, String str5, Map<String, String> map, boolean z, int i, String str6, Integer num2) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return new GeneralFloatingBarConfig(templateId, num, str, str2, str3, str4, str5, map, z, i, str6, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralFloatingBarConfig)) {
            return false;
        }
        GeneralFloatingBarConfig generalFloatingBarConfig = (GeneralFloatingBarConfig) obj;
        return Intrinsics.areEqual(this.templateId, generalFloatingBarConfig.templateId) && Intrinsics.areEqual(this.barType, generalFloatingBarConfig.barType) && Intrinsics.areEqual(this.barText, generalFloatingBarConfig.barText) && Intrinsics.areEqual(this.barIconLight, generalFloatingBarConfig.barIconLight) && Intrinsics.areEqual(this.barIconDark, generalFloatingBarConfig.barIconDark) && Intrinsics.areEqual(this.btnText, generalFloatingBarConfig.btnText) && Intrinsics.areEqual(this.schemaPrefix, generalFloatingBarConfig.schemaPrefix) && Intrinsics.areEqual(this.barMobEvent, generalFloatingBarConfig.barMobEvent) && this.doubleCheck == generalFloatingBarConfig.doubleCheck && this.lineLimit == generalFloatingBarConfig.lineLimit && Intrinsics.areEqual(this.badgePlace, generalFloatingBarConfig.badgePlace) && Intrinsics.areEqual(this.barRightOption, generalFloatingBarConfig.barRightOption);
    }

    public int hashCode() {
        int iHashCode = this.templateId.hashCode() * 31;
        Integer num = this.barType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.barText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.barIconLight;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.barIconDark;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.btnText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.schemaPrefix;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, String> map = this.barMobEvent;
        int iHashCode8 = (((((iHashCode7 + (map == null ? 0 : map.hashCode())) * 31) + (this.doubleCheck ? 1231 : 1237)) * 31) + this.lineLimit) * 31;
        String str6 = this.badgePlace;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.barRightOption;
        return iHashCode9 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "GeneralFloatingBarConfig(templateId=" + this.templateId + ", barType=" + this.barType + ", barText=" + this.barText + ", barIconLight=" + this.barIconLight + ", barIconDark=" + this.barIconDark + ", btnText=" + this.btnText + ", schemaPrefix=" + this.schemaPrefix + ", barMobEvent=" + this.barMobEvent + ", doubleCheck=" + this.doubleCheck + ", lineLimit=" + this.lineLimit + ", badgePlace=" + this.badgePlace + ", barRightOption=" + this.barRightOption + ')';
    }

    public final String getBadgePlace() {
        return this.badgePlace;
    }

    public final String getBarIconDark() {
        return this.barIconDark;
    }

    public final String getBarIconLight() {
        return this.barIconLight;
    }

    public final Map<String, String> getBarMobEvent() {
        return this.barMobEvent;
    }

    public final Integer getBarRightOption() {
        return this.barRightOption;
    }

    public final String getBarText() {
        return this.barText;
    }

    public final Integer getBarType() {
        return this.barType;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final boolean getDoubleCheck() {
        return this.doubleCheck;
    }

    public final int getLineLimit() {
        return this.lineLimit;
    }

    public final String getSchemaPrefix() {
        return this.schemaPrefix;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public GeneralFloatingBarConfig() {
        this("", null, null, null, null, null, null, null, false, 1, null, null);
    }

    public GeneralFloatingBarConfig(String templateId, Integer num, String str, String str2, String str3, String str4, String str5, Map<String, String> map, boolean z, int i, String str6, Integer num2) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        this.templateId = templateId;
        this.barType = num;
        this.barText = str;
        this.barIconLight = str2;
        this.barIconDark = str3;
        this.btnText = str4;
        this.schemaPrefix = str5;
        this.barMobEvent = map;
        this.doubleCheck = z;
        this.lineLimit = i;
        this.badgePlace = str6;
        this.barRightOption = num2;
    }
}
