package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class PreAggregationStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;
    public boolean isLocal;
    public Aweme originalAweme;

    @SerializedName("pre_aggregation_count")
    public int preAggregationCount;

    @SerializedName("pre_aggregation_resource_id")
    public String preAggregationResourceId;

    @SerializedName("pre_aggregation_type")
    public int preAggregationType;
    public static final Parcelable.Creator<PreAggregationStruct> CREATOR = new C445510HSg(PreAggregationStruct.class);
    public static final ProtoAdapter<PreAggregationStruct> ADAPTER = new ProtobufPreAggregationStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.preAggregationType);
        parcel.writeInt(this.preAggregationCount);
        parcel.writeString(this.preAggregationResourceId);
        parcel.writeByte(this.isLocal ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.originalAweme, i);
    }

    public PreAggregationStruct() {
    }

    public Aweme getOriginalAweme() {
        return this.originalAweme;
    }

    public boolean isLocal() {
        return this.isLocal;
    }

    public void setIsLocal(boolean z) {
        this.isLocal = z;
    }

    public void setOriginalAweme(Aweme aweme) {
        this.originalAweme = aweme;
    }

    public PreAggregationStruct(Parcel parcel) {
        boolean z;
        this.preAggregationType = parcel.readInt();
        this.preAggregationCount = parcel.readInt();
        this.preAggregationResourceId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isLocal = z;
        this.originalAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
    }
}
