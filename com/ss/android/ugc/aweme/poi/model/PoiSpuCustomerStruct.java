package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PoiSpuCustomerStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiSpuCustomerStruct> CREATOR = new C445510HSg(PoiSpuCustomerStruct.class);

    @SerializedName("customer_id")
    public final String customerId;

    @SerializedName("customer_name")
    public final String customerName;

    @SerializedName("customer_source")
    public final Integer customerSource;

    public final PoiSpuCustomerStruct copy(Integer num, String str, String str2) {
        return new PoiSpuCustomerStruct(num, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuCustomerStruct)) {
            return false;
        }
        PoiSpuCustomerStruct poiSpuCustomerStruct = (PoiSpuCustomerStruct) obj;
        return Intrinsics.areEqual(this.customerSource, poiSpuCustomerStruct.customerSource) && Intrinsics.areEqual(this.customerName, poiSpuCustomerStruct.customerName) && Intrinsics.areEqual(this.customerId, poiSpuCustomerStruct.customerId);
    }

    public int hashCode() {
        Integer num = this.customerSource;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.customerName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customerId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuCustomerStruct(customerSource=");
        sb.append(this.customerSource);
        sb.append(", customerName=");
        sb.append(this.customerName);
        sb.append(", customerId=");
        sb.append(this.customerId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.customerSource == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.customerSource.intValue());
        }
        parcel.writeString(this.customerName);
        parcel.writeString(this.customerId);
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final Integer getCustomerSource() {
        return this.customerSource;
    }

    public PoiSpuCustomerStruct() {
        this(null, null, null);
    }

    public PoiSpuCustomerStruct(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.customerSource = numValueOf;
        this.customerName = parcel.readString();
        this.customerId = parcel.readString();
    }

    public PoiSpuCustomerStruct(Integer num, String str, String str2) {
        this.customerSource = num;
        this.customerName = str;
        this.customerId = str2;
    }
}
