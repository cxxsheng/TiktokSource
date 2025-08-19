package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class NearbyCircleTipStruct implements Serializable, Parcelable {

    @SerializedName("circle_copywriter")
    public String circleCopyWriter;

    @SerializedName("circle_title")
    public String circleTitle;

    @SerializedName("douyin_circle_id")
    public long nearbyCircleId;

    @SerializedName("relative_users")
    public List<RelationLabelUser> relativeUsers;
    public static final Parcelable.Creator<NearbyCircleTipStruct> CREATOR = new C445510HSg(NearbyCircleTipStruct.class);
    public static final ProtoAdapter<NearbyCircleTipStruct> ADAPTER = new ProtobufNearbyCircleTipStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.nearbyCircleId);
        parcel.writeString(this.circleTitle);
        parcel.writeString(this.circleCopyWriter);
        parcel.writeTypedList(this.relativeUsers);
    }

    public NearbyCircleTipStruct() {
    }

    public NearbyCircleTipStruct(Parcel parcel) {
        this.nearbyCircleId = parcel.readLong();
        this.circleTitle = parcel.readString();
        this.circleCopyWriter = parcel.readString();
        this.relativeUsers = parcel.createTypedArrayList(RelationLabelUser.CREATOR);
    }
}
