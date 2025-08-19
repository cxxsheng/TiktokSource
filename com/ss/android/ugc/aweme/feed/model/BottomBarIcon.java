package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class BottomBarIcon implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarIcon> CREATOR = new C445510HSg(BottomBarIcon.class);

    @SerializedName("height")
    public int height;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("show")
    public int show;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.show);
    }

    public BottomBarIcon() {
        this.show = 1;
    }

    public BottomBarIcon(Parcel parcel) {
        this.show = 1;
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.show = parcel.readInt();
    }
}
