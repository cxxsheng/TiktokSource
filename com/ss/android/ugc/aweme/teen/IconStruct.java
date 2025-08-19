package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class IconStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<IconStruct> CREATOR = new C445510HSg(IconStruct.class);

    @SerializedName("icon_text")
    public final String iconText;

    @SerializedName("icon_type")
    public final Integer iconType;

    public final IconStruct copy(Integer num, String str) {
        return new IconStruct(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconStruct)) {
            return false;
        }
        IconStruct iconStruct = (IconStruct) obj;
        return Intrinsics.areEqual(this.iconType, iconStruct.iconType) && Intrinsics.areEqual(this.iconText, iconStruct.iconText);
    }

    public int hashCode() {
        Integer num = this.iconType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.iconText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconStruct(iconType=");
        sb.append(this.iconType);
        sb.append(", iconText=");
        sb.append(this.iconText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.iconType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.iconType.intValue());
        }
        parcel.writeString(this.iconText);
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final Integer getIconType() {
        return this.iconType;
    }

    public IconStruct() {
        this(null, "");
    }

    public IconStruct(Parcel parcel) {
        this(null, "");
        if (parcel.readByte() == 0) {
            this.iconType = null;
        } else {
            this.iconType = Integer.valueOf(parcel.readInt());
        }
        this.iconText = parcel.readString();
    }

    public IconStruct(Integer num, String str) {
        this.iconType = num;
        this.iconText = str;
    }
}
