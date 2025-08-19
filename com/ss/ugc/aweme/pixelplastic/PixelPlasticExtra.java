package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PixelPlasticExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelPlasticExtra> CREATOR = new Parcelable.Creator<PixelPlasticExtra>() { // from class: X.0GeT
        @Override // android.os.Parcelable.Creator
        public final PixelPlasticExtra[] newArray(int i) {
            return new PixelPlasticExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelPlasticExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PixelPlasticExtra(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("last_group_id")
    public final String lastGroupId;

    @SerializedName("shoot_enter_mv_detail_method")
    public final String shootEnterDetailMethod;

    @SerializedName("shoot_enter_from")
    public final String shootEnterFrom;

    public final PixelPlasticExtra copy(String lastGroupId, String str, String str2) {
        Intrinsics.checkNotNullParameter(lastGroupId, "lastGroupId");
        return new PixelPlasticExtra(lastGroupId, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PixelPlasticExtra)) {
            return false;
        }
        PixelPlasticExtra pixelPlasticExtra = (PixelPlasticExtra) obj;
        return Intrinsics.areEqual(this.lastGroupId, pixelPlasticExtra.lastGroupId) && Intrinsics.areEqual(this.shootEnterDetailMethod, pixelPlasticExtra.shootEnterDetailMethod) && Intrinsics.areEqual(this.shootEnterFrom, pixelPlasticExtra.shootEnterFrom);
    }

    public int hashCode() {
        int iHashCode = this.lastGroupId.hashCode() * 31;
        String str = this.shootEnterDetailMethod;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shootEnterFrom;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PixelPlasticExtra(lastGroupId=");
        sb.append(this.lastGroupId);
        sb.append(", shootEnterDetailMethod=");
        sb.append(this.shootEnterDetailMethod);
        sb.append(", shootEnterFrom=");
        sb.append(this.shootEnterFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.lastGroupId);
        dest.writeString(this.shootEnterDetailMethod);
        dest.writeString(this.shootEnterFrom);
    }

    public final String getLastGroupId() {
        return this.lastGroupId;
    }

    public final String getShootEnterDetailMethod() {
        return this.shootEnterDetailMethod;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public PixelPlasticExtra(String lastGroupId, String str, String str2) {
        Intrinsics.checkNotNullParameter(lastGroupId, "lastGroupId");
        this.lastGroupId = lastGroupId;
        this.shootEnterDetailMethod = str;
        this.shootEnterFrom = str2;
    }
}
