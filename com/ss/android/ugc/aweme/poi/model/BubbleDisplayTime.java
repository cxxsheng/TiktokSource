package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BubbleDisplayTime implements Serializable, Parcelable {
    public static final Parcelable.Creator<BubbleDisplayTime> CREATOR = new C445510HSg(BubbleDisplayTime.class);

    @SerializedName("start_seconds")
    public final Long startSeconds;

    @SerializedName("total_seconds")
    public final Long totalSeconds;

    public final BubbleDisplayTime copy(Long l, Long l2) {
        return new BubbleDisplayTime(l, l2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleDisplayTime)) {
            return false;
        }
        BubbleDisplayTime bubbleDisplayTime = (BubbleDisplayTime) obj;
        return Intrinsics.areEqual(this.startSeconds, bubbleDisplayTime.startSeconds) && Intrinsics.areEqual(this.totalSeconds, bubbleDisplayTime.totalSeconds);
    }

    public int hashCode() {
        Long l = this.startSeconds;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.totalSeconds;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleDisplayTime(startSeconds=");
        sb.append(this.startSeconds);
        sb.append(", totalSeconds=");
        sb.append(this.totalSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.startSeconds == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startSeconds.longValue());
        }
        if (this.totalSeconds == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.totalSeconds.longValue());
        }
    }

    public final Long getStartSeconds() {
        return this.startSeconds;
    }

    public final Long getTotalSeconds() {
        return this.totalSeconds;
    }

    public BubbleDisplayTime() {
        this(null, null);
    }

    public BubbleDisplayTime(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.startSeconds = null;
        } else {
            this.startSeconds = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.totalSeconds = null;
        } else {
            this.totalSeconds = Long.valueOf(parcel.readLong());
        }
    }

    public BubbleDisplayTime(Long l, Long l2) {
        this.startSeconds = l;
        this.totalSeconds = l2;
    }
}
