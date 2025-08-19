package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class NearbyHotRankAwemeExtension implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyHotRankAwemeExtension> CREATOR = new C445510HSg(NearbyHotRankAwemeExtension.class);

    @SerializedName("aweme_index")
    public Integer awemeIndex;

    @SerializedName("aweme_index_in_hot")
    public Integer awemeIndexInHot;

    @SerializedName("aweme_total")
    public Integer awemeTotal;

    @SerializedName("aweme_total_in_hot")
    public Integer awemeTotalInHot;

    public final Object[] LIZ() {
        return new Object[]{this.awemeIndex, this.awemeTotal, this.awemeIndexInHot, this.awemeTotalInHot};
    }

    public final NearbyHotRankAwemeExtension copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new NearbyHotRankAwemeExtension(num, num2, num3, num4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyHotRankAwemeExtension) {
            return CheckNpe.checkEqual(((NearbyHotRankAwemeExtension) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyHotRankAwemeExtension:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.awemeIndex == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.awemeIndex.intValue());
        }
        if (this.awemeTotal == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.awemeTotal.intValue());
        }
        if (this.awemeIndexInHot == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.awemeIndexInHot.intValue());
        }
        if (this.awemeTotalInHot == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.awemeTotalInHot.intValue());
        }
    }

    public final Integer getAwemeIndex() {
        return this.awemeIndex;
    }

    public final Integer getAwemeIndexInHot() {
        return this.awemeIndexInHot;
    }

    public final Integer getAwemeTotal() {
        return this.awemeTotal;
    }

    public final Integer getAwemeTotalInHot() {
        return this.awemeTotalInHot;
    }

    public NearbyHotRankAwemeExtension() {
        this(0, 0, null, null);
    }

    public final void setAwemeIndex(Integer num) {
        this.awemeIndex = num;
    }

    public final void setAwemeIndexInHot(Integer num) {
        this.awemeIndexInHot = num;
    }

    public final void setAwemeTotal(Integer num) {
        this.awemeTotal = num;
    }

    public final void setAwemeTotalInHot(Integer num) {
        this.awemeTotalInHot = num;
    }

    public NearbyHotRankAwemeExtension(Parcel parcel) {
        this(0, 0, null, null);
        if (parcel.readByte() == 0) {
            this.awemeIndex = null;
        } else {
            this.awemeIndex = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.awemeTotal = null;
        } else {
            this.awemeTotal = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.awemeIndexInHot = null;
        } else {
            this.awemeIndexInHot = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.awemeTotalInHot = null;
        } else {
            this.awemeTotalInHot = Integer.valueOf(parcel.readInt());
        }
    }

    public NearbyHotRankAwemeExtension(Integer num, Integer num2, Integer num3, Integer num4) {
        this.awemeIndex = num;
        this.awemeTotal = num2;
        this.awemeIndexInHot = num3;
        this.awemeTotalInHot = num4;
    }
}
