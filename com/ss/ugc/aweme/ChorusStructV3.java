package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ChorusStructV3 implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChorusStructV3> CREATOR = new C445510HSg(ChorusStructV3.class);

    @SerializedName("chorus_prob")
    public final Double chorusProb;

    @SerializedName("duration_ms")
    public final Long durationMs;

    @SerializedName("end_prob")
    public final Double endProb;

    @SerializedName("start_ms")
    public final Long startMs;

    @SerializedName("start_prob")
    public final Double startProb;

    public final ChorusStructV3 copy(Long l, Long l2, Double d, Double d2, Double d3) {
        return new ChorusStructV3(l, l2, d, d2, d3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChorusStructV3)) {
            return false;
        }
        ChorusStructV3 chorusStructV3 = (ChorusStructV3) obj;
        return Intrinsics.areEqual(this.startMs, chorusStructV3.startMs) && Intrinsics.areEqual(this.durationMs, chorusStructV3.durationMs) && Intrinsics.areEqual((Object) this.startProb, (Object) chorusStructV3.startProb) && Intrinsics.areEqual((Object) this.endProb, (Object) chorusStructV3.endProb) && Intrinsics.areEqual((Object) this.chorusProb, (Object) chorusStructV3.chorusProb);
    }

    public int hashCode() {
        Long l = this.startMs;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.durationMs;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d = this.startProb;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.endProb;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.chorusProb;
        return iHashCode4 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChorusStructV3(startMs=");
        sb.append(this.startMs);
        sb.append(", durationMs=");
        sb.append(this.durationMs);
        sb.append(", startProb=");
        sb.append(this.startProb);
        sb.append(", endProb=");
        sb.append(this.endProb);
        sb.append(", chorusProb=");
        sb.append(this.chorusProb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.startMs == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startMs.longValue());
        }
        if (this.durationMs == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.durationMs.longValue());
        }
        if (this.startProb == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.startProb.doubleValue());
        }
        if (this.endProb == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.endProb.doubleValue());
        }
        if (this.chorusProb == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.chorusProb.doubleValue());
        }
    }

    public final Double getChorusProb() {
        return this.chorusProb;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final Double getEndProb() {
        return this.endProb;
    }

    public final Long getStartMs() {
        return this.startMs;
    }

    public final Double getStartProb() {
        return this.startProb;
    }

    public ChorusStructV3() {
        this(0L, 0L, Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
    }

    public ChorusStructV3(Parcel parcel) {
        this(0L, 0L, Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
        if (parcel.readByte() == 0) {
            this.startMs = null;
        } else {
            this.startMs = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.durationMs = null;
        } else {
            this.durationMs = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.startProb = null;
        } else {
            this.startProb = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.endProb = null;
        } else {
            this.endProb = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.chorusProb = null;
        } else {
            this.chorusProb = Double.valueOf(parcel.readDouble());
        }
    }

    public ChorusStructV3(Long l, Long l2, Double d, Double d2, Double d3) {
        this.startMs = l;
        this.durationMs = l2;
        this.startProb = d;
        this.endProb = d2;
        this.chorusProb = d3;
    }
}
