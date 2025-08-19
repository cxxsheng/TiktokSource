package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class AddictionInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AddictionInfo> CREATOR = new C445510HSg(AddictionInfo.class);

    @SerializedName("relieve_video_type")
    public final int relieveVideoType;

    @SerializedName("video_from_preference_type")
    public final int videoFromPreferenceType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.videoFromPreferenceType), Integer.valueOf(this.relieveVideoType)};
    }

    public final AddictionInfo copy(int i, int i2) {
        return new AddictionInfo(i, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AddictionInfo) {
            return CheckNpe.checkEqual(((AddictionInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AddictionInfo:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.videoFromPreferenceType);
        parcel.writeInt(this.relieveVideoType);
    }

    public final int getRelieveVideoType() {
        return this.relieveVideoType;
    }

    public final int getVideoFromPreferenceType() {
        return this.videoFromPreferenceType;
    }

    public AddictionInfo() {
        this(0, -1);
    }

    public AddictionInfo(Parcel parcel) {
        this(0, -1);
        this.videoFromPreferenceType = parcel.readInt();
        this.relieveVideoType = parcel.readInt();
    }

    public AddictionInfo(int i, int i2) {
        this.videoFromPreferenceType = i;
        this.relieveVideoType = i2;
    }
}
