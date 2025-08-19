package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class LinkDiggData implements Serializable, Parcelable {
    public static final Parcelable.Creator<LinkDiggData> CREATOR = new C445510HSg(LinkDiggData.class);

    @SerializedName("digg_count")
    public Long diggCount;

    @SerializedName("user_buried")
    public Boolean userBuried;

    @SerializedName("user_digged")
    public Boolean userDigged;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.diggCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.diggCount.longValue());
        }
        if (this.userDigged == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.userDigged.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.userBuried == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.userBuried.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public final Long getDiggCount() {
        return this.diggCount;
    }

    public final Boolean getUserBuried() {
        return this.userBuried;
    }

    public final Boolean getUserDigged() {
        return this.userDigged;
    }

    public LinkDiggData() {
        this(null, null, null);
    }

    public final void setDiggCount(Long l) {
        this.diggCount = l;
    }

    public final void setUserBuried(Boolean bool) {
        this.userBuried = bool;
    }

    public final void setUserDigged(Boolean bool) {
        this.userDigged = bool;
    }

    public LinkDiggData(Parcel parcel) {
        boolean z;
        this(null, null, null);
        if (parcel.readByte() == 0) {
            this.diggCount = null;
        } else {
            this.diggCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.userDigged = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.userDigged = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.userBuried = null;
        } else {
            this.userBuried = Boolean.valueOf(parcel.readByte() != 0);
        }
    }

    public LinkDiggData(Long l, Boolean bool, Boolean bool2) {
        this.diggCount = l;
        this.userDigged = bool;
        this.userBuried = bool2;
    }
}
