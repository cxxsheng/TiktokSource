package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AwemeEnterpriseInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeEnterpriseInfo> CREATOR = new C445510HSg(AwemeEnterpriseInfo.class);

    @SerializedName("tag_infos")
    public final List<AwemeEnterpriseTagInfo> tagInfos;

    @SerializedName("toast_info")
    public final AwemeEnterpriseToastInfo toastInfo;

    public final AwemeEnterpriseInfo copy(List<AwemeEnterpriseTagInfo> list, AwemeEnterpriseToastInfo awemeEnterpriseToastInfo) {
        return new AwemeEnterpriseInfo(list, awemeEnterpriseToastInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeEnterpriseInfo)) {
            return false;
        }
        AwemeEnterpriseInfo awemeEnterpriseInfo = (AwemeEnterpriseInfo) obj;
        return Intrinsics.areEqual(this.tagInfos, awemeEnterpriseInfo.tagInfos) && Intrinsics.areEqual(this.toastInfo, awemeEnterpriseInfo.toastInfo);
    }

    public int hashCode() {
        List<AwemeEnterpriseTagInfo> list = this.tagInfos;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        AwemeEnterpriseToastInfo awemeEnterpriseToastInfo = this.toastInfo;
        return iHashCode + (awemeEnterpriseToastInfo != null ? awemeEnterpriseToastInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeEnterpriseInfo(tagInfos=");
        sb.append(this.tagInfos);
        sb.append(", toastInfo=");
        sb.append(this.toastInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.tagInfos);
        parcel.writeParcelable(this.toastInfo, i);
    }

    public final List<AwemeEnterpriseTagInfo> getTagInfos() {
        return this.tagInfos;
    }

    public final AwemeEnterpriseToastInfo getToastInfo() {
        return this.toastInfo;
    }

    public AwemeEnterpriseInfo() {
        this(null, null);
    }

    public AwemeEnterpriseInfo(Parcel parcel) {
        this(null, null);
        this.tagInfos = parcel.createTypedArrayList(AwemeEnterpriseTagInfo.CREATOR);
        this.toastInfo = (AwemeEnterpriseToastInfo) parcel.readParcelable(AwemeEnterpriseToastInfo.class.getClassLoader());
    }

    public AwemeEnterpriseInfo(List<AwemeEnterpriseTagInfo> list, AwemeEnterpriseToastInfo awemeEnterpriseToastInfo) {
        this.tagInfos = list;
        this.toastInfo = awemeEnterpriseToastInfo;
    }
}
