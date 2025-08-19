package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PullRequest {
    public final Long room_id;
    public final int room_type;

    public final PullRequest copy(Long l, int i) {
        return new PullRequest(l, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PullRequest)) {
            return false;
        }
        PullRequest pullRequest = (PullRequest) obj;
        return Intrinsics.areEqual(this.room_id, pullRequest.room_id) && this.room_type == pullRequest.room_type;
    }

    public int hashCode() {
        Long l = this.room_id;
        return ((l == null ? 0 : l.hashCode()) * 31) + this.room_type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PullRequest(room_id=");
        sb.append(this.room_id);
        sb.append(", room_type=");
        sb.append(this.room_type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getRoom_id() {
        return this.room_id;
    }

    public final int getRoom_type() {
        return this.room_type;
    }

    public PullRequest(Long l, int i) {
        this.room_id = l;
        this.room_type = i;
    }
}
