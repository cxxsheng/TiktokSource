package com.ss.android.ugc.aweme.young;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SortInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SortInfo> CREATOR = new C445510HSg(SortInfo.class);
    public String authorTagV1;
    public String authorTagV2;
    public String itemTagV1;
    public String itemTagV2;

    public final SortInfo copy(String str, String str2, String str3, String str4) {
        return new SortInfo(str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SortInfo)) {
            return false;
        }
        SortInfo sortInfo = (SortInfo) obj;
        return Intrinsics.areEqual(this.authorTagV1, sortInfo.authorTagV1) && Intrinsics.areEqual(this.authorTagV2, sortInfo.authorTagV2) && Intrinsics.areEqual(this.itemTagV1, sortInfo.itemTagV1) && Intrinsics.areEqual(this.itemTagV2, sortInfo.itemTagV2);
    }

    public int hashCode() {
        String str = this.authorTagV1;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorTagV2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemTagV1;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.itemTagV2;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SortInfo(authorTagV1=");
        sb.append(this.authorTagV1);
        sb.append(", authorTagV2=");
        sb.append(this.authorTagV2);
        sb.append(", itemTagV1=");
        sb.append(this.itemTagV1);
        sb.append(", itemTagV2=");
        sb.append(this.itemTagV2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.authorTagV1);
        parcel.writeString(this.authorTagV2);
        parcel.writeString(this.itemTagV1);
        parcel.writeString(this.itemTagV2);
    }

    public final String getAuthorTagV1() {
        return this.authorTagV1;
    }

    public final String getAuthorTagV2() {
        return this.authorTagV2;
    }

    public final String getItemTagV1() {
        return this.itemTagV1;
    }

    public final String getItemTagV2() {
        return this.itemTagV2;
    }

    public SortInfo() {
        this(null, null, null, null);
    }

    public final void setAuthorTagV1(String str) {
        this.authorTagV1 = str;
    }

    public final void setAuthorTagV2(String str) {
        this.authorTagV2 = str;
    }

    public final void setItemTagV1(String str) {
        this.itemTagV1 = str;
    }

    public final void setItemTagV2(String str) {
        this.itemTagV2 = str;
    }

    public SortInfo(Parcel parcel) {
        this(null, null, null, null);
        this.authorTagV1 = parcel.readString();
        this.authorTagV2 = parcel.readString();
        this.itemTagV1 = parcel.readString();
        this.itemTagV2 = parcel.readString();
    }

    public SortInfo(String str, String str2, String str3, String str4) {
        this.authorTagV1 = str;
        this.authorTagV2 = str2;
        this.itemTagV1 = str3;
        this.itemTagV2 = str4;
    }
}
