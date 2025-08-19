package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LifeFeedSpuExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeFeedSpuExtraInfo> CREATOR = new C445510HSg(LifeFeedSpuExtraInfo.class);

    @SerializedName("biz_line")
    public Integer bizLine;

    @SerializedName("poi_backend_type")
    public String poiBackendType;

    @SerializedName("product_type")
    public Integer productType;

    public final LifeFeedSpuExtraInfo copy(Integer num, Integer num2, String str) {
        return new LifeFeedSpuExtraInfo(num, num2, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeFeedSpuExtraInfo)) {
            return false;
        }
        LifeFeedSpuExtraInfo lifeFeedSpuExtraInfo = (LifeFeedSpuExtraInfo) obj;
        return Intrinsics.areEqual(this.productType, lifeFeedSpuExtraInfo.productType) && Intrinsics.areEqual(this.bizLine, lifeFeedSpuExtraInfo.bizLine) && Intrinsics.areEqual(this.poiBackendType, lifeFeedSpuExtraInfo.poiBackendType);
    }

    public int hashCode() {
        Integer num = this.productType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.bizLine;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.poiBackendType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFeedSpuExtraInfo(productType=");
        sb.append(this.productType);
        sb.append(", bizLine=");
        sb.append(this.bizLine);
        sb.append(", poiBackendType=");
        sb.append(this.poiBackendType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.productType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.productType.intValue());
        }
        if (this.bizLine == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bizLine.intValue());
        }
        parcel.writeString(this.poiBackendType);
    }

    public final Integer getBizLine() {
        return this.bizLine;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final Integer getProductType() {
        return this.productType;
    }

    public LifeFeedSpuExtraInfo() {
        this(null, null, null);
    }

    public final void setBizLine(Integer num) {
        this.bizLine = num;
    }

    public final void setPoiBackendType(String str) {
        this.poiBackendType = str;
    }

    public final void setProductType(Integer num) {
        this.productType = num;
    }

    public LifeFeedSpuExtraInfo(Parcel parcel) {
        this(null, null, null);
        if (parcel.readByte() == 0) {
            this.productType = null;
        } else {
            this.productType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.bizLine = null;
        } else {
            this.bizLine = Integer.valueOf(parcel.readInt());
        }
        this.poiBackendType = parcel.readString();
    }

    public LifeFeedSpuExtraInfo(Integer num, Integer num2, String str) {
        this.productType = num;
        this.bizLine = num2;
        this.poiBackendType = str;
    }
}
