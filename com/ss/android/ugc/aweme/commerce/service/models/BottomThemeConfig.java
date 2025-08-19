package com.ss.android.ugc.aweme.commerce.service.models;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class BottomThemeConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomThemeConfig> CREATOR = new C445510HSg(BottomThemeConfig.class);

    @SerializedName("end_time")
    public Long endTime;
    public boolean isExpired;

    @SerializedName("start_time")
    public Long startTime;

    @SerializedName("theme")
    public String theme;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isExpired ? (byte) 1 : (byte) 0);
        parcel.writeString(this.theme);
        if (this.startTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startTime.longValue());
        }
        if (this.endTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.endTime.longValue());
        }
    }

    public BottomThemeConfig() {
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setExpired(boolean z) {
        this.isExpired = z;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public final void setTheme(String str) {
        this.theme = str;
    }

    public BottomThemeConfig(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isExpired = z;
        this.theme = parcel.readString();
        if (parcel.readByte() == 0) {
            this.startTime = null;
        } else {
            this.startTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.endTime = null;
        } else {
            this.endTime = Long.valueOf(parcel.readLong());
        }
    }
}
