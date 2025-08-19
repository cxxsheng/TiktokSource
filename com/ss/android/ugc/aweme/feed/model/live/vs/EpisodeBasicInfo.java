package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class EpisodeBasicInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodeBasicInfo> CREATOR = new C445510HSg(EpisodeBasicInfo.class);

    @SerializedName("is_ugc")
    public boolean isUgc;

    @SerializedName("replay_type")
    public Integer replayType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.replayType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.replayType.intValue());
        }
        parcel.writeByte(this.isUgc ? (byte) 1 : (byte) 0);
    }

    public final Integer getReplayType() {
        return this.replayType;
    }

    public final boolean isUgc() {
        return this.isUgc;
    }

    public EpisodeBasicInfo() {
        this.replayType = 0;
    }

    public final void setReplayType(Integer num) {
        this.replayType = num;
    }

    public final void setUgc(boolean z) {
        this.isUgc = z;
    }

    public EpisodeBasicInfo(Parcel parcel) {
        Integer numValueOf;
        this.replayType = 0;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.replayType = numValueOf;
        this.isUgc = parcel.readByte() != 0;
    }
}
