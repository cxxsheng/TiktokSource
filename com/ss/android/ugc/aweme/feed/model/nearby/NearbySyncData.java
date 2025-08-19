package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbySyncData implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbySyncData> CREATOR = new C445510HSg(NearbySyncData.class);
    public static final LinkType LinkType = new LinkType();
    public final long clientCallbackTimestamp;
    public boolean isInNearbyTabWhenReceived;
    public boolean isInRecommendFeedWhenReceived;
    public String linkType;
    public String logId;
    public final long publishTimestamp;
    public final long receiveTimestamp;
    public String receivedCurrentRecommendAid;
    public long serviceTimeStamp;
    public final long syncId;
    public long syncInitTime;

    public static final class LinkType {
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.syncId), Long.valueOf(this.publishTimestamp), Long.valueOf(this.receiveTimestamp), Long.valueOf(this.clientCallbackTimestamp)};
    }

    public final NearbySyncData copy(long j, long j2, long j3, long j4) {
        return new NearbySyncData(j, j2, j3, j4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbySyncData) {
            return CheckNpe.checkEqual(((NearbySyncData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbySyncData:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.syncId);
        parcel.writeLong(this.publishTimestamp);
        parcel.writeLong(this.receiveTimestamp);
        parcel.writeLong(this.clientCallbackTimestamp);
        parcel.writeString(this.logId);
        parcel.writeLong(this.serviceTimeStamp);
        parcel.writeString(this.receivedCurrentRecommendAid);
        parcel.writeByte(this.isInRecommendFeedWhenReceived ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isInNearbyTabWhenReceived ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.syncInitTime);
        parcel.writeString(this.linkType);
    }

    public final long getClientCallbackTimestamp() {
        return this.clientCallbackTimestamp;
    }

    public final String getLinkType() {
        return this.linkType;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final long getPublishTimestamp() {
        return this.publishTimestamp;
    }

    public final long getReceiveTimestamp() {
        return this.receiveTimestamp;
    }

    public final String getReceivedCurrentRecommendAid() {
        return this.receivedCurrentRecommendAid;
    }

    public final long getServiceTimeStamp() {
        return this.serviceTimeStamp;
    }

    public final long getSyncId() {
        return this.syncId;
    }

    public final long getSyncInitTime() {
        return this.syncInitTime;
    }

    public final boolean isInNearbyTabWhenReceived() {
        return this.isInNearbyTabWhenReceived;
    }

    public final boolean isInRecommendFeedWhenReceived() {
        return this.isInRecommendFeedWhenReceived;
    }

    public NearbySyncData() {
        this(0L, 0L, 0L, 0L);
    }

    public final void setInNearbyTabWhenReceived(boolean z) {
        this.isInNearbyTabWhenReceived = z;
    }

    public final void setInRecommendFeedWhenReceived(boolean z) {
        this.isInRecommendFeedWhenReceived = z;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setReceivedCurrentRecommendAid(String str) {
        this.receivedCurrentRecommendAid = str;
    }

    public final void setServiceTimeStamp(long j) {
        this.serviceTimeStamp = j;
    }

    public final void setSyncInitTime(long j) {
        this.syncInitTime = j;
    }

    public final void setLinkType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.linkType = str;
    }

    public NearbySyncData(Parcel parcel) {
        boolean z;
        this(0L, 0L, 0L, 0L);
        this.syncId = parcel.readLong();
        this.publishTimestamp = parcel.readLong();
        this.receiveTimestamp = parcel.readLong();
        this.clientCallbackTimestamp = parcel.readLong();
        this.logId = parcel.readString();
        this.serviceTimeStamp = parcel.readLong();
        this.receivedCurrentRecommendAid = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isInRecommendFeedWhenReceived = z;
        this.isInNearbyTabWhenReceived = parcel.readByte() != 0;
        this.syncInitTime = parcel.readLong();
        this.linkType = parcel.readString();
    }

    public NearbySyncData(long j, long j2, long j3, long j4) {
        this.syncId = j;
        this.publishTimestamp = j2;
        this.receiveTimestamp = j3;
        this.clientCallbackTimestamp = j4;
        this.linkType = "unknown";
    }
}
