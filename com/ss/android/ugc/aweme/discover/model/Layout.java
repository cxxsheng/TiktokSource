package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class Layout implements Serializable, Parcelable {
    public static final Parcelable.Creator<Layout> CREATOR = new C445510HSg(Layout.class);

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

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public Layout() {
        this.width = -1;
        this.height = -1;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public Layout(Parcel parcel) {
        this.width = -1;
        this.height = -1;
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }
}
