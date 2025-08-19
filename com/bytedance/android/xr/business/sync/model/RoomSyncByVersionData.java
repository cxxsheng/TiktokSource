package com.bytedance.android.xr.business.sync.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RoomSyncByVersionData {
    public final String ext;
    public final long version;

    public final RoomSyncByVersionData copy(long j, String str) {
        return new RoomSyncByVersionData(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomSyncByVersionData)) {
            return false;
        }
        RoomSyncByVersionData roomSyncByVersionData = (RoomSyncByVersionData) obj;
        return this.version == roomSyncByVersionData.version && Intrinsics.areEqual(this.ext, roomSyncByVersionData.ext);
    }

    public int hashCode() {
        long j = this.version;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.ext;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomSyncByVersionData(version=");
        sb.append(this.version);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExt() {
        return this.ext;
    }

    public final long getVersion() {
        return this.version;
    }

    public RoomSyncByVersionData(long j, String str) {
        this.version = j;
        this.ext = str;
    }
}
