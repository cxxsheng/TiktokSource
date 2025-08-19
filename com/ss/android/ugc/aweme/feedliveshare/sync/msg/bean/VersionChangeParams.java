package com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VersionChangeParams implements Serializable {
    public final String hostSecUserId;
    public final boolean isHost;
    public final int version;

    public final VersionChangeParams copy(boolean z, int i, String str) {
        return new VersionChangeParams(z, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VersionChangeParams)) {
            return false;
        }
        VersionChangeParams versionChangeParams = (VersionChangeParams) obj;
        return this.isHost == versionChangeParams.isHost && this.version == versionChangeParams.version && Intrinsics.areEqual(this.hostSecUserId, versionChangeParams.hostSecUserId);
    }

    public int hashCode() {
        int i = (((this.isHost ? 1231 : 1237) * 31) + this.version) * 31;
        String str = this.hostSecUserId;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VersionChangeParams(isHost=");
        sb.append(this.isHost);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", hostSecUserId=");
        sb.append(this.hostSecUserId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHostSecUserId() {
        return this.hostSecUserId;
    }

    public final int getVersion() {
        return this.version;
    }

    public final boolean isHost() {
        return this.isHost;
    }

    public VersionChangeParams(boolean z, int i, String str) {
        this.isHost = z;
        this.version = i;
        this.hostSecUserId = str;
    }
}
