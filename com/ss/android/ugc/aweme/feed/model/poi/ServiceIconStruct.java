package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ServiceIconStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ServiceIconStruct> CREATOR = new C445510HSg(ServiceIconStruct.class);

    @SerializedName("icon_url_struct")
    public final UrlModel iconUrlStruct;

    @SerializedName("service_icon_type")
    public final int serviceIconType;

    public final ServiceIconStruct copy(int i, UrlModel urlModel) {
        return new ServiceIconStruct(i, urlModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceIconStruct)) {
            return false;
        }
        ServiceIconStruct serviceIconStruct = (ServiceIconStruct) obj;
        return this.serviceIconType == serviceIconStruct.serviceIconType && Intrinsics.areEqual(this.iconUrlStruct, serviceIconStruct.iconUrlStruct);
    }

    public int hashCode() {
        int i = this.serviceIconType * 31;
        UrlModel urlModel = this.iconUrlStruct;
        return i + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceIconStruct(serviceIconType=");
        sb.append(this.serviceIconType);
        sb.append(", iconUrlStruct=");
        sb.append(this.iconUrlStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.serviceIconType);
        parcel.writeParcelable(this.iconUrlStruct, i);
    }

    public final UrlModel getIconUrlStruct() {
        return this.iconUrlStruct;
    }

    public final int getServiceIconType() {
        return this.serviceIconType;
    }

    public ServiceIconStruct() {
        this(0, null);
    }

    public ServiceIconStruct(Parcel parcel) {
        this(0, null);
        this.serviceIconType = parcel.readInt();
        this.iconUrlStruct = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public ServiceIconStruct(int i, UrlModel urlModel) {
        this.serviceIconType = i;
        this.iconUrlStruct = urlModel;
    }
}
