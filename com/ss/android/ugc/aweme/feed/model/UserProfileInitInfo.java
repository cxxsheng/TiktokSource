package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class UserProfileInitInfo implements Serializable, Parcelable {

    @SerializedName("head_model_score")
    public double headModelScore;
    public static final Parcelable.Creator<UserProfileInitInfo> CREATOR = new C445510HSg(UserProfileInitInfo.class);
    public static final ProtoAdapter<UserProfileInitInfo> ADAPTER = new ProtobufUserProfileStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.headModelScore);
    }

    public UserProfileInitInfo() {
    }

    public double getHeadModelScore() {
        return this.headModelScore;
    }

    public void setHeadModelScore(double d) {
        this.headModelScore = d;
    }

    public UserProfileInitInfo(Parcel parcel) {
        this.headModelScore = parcel.readDouble();
    }
}
