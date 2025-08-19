package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiServiceButtonStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiServiceButtonStruct> CREATOR = new C445510HSg(PoiServiceButtonStruct.class);

    @SerializedName("button_action_type")
    public final int buttonActionType;

    @SerializedName("disable_collect")
    public final boolean disableCollect;

    @SerializedName("display_type")
    public final int displayType;

    @SerializedName("platform_source")
    public final int platformSource;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("product_type")
    public final Integer productType;

    @SerializedName("schema_type")
    public final Integer schemaType;

    @SerializedName("button_name")
    public final String title;

    @SerializedName("url")
    public final String url;

    public final PoiServiceButtonStruct copy(int i, String str, Integer num, String str2, String str3, int i2, boolean z, int i3, Integer num2) {
        return new PoiServiceButtonStruct(i, str, num, str2, str3, i2, z, i3, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiServiceButtonStruct)) {
            return false;
        }
        PoiServiceButtonStruct poiServiceButtonStruct = (PoiServiceButtonStruct) obj;
        return this.displayType == poiServiceButtonStruct.displayType && Intrinsics.areEqual(this.title, poiServiceButtonStruct.title) && Intrinsics.areEqual(this.schemaType, poiServiceButtonStruct.schemaType) && Intrinsics.areEqual(this.url, poiServiceButtonStruct.url) && Intrinsics.areEqual(this.productId, poiServiceButtonStruct.productId) && this.platformSource == poiServiceButtonStruct.platformSource && this.disableCollect == poiServiceButtonStruct.disableCollect && this.buttonActionType == poiServiceButtonStruct.buttonActionType && Intrinsics.areEqual(this.productType, poiServiceButtonStruct.productType);
    }

    public int hashCode() {
        int i = this.displayType * 31;
        String str = this.title;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.schemaType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productId;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.platformSource) * 31) + (this.disableCollect ? 1231 : 1237)) * 31) + this.buttonActionType) * 31;
        Integer num2 = this.productType;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiServiceButtonStruct(displayType=");
        sb.append(this.displayType);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", schemaType=");
        sb.append(this.schemaType);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", platformSource=");
        sb.append(this.platformSource);
        sb.append(", disableCollect=");
        sb.append(this.disableCollect);
        sb.append(", buttonActionType=");
        sb.append(this.buttonActionType);
        sb.append(", productType=");
        sb.append(this.productType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.displayType);
        parcel.writeString(this.title);
        if (this.schemaType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.schemaType.intValue());
        }
        parcel.writeString(this.url);
        parcel.writeString(this.productId);
        parcel.writeInt(this.platformSource);
        parcel.writeByte(this.disableCollect ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.buttonActionType);
        if (this.productType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.productType.intValue());
        }
    }

    public final int getButtonActionType() {
        return this.buttonActionType;
    }

    public final boolean getDisableCollect() {
        return this.disableCollect;
    }

    public final int getDisplayType() {
        return this.displayType;
    }

    public final int getPlatformSource() {
        return this.platformSource;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Integer getProductType() {
        return this.productType;
    }

    public final Integer getSchemaType() {
        return this.schemaType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiServiceButtonStruct() {
        this(0, "", null, null, null, 0, false, 0, null);
    }

    public PoiServiceButtonStruct(Parcel parcel) {
        boolean z;
        this(0, "", null, null, null, 0, false, 0, null);
        this.displayType = parcel.readInt();
        this.title = parcel.readString();
        if (parcel.readByte() == 0) {
            this.schemaType = null;
        } else {
            this.schemaType = Integer.valueOf(parcel.readInt());
        }
        this.url = parcel.readString();
        this.productId = parcel.readString();
        this.platformSource = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableCollect = z;
        this.buttonActionType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.productType = null;
        } else {
            this.productType = Integer.valueOf(parcel.readInt());
        }
    }

    public PoiServiceButtonStruct(int i, String str, Integer num, String str2, String str3, int i2, boolean z, int i3, Integer num2) {
        this.displayType = i;
        this.title = str;
        this.schemaType = num;
        this.url = str2;
        this.productId = str3;
        this.platformSource = i2;
        this.disableCollect = z;
        this.buttonActionType = i3;
        this.productType = num2;
    }
}
