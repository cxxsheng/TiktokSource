package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RatingModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<RatingModel> CREATOR = new C445510HSg(RatingModel.class);

    @SerializedName("current_star")
    public final Float currentStar;

    @SerializedName("total_star")
    public final Float totalStar;

    public final RatingModel copy(Float f, Float f2) {
        return new RatingModel(f, f2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RatingModel)) {
            return false;
        }
        RatingModel ratingModel = (RatingModel) obj;
        return Intrinsics.areEqual((Object) this.totalStar, (Object) ratingModel.totalStar) && Intrinsics.areEqual((Object) this.currentStar, (Object) ratingModel.currentStar);
    }

    public int hashCode() {
        Float f = this.totalStar;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.currentStar;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RatingModel(totalStar=");
        sb.append(this.totalStar);
        sb.append(", currentStar=");
        sb.append(this.currentStar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.totalStar == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.totalStar.floatValue());
        }
        if (this.currentStar == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.currentStar.floatValue());
        }
    }

    public final Float getCurrentStar() {
        return this.currentStar;
    }

    public final Float getTotalStar() {
        return this.totalStar;
    }

    public RatingModel() {
        this(null, null);
    }

    public RatingModel(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.totalStar = null;
        } else {
            this.totalStar = Float.valueOf(parcel.readFloat());
        }
        if (parcel.readByte() == 0) {
            this.currentStar = null;
        } else {
            this.currentStar = Float.valueOf(parcel.readFloat());
        }
    }

    public RatingModel(Float f, Float f2) {
        this.totalStar = f;
        this.currentStar = f2;
    }
}
