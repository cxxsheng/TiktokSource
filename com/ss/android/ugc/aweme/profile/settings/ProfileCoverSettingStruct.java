package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileCoverSettingStruct implements Serializable {

    @SerializedName("dark_frame_color")
    public String darkBackboneColor;

    @SerializedName("dark_bg_color")
    public String darkBgColor;

    @SerializedName("dark_cover_color")
    public String darkCoverColor;

    @SerializedName("dark_cover_url")
    public UrlModel darkCoverUrl;

    @SerializedName("default_cover_color")
    public String defaultCoverColor;

    @SerializedName("light_bg_color")
    public String lightBgColor;

    @SerializedName("light_frame_color")
    public String whiteBackboneColor;

    @SerializedName("white_cover_color")
    public String whiteCoverColor;

    @SerializedName("white_cover_url")
    public UrlModel whiteCoverUrl;

    public final ProfileCoverSettingStruct copy(UrlModel urlModel, UrlModel urlModel2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new ProfileCoverSettingStruct(urlModel, urlModel2, str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileCoverSettingStruct)) {
            return false;
        }
        ProfileCoverSettingStruct profileCoverSettingStruct = (ProfileCoverSettingStruct) obj;
        return Intrinsics.areEqual(this.darkCoverUrl, profileCoverSettingStruct.darkCoverUrl) && Intrinsics.areEqual(this.whiteCoverUrl, profileCoverSettingStruct.whiteCoverUrl) && Intrinsics.areEqual(this.darkCoverColor, profileCoverSettingStruct.darkCoverColor) && Intrinsics.areEqual(this.whiteCoverColor, profileCoverSettingStruct.whiteCoverColor) && Intrinsics.areEqual(this.defaultCoverColor, profileCoverSettingStruct.defaultCoverColor) && Intrinsics.areEqual(this.darkBackboneColor, profileCoverSettingStruct.darkBackboneColor) && Intrinsics.areEqual(this.whiteBackboneColor, profileCoverSettingStruct.whiteBackboneColor) && Intrinsics.areEqual(this.lightBgColor, profileCoverSettingStruct.lightBgColor) && Intrinsics.areEqual(this.darkBgColor, profileCoverSettingStruct.darkBgColor);
    }

    public int hashCode() {
        UrlModel urlModel = this.darkCoverUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.whiteCoverUrl;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str = this.darkCoverColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.whiteCoverColor;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.defaultCoverColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.darkBackboneColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.whiteBackboneColor;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lightBgColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.darkBgColor;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileCoverSettingStruct(darkCoverUrl=");
        sb.append(this.darkCoverUrl);
        sb.append(", whiteCoverUrl=");
        sb.append(this.whiteCoverUrl);
        sb.append(", darkCoverColor=");
        sb.append(this.darkCoverColor);
        sb.append(", whiteCoverColor=");
        sb.append(this.whiteCoverColor);
        sb.append(", defaultCoverColor=");
        sb.append(this.defaultCoverColor);
        sb.append(", darkBackboneColor=");
        sb.append(this.darkBackboneColor);
        sb.append(", whiteBackboneColor=");
        sb.append(this.whiteBackboneColor);
        sb.append(", lightBgColor=");
        sb.append(this.lightBgColor);
        sb.append(", darkBgColor=");
        sb.append(this.darkBgColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDarkBackboneColor() {
        return this.darkBackboneColor;
    }

    public final String getDarkBgColor() {
        return this.darkBgColor;
    }

    public final String getDarkCoverColor() {
        return this.darkCoverColor;
    }

    public final UrlModel getDarkCoverUrl() {
        return this.darkCoverUrl;
    }

    public final String getDefaultCoverColor() {
        return this.defaultCoverColor;
    }

    public final String getLightBgColor() {
        return this.lightBgColor;
    }

    public final String getWhiteBackboneColor() {
        return this.whiteBackboneColor;
    }

    public final String getWhiteCoverColor() {
        return this.whiteCoverColor;
    }

    public final UrlModel getWhiteCoverUrl() {
        return this.whiteCoverUrl;
    }

    public ProfileCoverSettingStruct() {
        this(null, null, "#FF263850", "#FF717180", "#FF333333", "#FF000000", "#FFE2E2E2", "#FFCFDDE6", "##FF252840");
    }

    public final void setDarkBackboneColor(String str) {
        this.darkBackboneColor = str;
    }

    public final void setDarkBgColor(String str) {
        this.darkBgColor = str;
    }

    public final void setDarkCoverColor(String str) {
        this.darkCoverColor = str;
    }

    public final void setDarkCoverUrl(UrlModel urlModel) {
        this.darkCoverUrl = urlModel;
    }

    public final void setDefaultCoverColor(String str) {
        this.defaultCoverColor = str;
    }

    public final void setLightBgColor(String str) {
        this.lightBgColor = str;
    }

    public final void setWhiteBackboneColor(String str) {
        this.whiteBackboneColor = str;
    }

    public final void setWhiteCoverColor(String str) {
        this.whiteCoverColor = str;
    }

    public final void setWhiteCoverUrl(UrlModel urlModel) {
        this.whiteCoverUrl = urlModel;
    }

    public ProfileCoverSettingStruct(UrlModel urlModel, UrlModel urlModel2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.darkCoverUrl = urlModel;
        this.whiteCoverUrl = urlModel2;
        this.darkCoverColor = str;
        this.whiteCoverColor = str2;
        this.defaultCoverColor = str3;
        this.darkBackboneColor = str4;
        this.whiteBackboneColor = str5;
        this.lightBgColor = str6;
        this.darkBgColor = str7;
    }
}
