package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class ClimaxClip implements Serializable, Parcelable {
    public static final Parcelable.Creator<ClimaxClip> CREATOR = new C445510HSg(ClimaxClip.class);

    @SerializedName("start_point")
    public int startPoint;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.startPoint);
    }

    public ClimaxClip() {
    }

    public final int getStartPoint() {
        return this.startPoint;
    }

    public final void setStartPoint(int i) {
        this.startPoint = i;
    }

    public ClimaxClip(Parcel parcel) {
        this.startPoint = parcel.readInt();
    }
}
