package com.bytedance.ies.ugc.aweme.cube.api.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use CubeConfig instead")
/* loaded from: classes37.dex */
public final class CubeCacheKey {
    public final String keyId;
    public final long timestamp;
    public final UUID uuid;

    public final CubeCacheKey copy(String keyId, long j, UUID uuid) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new CubeCacheKey(keyId, j, uuid);
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final UUID getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = this.keyId.hashCode() * 31;
        long j = this.timestamp;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.uuid.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CubeCacheKey(keyId='");
        sb.append(this.keyId);
        sb.append("', timestamp=");
        sb.append(this.timestamp);
        sb.append(", uuid=");
        sb.append(this.uuid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CubeCacheKey.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.cube.api.config.CubeCacheKey");
        CubeCacheKey cubeCacheKey = (CubeCacheKey) obj;
        if (Intrinsics.areEqual(this.keyId, cubeCacheKey.keyId) && this.timestamp == cubeCacheKey.timestamp && Intrinsics.areEqual(this.uuid, cubeCacheKey.uuid)) {
            return true;
        }
        return false;
    }

    public CubeCacheKey(String keyId, long j, UUID uuid) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.keyId = keyId;
        this.timestamp = j;
        this.uuid = uuid;
    }
}
