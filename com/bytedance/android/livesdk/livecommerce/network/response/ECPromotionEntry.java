package com.bytedance.android.livesdk.livecommerce.network.response;

import X.C084G;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionEntry implements Serializable {

    @SerializedName("business_params")
    public final Map<String, String> businessParams;

    @SerializedName("color")
    public final String color;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("icon_radius")
    public final int iconRadius;

    @SerializedName("icon_size")
    public final C084G iconSize;

    @SerializedName("schema_params_type")
    public final String schemaParamsType;

    @SerializedName("show_disclaimer")
    public final Boolean showDisclaimer;

    @SerializedName("show_small_window")
    public final Boolean showSmallWindow;

    @SerializedName("sub_entries")
    public final List<ECPromotionEntry> subEntries;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("track_name")
    public final String trackName;

    @SerializedName("track_params")
    public final Map<String, String> trackParams;

    @SerializedName("type")
    public final int type;

    @SerializedName("url")
    public final String url;

    public final ECPromotionEntry copy(int i, String str, String str2, int i2, String str3, C084G c084g, List<ECPromotionEntry> list, String str4, Map<String, String> map, Map<String, String> map2, Boolean bool, Boolean bool2, String str5, String str6) {
        return new ECPromotionEntry(i, str, str2, i2, str3, c084g, list, str4, map, map2, bool, bool2, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionEntry)) {
            return false;
        }
        ECPromotionEntry eCPromotionEntry = (ECPromotionEntry) obj;
        return this.type == eCPromotionEntry.type && Intrinsics.areEqual(this.title, eCPromotionEntry.title) && Intrinsics.areEqual(this.icon, eCPromotionEntry.icon) && this.iconRadius == eCPromotionEntry.iconRadius && Intrinsics.areEqual(this.url, eCPromotionEntry.url) && Intrinsics.areEqual(this.iconSize, eCPromotionEntry.iconSize) && Intrinsics.areEqual(this.subEntries, eCPromotionEntry.subEntries) && Intrinsics.areEqual(this.trackName, eCPromotionEntry.trackName) && Intrinsics.areEqual(this.trackParams, eCPromotionEntry.trackParams) && Intrinsics.areEqual(this.businessParams, eCPromotionEntry.businessParams) && Intrinsics.areEqual(this.showSmallWindow, eCPromotionEntry.showSmallWindow) && Intrinsics.areEqual(this.showDisclaimer, eCPromotionEntry.showDisclaimer) && Intrinsics.areEqual(this.color, eCPromotionEntry.color) && Intrinsics.areEqual(this.schemaParamsType, eCPromotionEntry.schemaParamsType);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.title;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.iconRadius) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C084G c084g = this.iconSize;
        int iHashCode4 = (iHashCode3 + (c084g == null ? 0 : c084g.hashCode())) * 31;
        List<ECPromotionEntry> list = this.subEntries;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.trackName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.trackParams;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.businessParams;
        int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Boolean bool = this.showSmallWindow;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.showDisclaimer;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.color;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.schemaParamsType;
        return iHashCode11 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ECPromotionEntry(type=" + this.type + ", title=" + this.title + ", icon=" + this.icon + ", iconRadius=" + this.iconRadius + ", url=" + this.url + ", iconSize=" + this.iconSize + ", subEntries=" + this.subEntries + ", trackName=" + this.trackName + ", trackParams=" + this.trackParams + ", businessParams=" + this.businessParams + ", showSmallWindow=" + this.showSmallWindow + ", showDisclaimer=" + this.showDisclaimer + ", color=" + this.color + ", schemaParamsType=" + this.schemaParamsType + ')';
    }

    public final Map<String, String> getBusinessParams() {
        return this.businessParams;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getIconRadius() {
        return this.iconRadius;
    }

    public final C084G getIconSize() {
        return this.iconSize;
    }

    public final String getSchemaParamsType() {
        return this.schemaParamsType;
    }

    public final Boolean getShowDisclaimer() {
        return this.showDisclaimer;
    }

    public final Boolean getShowSmallWindow() {
        return this.showSmallWindow;
    }

    public final List<ECPromotionEntry> getSubEntries() {
        return this.subEntries;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackName() {
        return this.trackName;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public ECPromotionEntry(int i, String str, String str2, int i2, String str3, C084G c084g, List<ECPromotionEntry> list, String str4, Map<String, String> map, Map<String, String> map2, Boolean bool, Boolean bool2, String str5, String str6) {
        this.type = i;
        this.title = str;
        this.icon = str2;
        this.iconRadius = i2;
        this.url = str3;
        this.iconSize = c084g;
        this.subEntries = list;
        this.trackName = str4;
        this.trackParams = map;
        this.businessParams = map2;
        this.showSmallWindow = bool;
        this.showDisclaimer = bool2;
        this.color = str5;
        this.schemaParamsType = str6;
    }
}
