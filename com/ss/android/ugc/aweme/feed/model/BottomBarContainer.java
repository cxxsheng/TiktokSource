package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public class BottomBarContainer implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarContainer> CREATOR = new C445510HSg(BottomBarContainer.class);

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("height")
    public int height;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.backgroundColor);
    }

    public BottomBarContainer() {
    }

    public BottomBarContainer(Parcel parcel) {
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.backgroundColor = parcel.readString();
    }
}
