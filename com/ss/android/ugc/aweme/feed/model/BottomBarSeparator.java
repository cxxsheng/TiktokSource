package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class BottomBarSeparator implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarSeparator> CREATOR = new C445510HSg(BottomBarSeparator.class);

    @SerializedName("differential_char")
    public String diffChar;

    @SerializedName("show")
    public int show;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.show);
        parcel.writeString(this.diffChar);
    }

    public BottomBarSeparator() {
        this.show = -1;
    }

    public BottomBarSeparator(Parcel parcel) {
        this.show = -1;
        this.show = parcel.readInt();
        this.diffChar = parcel.readString();
    }
}
