package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class EnterpriseCommonToast implements Serializable, Parcelable {
    public static final Parcelable.Creator<EnterpriseCommonToast> CREATOR = new C445510HSg(EnterpriseCommonToast.class);

    @SerializedName("biz")
    public final int biz;

    @SerializedName("id")
    public final int id;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("jump_url_title")
    public final String jumpUrlTitle;

    @SerializedName("limiter_id")
    public final int limiterId;

    @SerializedName("toast")
    public final String toast;

    public final EnterpriseCommonToast copy(int i, int i2, String str, String str2, String str3, int i3) {
        return new EnterpriseCommonToast(i, i2, str, str2, str3, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseCommonToast)) {
            return false;
        }
        EnterpriseCommonToast enterpriseCommonToast = (EnterpriseCommonToast) obj;
        return this.id == enterpriseCommonToast.id && this.biz == enterpriseCommonToast.biz && Intrinsics.areEqual(this.toast, enterpriseCommonToast.toast) && Intrinsics.areEqual(this.jumpUrlTitle, enterpriseCommonToast.jumpUrlTitle) && Intrinsics.areEqual(this.jumpUrl, enterpriseCommonToast.jumpUrl) && this.limiterId == enterpriseCommonToast.limiterId;
    }

    public int hashCode() {
        int i = ((this.id * 31) + this.biz) * 31;
        String str = this.toast;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.jumpUrlTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jumpUrl;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.limiterId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseCommonToast(id=");
        sb.append(this.id);
        sb.append(", biz=");
        sb.append(this.biz);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(", jumpUrlTitle=");
        sb.append(this.jumpUrlTitle);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", limiterId=");
        sb.append(this.limiterId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeInt(this.biz);
        parcel.writeString(this.toast);
        parcel.writeString(this.jumpUrlTitle);
        parcel.writeString(this.jumpUrl);
        parcel.writeInt(this.limiterId);
    }

    public final int getBiz() {
        return this.biz;
    }

    public final int getId() {
        return this.id;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getJumpUrlTitle() {
        return this.jumpUrlTitle;
    }

    public final int getLimiterId() {
        return this.limiterId;
    }

    public final String getToast() {
        return this.toast;
    }

    public EnterpriseCommonToast() {
        this(0, 0, null, null, null, 0);
    }

    public EnterpriseCommonToast(Parcel parcel) {
        this(0, 0, null, null, null, 0);
        this.id = parcel.readInt();
        this.biz = parcel.readInt();
        this.toast = parcel.readString();
        this.jumpUrlTitle = parcel.readString();
        this.jumpUrl = parcel.readString();
        this.limiterId = parcel.readInt();
    }

    public EnterpriseCommonToast(int i, int i2, String str, String str2, String str3, int i3) {
        this.id = i;
        this.biz = i2;
        this.toast = str;
        this.jumpUrlTitle = str2;
        this.jumpUrl = str3;
        this.limiterId = i3;
    }
}
