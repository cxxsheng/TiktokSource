package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class HonorStruct implements Serializable, Parcelable {

    @SerializedName("badge_thumb")
    public UrlModel badgeThumb;

    @SerializedName("honor_level")
    public int level;

    @SerializedName("honor_score")
    public long score;
    public static final Parcelable.Creator<HonorStruct> CREATOR = new C445510HSg(HonorStruct.class);
    public static final ProtoAdapter<HonorStruct> ADAPTER = new ProtobufLiveHonorStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.level);
        parcel.writeLong(this.score);
        parcel.writeParcelable(this.badgeThumb, i);
    }

    public HonorStruct() {
    }

    public HonorStruct(Parcel parcel) {
        this.level = parcel.readInt();
        this.score = parcel.readLong();
        this.badgeThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
