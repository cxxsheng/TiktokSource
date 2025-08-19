package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LocalExposureFloatingBarStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LocalExposureFloatingBarStruct> CREATOR = new C445510HSg(LocalExposureFloatingBarStruct.class);

    @SerializedName("count")
    public Integer count;

    @SerializedName("hot_map")
    public Boolean hasHotMap;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("latitude")
    public Double latitude;

    @SerializedName("longitude")
    public Double longitude;

    @SerializedName("pv_cnt")
    public Integer pvCount;

    @SerializedName("report_values")
    public List<NearbyNameValuePair> reports;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public Integer type;

    @SerializedName("unique_code")
    public String uniqueCode;

    public final LocalExposureFloatingBarStruct copy(UrlModel urlModel, String str, Integer num, String str2, Integer num2, Boolean bool, Double d, Double d2, Integer num3, String str3, List<NearbyNameValuePair> list) {
        return new LocalExposureFloatingBarStruct(urlModel, str, num, str2, num2, bool, d, d2, num3, str3, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalExposureFloatingBarStruct)) {
            return false;
        }
        LocalExposureFloatingBarStruct localExposureFloatingBarStruct = (LocalExposureFloatingBarStruct) obj;
        return Intrinsics.areEqual(this.icon, localExposureFloatingBarStruct.icon) && Intrinsics.areEqual(this.text, localExposureFloatingBarStruct.text) && Intrinsics.areEqual(this.type, localExposureFloatingBarStruct.type) && Intrinsics.areEqual(this.schema, localExposureFloatingBarStruct.schema) && Intrinsics.areEqual(this.count, localExposureFloatingBarStruct.count) && Intrinsics.areEqual(this.hasHotMap, localExposureFloatingBarStruct.hasHotMap) && Intrinsics.areEqual((Object) this.latitude, (Object) localExposureFloatingBarStruct.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) localExposureFloatingBarStruct.longitude) && Intrinsics.areEqual(this.pvCount, localExposureFloatingBarStruct.pvCount) && Intrinsics.areEqual(this.uniqueCode, localExposureFloatingBarStruct.uniqueCode) && Intrinsics.areEqual(this.reports, localExposureFloatingBarStruct.reports);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.schema;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.count;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.hasHotMap;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.latitude;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.longitude;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num3 = this.pvCount;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.uniqueCode;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<NearbyNameValuePair> list = this.reports;
        return iHashCode10 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "LocalExposureFloatingBarStruct(icon=" + this.icon + ", text=" + this.text + ", type=" + this.type + ", schema=" + this.schema + ", count=" + this.count + ", hasHotMap=" + this.hasHotMap + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", pvCount=" + this.pvCount + ", uniqueCode=" + this.uniqueCode + ", reports=" + this.reports + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.text);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeString(this.schema);
        if (this.count == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.count.intValue());
        }
        if (this.hasHotMap == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasHotMap.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.latitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.latitude.doubleValue());
        }
        if (this.longitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.longitude.doubleValue());
        }
        if (this.pvCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.pvCount.intValue());
        }
        parcel.writeString(this.uniqueCode);
        parcel.writeTypedList(this.reports);
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Boolean getHasHotMap() {
        return this.hasHotMap;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final Integer getPvCount() {
        return this.pvCount;
    }

    public final List<NearbyNameValuePair> getReports() {
        return this.reports;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUniqueCode() {
        return this.uniqueCode;
    }

    public LocalExposureFloatingBarStruct() {
        this(null, null, null, null, null, Boolean.FALSE, null, null, null, null, null);
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setHasHotMap(Boolean bool) {
        this.hasHotMap = bool;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setLatitude(Double d) {
        this.latitude = d;
    }

    public final void setLongitude(Double d) {
        this.longitude = d;
    }

    public final void setPvCount(Integer num) {
        this.pvCount = num;
    }

    public final void setReports(List<NearbyNameValuePair> list) {
        this.reports = list;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUniqueCode(String str) {
        this.uniqueCode = str;
    }

    public LocalExposureFloatingBarStruct(Parcel parcel) {
        boolean z;
        this(null, null, null, null, null, Boolean.FALSE, null, null, null, null, null);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.text = parcel.readString();
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        this.schema = parcel.readString();
        if (parcel.readByte() == 0) {
            this.count = null;
        } else {
            this.count = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.hasHotMap = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.hasHotMap = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.latitude = null;
        } else {
            this.latitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.longitude = null;
        } else {
            this.longitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.pvCount = null;
        } else {
            this.pvCount = Integer.valueOf(parcel.readInt());
        }
        this.uniqueCode = parcel.readString();
        this.reports = parcel.createTypedArrayList(NearbyNameValuePair.CREATOR);
    }

    public LocalExposureFloatingBarStruct(UrlModel urlModel, String str, Integer num, String str2, Integer num2, Boolean bool, Double d, Double d2, Integer num3, String str3, List<NearbyNameValuePair> list) {
        this.icon = urlModel;
        this.text = str;
        this.type = num;
        this.schema = str2;
        this.count = num2;
        this.hasHotMap = bool;
        this.latitude = d;
        this.longitude = d2;
        this.pvCount = num3;
        this.uniqueCode = str3;
        this.reports = list;
    }
}
