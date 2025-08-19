package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class HotSearchSprintStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 1;

    @SerializedName("followers")
    public List<User> hitRankPeoples;

    @SerializedName("sprint")
    public int sprint;
    public static final Parcelable.Creator<HotSearchSprintStruct> CREATOR = new C445510HSg(HotSearchSprintStruct.class);
    public static final ProtoAdapter<HotSearchSprintStruct> ADAPTER = new ProtobufHotsearchSprintStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.sprint);
        parcel.writeTypedList(this.hitRankPeoples);
    }

    public HotSearchSprintStruct() {
    }

    public List<User> getHitRankPeoples() {
        return this.hitRankPeoples;
    }

    public int getSprint() {
        return this.sprint;
    }

    public void setHitRankPeoples(List<User> list) {
        this.hitRankPeoples = list;
    }

    public void setSprint(int i) {
        this.sprint = i;
    }

    public HotSearchSprintStruct(Parcel parcel) {
        this.sprint = parcel.readInt();
        this.hitRankPeoples = parcel.createTypedArrayList(User.CREATOR);
    }
}
