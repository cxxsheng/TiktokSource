package com.ss.android.ugc.aweme.feed.model.reward;

import X.C445510HSg;
import X.InterfaceC891803Tt;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EffectiveTime implements Serializable, InterfaceC891803Tt, Parcelable {
    public static final Parcelable.Creator<EffectiveTime> CREATOR = new C445510HSg(EffectiveTime.class);

    @SerializedName("effective_time_share")
    public final Integer inspireTimeShare;

    @SerializedName("effective_time_exclusive")
    public final Integer inspireTimeShareExclusive;

    public final EffectiveTime copy(Integer num, Integer num2) {
        return new EffectiveTime(num, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectiveTime)) {
            return false;
        }
        EffectiveTime effectiveTime = (EffectiveTime) obj;
        return Intrinsics.areEqual(this.inspireTimeShare, effectiveTime.inspireTimeShare) && Intrinsics.areEqual(this.inspireTimeShareExclusive, effectiveTime.inspireTimeShareExclusive);
    }

    public int hashCode() {
        Integer num = this.inspireTimeShare;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.inspireTimeShareExclusive;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectiveTime(inspireTimeShare=");
        sb.append(this.inspireTimeShare);
        sb.append(", inspireTimeShareExclusive=");
        sb.append(this.inspireTimeShareExclusive);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.inspireTimeShare == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.inspireTimeShare.intValue());
        }
        if (this.inspireTimeShareExclusive == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.inspireTimeShareExclusive.intValue());
        }
    }

    public final Integer getInspireTimeShare() {
        return this.inspireTimeShare;
    }

    public final Integer getInspireTimeShareExclusive() {
        return this.inspireTimeShareExclusive;
    }

    public EffectiveTime() {
        this(90, 30);
    }

    public EffectiveTime(Parcel parcel) {
        this(90, 30);
        if (parcel.readByte() == 0) {
            this.inspireTimeShare = null;
        } else {
            this.inspireTimeShare = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.inspireTimeShareExclusive = null;
        } else {
            this.inspireTimeShareExclusive = Integer.valueOf(parcel.readInt());
        }
    }

    public EffectiveTime(Integer num, Integer num2) {
        this.inspireTimeShare = num;
        this.inspireTimeShareExclusive = num2;
    }
}
