package com.ss.android.ugc.aweme.changemusic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.changemusic.MusicTimeStruct;

/* loaded from: classes10.dex */
public class MusicTimeStruct implements Parcelable {
    public static final Parcelable.Creator<MusicTimeStruct> CREATOR = new Parcelable.Creator<MusicTimeStruct>() { // from class: X.0SBy
        @Override // android.os.Parcelable.Creator
        public final MusicTimeStruct[] newArray(int i) {
            return new MusicTimeStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicTimeStruct createFromParcel(Parcel parcel) {
            return new MusicTimeStruct(parcel);
        }
    };

    @SerializedName("end_time")
    public float endTime;

    @SerializedName("start_time")
    public float startTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getEndTime() {
        return this.endTime;
    }

    public float getStartTime() {
        return this.startTime;
    }

    public void setEndTime(float f) {
        this.endTime = f;
    }

    public void setStartTime(float f) {
        this.startTime = f;
    }

    public MusicTimeStruct(Parcel parcel) {
        this.startTime = parcel.readFloat();
        this.endTime = parcel.readFloat();
    }

    public MusicTimeStruct(float f, float f2) {
        this.startTime = f;
        this.endTime = f2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.startTime);
        parcel.writeFloat(this.endTime);
    }
}
