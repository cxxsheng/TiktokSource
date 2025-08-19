package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ShowIdentifyAuthInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ShowIdentifyAuthInfo> CREATOR = new C445510HSg(ShowIdentifyAuthInfo.class);

    @SerializedName("accessibility_text")
    public final String accessibilityText;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("tracker_params")
    public final String mobInfo;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("action")
    public final String url;

    public final ShowIdentifyAuthInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new ShowIdentifyAuthInfo(str, str2, str3, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowIdentifyAuthInfo)) {
            return false;
        }
        ShowIdentifyAuthInfo showIdentifyAuthInfo = (ShowIdentifyAuthInfo) obj;
        return Intrinsics.areEqual(this.text, showIdentifyAuthInfo.text) && Intrinsics.areEqual(this.textColor, showIdentifyAuthInfo.textColor) && Intrinsics.areEqual(this.url, showIdentifyAuthInfo.url) && Intrinsics.areEqual(this.mobInfo, showIdentifyAuthInfo.mobInfo) && Intrinsics.areEqual(this.iconUrl, showIdentifyAuthInfo.iconUrl) && Intrinsics.areEqual(this.accessibilityText, showIdentifyAuthInfo.accessibilityText);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobInfo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.iconUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accessibilityText;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowIdentifyAuthInfo(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", mobInfo=");
        sb.append(this.mobInfo);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", accessibilityText=");
        sb.append(this.accessibilityText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeString(this.url);
        parcel.writeString(this.mobInfo);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.accessibilityText);
    }

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getMobInfo() {
        return this.mobInfo;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getUrl() {
        return this.url;
    }

    public ShowIdentifyAuthInfo() {
        this("", "", "", "", "", "");
    }

    public ShowIdentifyAuthInfo(Parcel parcel) {
        this("", "", "", "", "", "");
        this.text = parcel.readString();
        this.textColor = parcel.readString();
        this.url = parcel.readString();
        this.mobInfo = parcel.readString();
        this.iconUrl = parcel.readString();
        this.accessibilityText = parcel.readString();
    }

    public ShowIdentifyAuthInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.text = str;
        this.textColor = str2;
        this.url = str3;
        this.mobInfo = str4;
        this.iconUrl = str5;
        this.accessibilityText = str6;
    }
}
