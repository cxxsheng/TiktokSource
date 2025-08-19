package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SpuAnchorReviewStatus implements Serializable, Parcelable {
    public static final Parcelable.Creator<SpuAnchorReviewStatus> CREATOR = new C445510HSg(SpuAnchorReviewStatus.class);

    @SerializedName("message")
    public final String message;

    @SerializedName("status")
    public final Integer status;

    public final SpuAnchorReviewStatus copy(Integer num, String str) {
        return new SpuAnchorReviewStatus(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpuAnchorReviewStatus)) {
            return false;
        }
        SpuAnchorReviewStatus spuAnchorReviewStatus = (SpuAnchorReviewStatus) obj;
        return Intrinsics.areEqual(this.status, spuAnchorReviewStatus.status) && Intrinsics.areEqual(this.message, spuAnchorReviewStatus.message);
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.message;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuAnchorReviewStatus(status=");
        sb.append(this.status);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        parcel.writeString(this.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public SpuAnchorReviewStatus() {
        this(null, null);
    }

    public SpuAnchorReviewStatus(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        this.message = parcel.readString();
    }

    public SpuAnchorReviewStatus(Integer num, String str) {
        this.status = num;
        this.message = str;
    }
}
