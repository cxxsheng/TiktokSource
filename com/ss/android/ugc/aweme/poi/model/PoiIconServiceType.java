package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiIconServiceType implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiIconServiceType> CREATOR = new C445510HSg(PoiIconServiceType.class);

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("service_icon_type")
    public final int serviceIconType;

    @SerializedName("service_type")
    public final int serviceType;

    public final PoiIconServiceType copy(int i, UrlModel urlModel, int i2) {
        return new PoiIconServiceType(i, urlModel, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiIconServiceType)) {
            return false;
        }
        PoiIconServiceType poiIconServiceType = (PoiIconServiceType) obj;
        return this.serviceType == poiIconServiceType.serviceType && Intrinsics.areEqual(this.icon, poiIconServiceType.icon) && this.serviceIconType == poiIconServiceType.serviceIconType;
    }

    public int hashCode() {
        int i = this.serviceType * 31;
        UrlModel urlModel = this.icon;
        return ((i + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.serviceIconType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiIconServiceType(serviceType=");
        sb.append(this.serviceType);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", serviceIconType=");
        sb.append(this.serviceIconType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.serviceType);
        parcel.writeParcelable(this.icon, i);
        parcel.writeInt(this.serviceIconType);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final int getServiceIconType() {
        return this.serviceIconType;
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public PoiIconServiceType() {
        this(0, null, 0);
    }

    public PoiIconServiceType(Parcel parcel) {
        this(0, null, 0);
        this.serviceType = parcel.readInt();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.serviceIconType = parcel.readInt();
    }

    public PoiIconServiceType(int i, UrlModel urlModel, int i2) {
        this.serviceType = i;
        this.icon = urlModel;
        this.serviceIconType = i2;
    }
}
