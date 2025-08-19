package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class RemindStyle implements Serializable, Parcelable {
    public static final Parcelable.Creator<RemindStyle> CREATOR = new C445510HSg(RemindStyle.class);

    @SerializedName("background_color")
    public String bgColor;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("text_color")
    public String textColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.textColor);
        parcel.writeString(this.bgColor);
        parcel.writeParcelable(this.icon, i);
    }

    public RemindStyle() {
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final boolean isValid() {
        String str;
        String str2 = this.textColor;
        if (str2 == null || str2.length() == 0 || (str = this.bgColor) == null || str.length() == 0 || this.icon == null) {
            return false;
        }
        return true;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public RemindStyle(Parcel parcel) {
        this.textColor = parcel.readString();
        this.bgColor = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
