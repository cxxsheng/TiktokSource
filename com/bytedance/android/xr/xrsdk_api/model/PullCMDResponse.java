package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PullCMDResponse {

    @SerializedName("guest_sliding_off")
    public final int guestSlidingOff;

    @SerializedName("host_sliding_off")
    public final int hostSlidingOff;

    @SerializedName("item_data")
    public final String itemData;

    @SerializedName("room_ab_map")
    public final String roomABMap;

    @SerializedName("room_feature")
    public final long roomFeature;

    @SerializedName("sharing_id")
    public final long sharingId;

    @SerializedName("sharing_user")
    public final long sharingUser;

    @SerializedName("sharing_version")
    public final int sharingVersion;

    @SerializedName("version")
    public final int version;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.sharingId), Long.valueOf(this.sharingUser), this.itemData, Integer.valueOf(this.version), Integer.valueOf(this.sharingVersion), Long.valueOf(this.roomFeature), this.roomABMap, Integer.valueOf(this.hostSlidingOff), Integer.valueOf(this.guestSlidingOff)};
    }

    public final PullCMDResponse copy(long j, long j2, String itemData, int i, int i2, long j3, String roomABMap, int i3, int i4) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(roomABMap, "roomABMap");
        return new PullCMDResponse(j, j2, itemData, i, i2, j3, roomABMap, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PullCMDResponse) {
            return CheckNpe.checkEqual(((PullCMDResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PullCMDResponse:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getGuestSlidingOff() {
        return this.guestSlidingOff;
    }

    public final int getHostSlidingOff() {
        return this.hostSlidingOff;
    }

    public final String getItemData() {
        return this.itemData;
    }

    public final String getRoomABMap() {
        return this.roomABMap;
    }

    public final long getRoomFeature() {
        return this.roomFeature;
    }

    public final long getSharingId() {
        return this.sharingId;
    }

    public final long getSharingUser() {
        return this.sharingUser;
    }

    public final int getSharingVersion() {
        return this.sharingVersion;
    }

    public final int getVersion() {
        return this.version;
    }

    public PullCMDResponse() {
        this(0L, 0L, "", 0, 0, 0L, "", 0, 0);
    }

    public PullCMDResponse(long j, long j2, String itemData, int i, int i2, long j3, String roomABMap, int i3, int i4) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(roomABMap, "roomABMap");
        this.sharingId = j;
        this.sharingUser = j2;
        this.itemData = itemData;
        this.version = i;
        this.sharingVersion = i2;
        this.roomFeature = j3;
        this.roomABMap = roomABMap;
        this.hostSlidingOff = i3;
        this.guestSlidingOff = i4;
    }
}
