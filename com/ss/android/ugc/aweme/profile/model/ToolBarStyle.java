package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ToolBarStyle implements Serializable, Parcelable {
    public static final Parcelable.Creator<ToolBarStyle> CREATOR = new C445510HSg(ToolBarStyle.class);

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("click_icon")
    public UrlModel clickIconUrlModel;

    @SerializedName("notice_icon")
    public UrlModel noticeIconUrlModel;

    @SerializedName("text_color")
    public String textColor;

    public final ToolBarStyle copy(String str, String str2, UrlModel urlModel, UrlModel urlModel2) {
        return new ToolBarStyle(str, str2, urlModel, urlModel2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToolBarStyle)) {
            return false;
        }
        ToolBarStyle toolBarStyle = (ToolBarStyle) obj;
        return Intrinsics.areEqual(this.textColor, toolBarStyle.textColor) && Intrinsics.areEqual(this.backgroundColor, toolBarStyle.backgroundColor) && Intrinsics.areEqual(this.noticeIconUrlModel, toolBarStyle.noticeIconUrlModel) && Intrinsics.areEqual(this.clickIconUrlModel, toolBarStyle.clickIconUrlModel);
    }

    public int hashCode() {
        String str = this.textColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.noticeIconUrlModel;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.clickIconUrlModel;
        return iHashCode3 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolBarStyle(textColor=");
        sb.append(this.textColor);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", noticeIconUrlModel=");
        sb.append(this.noticeIconUrlModel);
        sb.append(", clickIconUrlModel=");
        sb.append(this.clickIconUrlModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.textColor);
        parcel.writeString(this.backgroundColor);
        parcel.writeParcelable(this.noticeIconUrlModel, i);
        parcel.writeParcelable(this.clickIconUrlModel, i);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final UrlModel getClickIconUrlModel() {
        return this.clickIconUrlModel;
    }

    public final UrlModel getNoticeIconUrlModel() {
        return this.noticeIconUrlModel;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public ToolBarStyle() {
        this("", "", null, null);
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setClickIconUrlModel(UrlModel urlModel) {
        this.clickIconUrlModel = urlModel;
    }

    public final void setNoticeIconUrlModel(UrlModel urlModel) {
        this.noticeIconUrlModel = urlModel;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public ToolBarStyle(Parcel parcel) {
        this("", "", null, null);
        this.textColor = parcel.readString();
        this.backgroundColor = parcel.readString();
        this.noticeIconUrlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.clickIconUrlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public ToolBarStyle(String str, String str2, UrlModel urlModel, UrlModel urlModel2) {
        this.textColor = str;
        this.backgroundColor = str2;
        this.noticeIconUrlModel = urlModel;
        this.clickIconUrlModel = urlModel2;
    }
}
