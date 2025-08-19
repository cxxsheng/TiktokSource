package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class MateRelationStructData implements Serializable, Parcelable {
    public static final Parcelable.Creator<MateRelationStructData> CREATOR = new C445510HSg(MateRelationStructData.class);

    @SerializedName("mate_apply_forward")
    public int mateApplyForward;

    @SerializedName("mate_apply_reverse")
    public int mateApplyReverse;

    @SerializedName("mate_create_time")
    public long mateCreateTime;

    @SerializedName("mate_status")
    public int mateStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mateStatus);
        parcel.writeInt(this.mateApplyForward);
        parcel.writeInt(this.mateApplyReverse);
        parcel.writeLong(this.mateCreateTime);
    }

    public MateRelationStructData() {
    }

    public final int getMateApplyForward() {
        return this.mateApplyForward;
    }

    public final int getMateApplyReverse() {
        return this.mateApplyReverse;
    }

    public final long getMateCreateTime() {
        return this.mateCreateTime;
    }

    public final int getMateStatus() {
        return this.mateStatus;
    }

    public final void setMateApplyForward(int i) {
        this.mateApplyForward = i;
    }

    public final void setMateApplyReverse(int i) {
        this.mateApplyReverse = i;
    }

    public final void setMateCreateTime(long j) {
        this.mateCreateTime = j;
    }

    public final void setMateStatus(int i) {
        this.mateStatus = i;
    }

    public MateRelationStructData(Parcel parcel) {
        this.mateStatus = parcel.readInt();
        this.mateApplyForward = parcel.readInt();
        this.mateApplyReverse = parcel.readInt();
        this.mateCreateTime = parcel.readLong();
    }
}
