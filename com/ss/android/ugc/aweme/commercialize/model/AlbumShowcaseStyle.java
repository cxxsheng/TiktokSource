package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class AlbumShowcaseStyle implements Serializable, Parcelable {
    public static final Parcelable.Creator<AlbumShowcaseStyle> CREATOR = new C445510HSg(AlbumShowcaseStyle.class);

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
    }

    public AlbumShowcaseStyle() {
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public AlbumShowcaseStyle(Parcel parcel) {
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }
}
