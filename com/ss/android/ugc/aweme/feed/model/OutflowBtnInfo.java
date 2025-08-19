package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OutflowBtnInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<OutflowBtnInfo> CREATOR = new C445510HSg(OutflowBtnInfo.class);

    @SerializedName("button_background_color")
    public String btnBgColor;

    @SerializedName("clicked_button_color")
    public String clickedBtnBgColor;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public OutflowBtnInfo(Parcel parcel) {
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.btnBgColor = parcel.readString();
        this.clickedBtnBgColor = parcel.readString();
    }

    public final OutflowBtnInfo copy(UrlModel urlModel, String str, String str2, String str3) {
        return new OutflowBtnInfo(urlModel, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutflowBtnInfo)) {
            return false;
        }
        OutflowBtnInfo outflowBtnInfo = (OutflowBtnInfo) obj;
        return Intrinsics.areEqual(this.iconUrl, outflowBtnInfo.iconUrl) && Intrinsics.areEqual(this.title, outflowBtnInfo.title) && Intrinsics.areEqual(this.btnBgColor, outflowBtnInfo.btnBgColor) && Intrinsics.areEqual(this.clickedBtnBgColor, outflowBtnInfo.clickedBtnBgColor);
    }

    public int hashCode() {
        UrlModel urlModel = this.iconUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.btnBgColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickedBtnBgColor;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OutflowBtnInfo(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", btnBgColor=");
        sb.append(this.btnBgColor);
        sb.append(", clickedBtnBgColor=");
        sb.append(this.clickedBtnBgColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.title);
        parcel.writeString(this.btnBgColor);
        parcel.writeString(this.clickedBtnBgColor);
    }

    public final String getBtnBgColor() {
        return this.btnBgColor;
    }

    public final String getClickedBtnBgColor() {
        return this.clickedBtnBgColor;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBtnBgColor(String str) {
        this.btnBgColor = str;
    }

    public final void setClickedBtnBgColor(String str) {
        this.clickedBtnBgColor = str;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public OutflowBtnInfo(UrlModel urlModel, String str, String str2, String str3) {
        this.iconUrl = urlModel;
        this.title = str;
        this.btnBgColor = str2;
        this.clickedBtnBgColor = str3;
    }
}
