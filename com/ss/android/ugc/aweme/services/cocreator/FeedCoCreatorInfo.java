package com.ss.android.ugc.aweme.services.cocreator;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FeedCoCreatorInfo {
    public final int entryStatus;
    public final String withoutPermissionReason;

    public final FeedCoCreatorInfo copy(int i, String str) {
        return new FeedCoCreatorInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedCoCreatorInfo)) {
            return false;
        }
        FeedCoCreatorInfo feedCoCreatorInfo = (FeedCoCreatorInfo) obj;
        return this.entryStatus == feedCoCreatorInfo.entryStatus && Intrinsics.areEqual(this.withoutPermissionReason, feedCoCreatorInfo.withoutPermissionReason);
    }

    public int hashCode() {
        int i = this.entryStatus * 31;
        String str = this.withoutPermissionReason;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCoCreatorInfo(entryStatus=");
        sb.append(this.entryStatus);
        sb.append(", withoutPermissionReason=");
        sb.append(this.withoutPermissionReason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEntryStatus() {
        return this.entryStatus;
    }

    public final String getWithoutPermissionReason() {
        return this.withoutPermissionReason;
    }

    public FeedCoCreatorInfo() {
        this(0, null);
    }

    public FeedCoCreatorInfo(int i, String str) {
        this.entryStatus = i;
        this.withoutPermissionReason = str;
    }
}
