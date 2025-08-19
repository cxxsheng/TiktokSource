package com.ss.android.ugc.aweme.emoji.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class AnimateIcon implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnimateIcon> CREATOR = new C445510HSg(AnimateIcon.class);

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("name")
    public String name;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("url")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.url);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
    }

    public AnimateIcon() {
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getName() {
        return this.name;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public AnimateIcon(Parcel parcel) {
        this.name = parcel.readString();
        this.url = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
    }
}
