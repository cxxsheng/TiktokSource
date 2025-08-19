package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class AwemeRelationRecommendModel implements Serializable, Parcelable {

    @SerializedName("recommend_type")
    public long recommendType;

    @SerializedName("relation_text_key")
    public String relationTextKey;
    public static final Parcelable.Creator<AwemeRelationRecommendModel> CREATOR = new C445510HSg(AwemeRelationRecommendModel.class);
    public static final ProtoAdapter<AwemeRelationRecommendModel> ADAPTER = new ProtobufRelationRecommendStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.recommendType);
        parcel.writeString(this.relationTextKey);
    }

    public AwemeRelationRecommendModel() {
    }

    public long getRecommendType() {
        return this.recommendType;
    }

    public String getRelationTextKey() {
        return this.relationTextKey;
    }

    public void setRecommendType(long j) {
        this.recommendType = j;
    }

    public void setRelationTextKey(String str) {
        this.relationTextKey = str;
    }

    public AwemeRelationRecommendModel(Parcel parcel) {
        this.recommendType = parcel.readLong();
        this.relationTextKey = parcel.readString();
    }
}
