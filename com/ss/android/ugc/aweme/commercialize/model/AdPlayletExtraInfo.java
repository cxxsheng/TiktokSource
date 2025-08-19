package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdPlayletExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdPlayletExtraInfo> CREATOR = new C445510HSg(AdPlayletExtraInfo.class);
    public int adBlockType;
    public String ceAdSource;
    public int forcePlayTime;
    public long insertTime;
    public long insertToShowTime;
    public boolean isForcePlayFinished;
    public long lastAdRequestIndex;
    public long lastAdRequestTime;
    public long lastContinueAdRequestIndex;
    public long lastContinueAdRequestTime;
    public long showTime;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.adBlockType), Integer.valueOf(this.forcePlayTime), Long.valueOf(this.lastAdRequestTime), Long.valueOf(this.lastAdRequestIndex), Long.valueOf(this.lastContinueAdRequestTime), Long.valueOf(this.lastContinueAdRequestIndex), Long.valueOf(this.showTime), Boolean.valueOf(this.isForcePlayFinished), this.ceAdSource, Long.valueOf(this.insertTime), Long.valueOf(this.insertToShowTime)};
    }

    public final AdPlayletExtraInfo copy(int i, int i2, long j, long j2, long j3, long j4, long j5, boolean z, String ceAdSource, long j6, long j7) {
        Intrinsics.checkNotNullParameter(ceAdSource, "ceAdSource");
        return new AdPlayletExtraInfo(i, i2, j, j2, j3, j4, j5, z, ceAdSource, j6, j7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdPlayletExtraInfo) {
            return CheckNpe.checkEqual(((AdPlayletExtraInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AdPlayletExtraInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.adBlockType);
        parcel.writeInt(this.forcePlayTime);
        parcel.writeLong(this.lastAdRequestTime);
        parcel.writeLong(this.lastAdRequestIndex);
        parcel.writeLong(this.lastContinueAdRequestTime);
        parcel.writeLong(this.lastContinueAdRequestIndex);
        parcel.writeLong(this.showTime);
        parcel.writeByte(this.isForcePlayFinished ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ceAdSource);
        parcel.writeLong(this.insertTime);
        parcel.writeLong(this.insertToShowTime);
    }

    public final int getAdBlockType() {
        return this.adBlockType;
    }

    public final String getCeAdSource() {
        return this.ceAdSource;
    }

    public final int getForcePlayTime() {
        return this.forcePlayTime;
    }

    public final long getInsertTime() {
        return this.insertTime;
    }

    public final long getInsertToShowTime() {
        return this.insertToShowTime;
    }

    public final long getLastAdRequestIndex() {
        return this.lastAdRequestIndex;
    }

    public final long getLastAdRequestTime() {
        return this.lastAdRequestTime;
    }

    public final long getLastContinueAdRequestIndex() {
        return this.lastContinueAdRequestIndex;
    }

    public final long getLastContinueAdRequestTime() {
        return this.lastContinueAdRequestTime;
    }

    public final long getShowTime() {
        return this.showTime;
    }

    public final boolean isForcePlayFinished() {
        return this.isForcePlayFinished;
    }

    public AdPlayletExtraInfo() {
        this(-1, -1, -1L, -1L, -1L, -1L, 0L, false, "", 0L, 0L);
    }

    public final void setAdBlockType(int i) {
        this.adBlockType = i;
    }

    public final void setForcePlayFinished(boolean z) {
        this.isForcePlayFinished = z;
    }

    public final void setForcePlayTime(int i) {
        this.forcePlayTime = i;
    }

    public final void setInsertTime(long j) {
        this.insertTime = j;
    }

    public final void setInsertToShowTime(long j) {
        this.insertToShowTime = j;
    }

    public final void setLastAdRequestIndex(long j) {
        this.lastAdRequestIndex = j;
    }

    public final void setLastAdRequestTime(long j) {
        this.lastAdRequestTime = j;
    }

    public final void setLastContinueAdRequestIndex(long j) {
        this.lastContinueAdRequestIndex = j;
    }

    public final void setLastContinueAdRequestTime(long j) {
        this.lastContinueAdRequestTime = j;
    }

    public final void setShowTime(long j) {
        this.showTime = j;
    }

    public final void setCeAdSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ceAdSource = str;
    }

    public AdPlayletExtraInfo(Parcel parcel) {
        boolean z;
        this(-1, -1, -1L, -1L, -1L, -1L, 0L, false, "", 0L, 0L);
        this.adBlockType = parcel.readInt();
        this.forcePlayTime = parcel.readInt();
        this.lastAdRequestTime = parcel.readLong();
        this.lastAdRequestIndex = parcel.readLong();
        this.lastContinueAdRequestTime = parcel.readLong();
        this.lastContinueAdRequestIndex = parcel.readLong();
        this.showTime = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isForcePlayFinished = z;
        this.ceAdSource = parcel.readString();
        this.insertTime = parcel.readLong();
        this.insertToShowTime = parcel.readLong();
    }

    public AdPlayletExtraInfo(int i, int i2, long j, long j2, long j3, long j4, long j5, boolean z, String ceAdSource, long j6, long j7) {
        Intrinsics.checkNotNullParameter(ceAdSource, "ceAdSource");
        this.adBlockType = i;
        this.forcePlayTime = i2;
        this.lastAdRequestTime = j;
        this.lastAdRequestIndex = j2;
        this.lastContinueAdRequestTime = j3;
        this.lastContinueAdRequestIndex = j4;
        this.showTime = j5;
        this.isForcePlayFinished = z;
        this.ceAdSource = ceAdSource;
        this.insertTime = j6;
        this.insertToShowTime = j7;
    }
}
