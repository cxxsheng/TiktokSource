package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiProductSimpleInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiProductSimpleInfo> CREATOR = new C445510HSg(PoiProductSimpleInfo.class);

    @SerializedName("lowest_price")
    public final String lowestPrice;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PoiProductSimpleInfo copy(String str, String str2) {
        return new PoiProductSimpleInfo(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiProductSimpleInfo)) {
            return false;
        }
        PoiProductSimpleInfo poiProductSimpleInfo = (PoiProductSimpleInfo) obj;
        return Intrinsics.areEqual(this.lowestPrice, poiProductSimpleInfo.lowestPrice) && Intrinsics.areEqual(this.title, poiProductSimpleInfo.title);
    }

    public int hashCode() {
        String str = this.lowestPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiProductSimpleInfo(lowestPrice=");
        sb.append(this.lowestPrice);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.lowestPrice);
        parcel.writeString(this.title);
    }

    public final String getLowestPrice() {
        return this.lowestPrice;
    }

    public final String getTitle() {
        return this.title;
    }

    public PoiProductSimpleInfo() {
        this("", "");
    }

    public PoiProductSimpleInfo(Parcel parcel) {
        this("", "");
        this.lowestPrice = parcel.readString();
        this.title = parcel.readString();
    }

    public PoiProductSimpleInfo(String str, String str2) {
        this.lowestPrice = str;
        this.title = str2;
    }
}
