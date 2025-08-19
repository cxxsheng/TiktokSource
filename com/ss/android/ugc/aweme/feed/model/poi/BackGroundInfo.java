package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BackGroundInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BackGroundInfo> CREATOR = new C445510HSg(BackGroundInfo.class);

    @SerializedName("color_code")
    public final Integer colorCode;

    @SerializedName("lynx_url")
    public final String lynxUrl;

    public final BackGroundInfo copy(Integer num, String str) {
        return new BackGroundInfo(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackGroundInfo)) {
            return false;
        }
        BackGroundInfo backGroundInfo = (BackGroundInfo) obj;
        return Intrinsics.areEqual(this.colorCode, backGroundInfo.colorCode) && Intrinsics.areEqual(this.lynxUrl, backGroundInfo.lynxUrl);
    }

    public int hashCode() {
        Integer num = this.colorCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.lynxUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackGroundInfo(colorCode=");
        sb.append(this.colorCode);
        sb.append(", lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.colorCode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.colorCode.intValue());
        }
        parcel.writeString(this.lynxUrl);
    }

    public final Integer getColorCode() {
        return this.colorCode;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public BackGroundInfo() {
        this(0, null);
    }

    public BackGroundInfo(Parcel parcel) {
        this(0, null);
        if (parcel.readByte() == 0) {
            this.colorCode = null;
        } else {
            this.colorCode = Integer.valueOf(parcel.readInt());
        }
        this.lynxUrl = parcel.readString();
    }

    public BackGroundInfo(Integer num, String str) {
        this.colorCode = num;
        this.lynxUrl = str;
    }
}
