package com.ss.android.ugc.aweme.ml.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class OnePlaytimePredictRealConfig implements Parcelable {
    public static final Parcelable.Creator<OnePlaytimePredictRealConfig> CREATOR = new C445510HSg(OnePlaytimePredictRealConfig.class);

    @SerializedName("count")
    public int count;

    @SerializedName("duration")
    public int duration;

    @SerializedName("offset")
    public int offset;

    @SerializedName("track_type")
    public int trackType;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.count);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.trackType);
    }

    public final int getCount() {
        return this.count;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final int getTrackType() {
        return this.trackType;
    }

    public final int getType() {
        return this.type;
    }

    public OnePlaytimePredictRealConfig() {
        this.trackType = 101;
    }

    public String toString() {
        return super.toString();
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }

    public final void setTrackType(int i) {
        this.trackType = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public OnePlaytimePredictRealConfig(Parcel parcel) {
        this.trackType = 101;
        this.type = parcel.readInt();
        this.count = parcel.readInt();
        this.offset = parcel.readInt();
        this.duration = parcel.readInt();
        this.trackType = parcel.readInt();
    }
}
