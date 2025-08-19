package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SeriesItemPaidInfoStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("item_price")
    public long itemPrice;

    @SerializedName("series_limit_free")
    public SeriesItemLimitFree seriesLimitFree;

    @SerializedName("series_paid_status")
    public int seriesPaidStatus;
    public static final Parcelable.Creator<SeriesItemPaidInfoStruct> CREATOR = new C445510HSg(SeriesItemPaidInfoStruct.class);
    public static final ProtoAdapter<SeriesItemPaidInfoStruct> ADAPTER = new ProtobufSeriesItemPaidInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.seriesPaidStatus);
        parcel.writeLong(this.itemPrice);
        parcel.writeParcelable(this.seriesLimitFree, i);
    }

    public SeriesItemPaidInfoStruct() {
    }

    public long getItemPrice() {
        return this.itemPrice;
    }

    public int getSeriesPaidStatus() {
        return this.seriesPaidStatus;
    }

    public SeriesItemPaidInfoStruct(Parcel parcel) {
        this.seriesPaidStatus = parcel.readInt();
        this.itemPrice = parcel.readLong();
        this.seriesLimitFree = (SeriesItemLimitFree) parcel.readParcelable(SeriesItemLimitFree.class.getClassLoader());
    }
}
