package com.bytedance.android.xr.business.sync.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RoomInfoSyncData {
    public final String ext;
    public final int roomSyncType;

    public final RoomInfoSyncData copy(int i, String str) {
        return new RoomInfoSyncData(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomInfoSyncData)) {
            return false;
        }
        RoomInfoSyncData roomInfoSyncData = (RoomInfoSyncData) obj;
        return this.roomSyncType == roomInfoSyncData.roomSyncType && Intrinsics.areEqual(this.ext, roomInfoSyncData.ext);
    }

    public int hashCode() {
        int i = this.roomSyncType * 31;
        String str = this.ext;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomInfoSyncData(roomSyncType=");
        sb.append(this.roomSyncType);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExt() {
        return this.ext;
    }

    public final int getRoomSyncType() {
        return this.roomSyncType;
    }

    public RoomInfoSyncData(int i, String str) {
        this.roomSyncType = i;
        this.ext = str;
    }
}
