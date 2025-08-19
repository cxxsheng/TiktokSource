package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public final class RecommendReasonData implements Serializable, Parcelable {

    @SerializedName("address_book_permission")
    public boolean addressBookPermission;

    @SerializedName("follow_card_client_track_info")
    public String followCardClientTrackInfo;

    @SerializedName("gps_permission")
    public boolean gpsPermission;

    @SerializedName("interact_data")
    public RecommendReasonInteractData interactData;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String reson;

    @SerializedName("style")
    public List<RecommendReasonStyleStruct> style;
    public static final Parcelable.Creator<RecommendReasonData> CREATOR = new C445510HSg(RecommendReasonData.class);
    public static final ProtoAdapter<RecommendReasonData> ADAPTER = new ProtobufRecommendReasonDataAdapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.addressBookPermission ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.gpsPermission ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.interactData, i);
        parcel.writeString(this.reson);
        parcel.writeTypedList(this.style);
        parcel.writeString(this.followCardClientTrackInfo);
    }

    public RecommendReasonData() {
    }

    public RecommendReasonData(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.addressBookPermission = z;
        this.gpsPermission = parcel.readByte() != 0;
        this.interactData = (RecommendReasonInteractData) parcel.readParcelable(RecommendReasonInteractData.class.getClassLoader());
        this.reson = parcel.readString();
        this.style = parcel.createTypedArrayList(RecommendReasonStyleStruct.CREATOR);
        this.followCardClientTrackInfo = parcel.readString();
    }
}
