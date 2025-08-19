package com.bytedance.android.shopping.visualsearch.data.remote;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VisualSearchRequest implements Serializable {
    public final long clickTimestamp;
    public final String itemId;
    public final int searchType;
    public final String sessionId;
    public final String similarKind;

    public final VisualSearchRequest copy(String itemId, int i, String str, long j, String sessionId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new VisualSearchRequest(itemId, i, str, j, sessionId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisualSearchRequest)) {
            return false;
        }
        VisualSearchRequest visualSearchRequest = (VisualSearchRequest) obj;
        return Intrinsics.areEqual(this.itemId, visualSearchRequest.itemId) && this.searchType == visualSearchRequest.searchType && Intrinsics.areEqual(this.similarKind, visualSearchRequest.similarKind) && this.clickTimestamp == visualSearchRequest.clickTimestamp && Intrinsics.areEqual(this.sessionId, visualSearchRequest.sessionId);
    }

    public int hashCode() {
        int iHashCode = ((this.itemId.hashCode() * 31) + this.searchType) * 31;
        String str = this.similarKind;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.clickTimestamp;
        return ((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.sessionId.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchRequest(itemId=");
        sb.append(this.itemId);
        sb.append(", searchType=");
        sb.append(this.searchType);
        sb.append(", similarKind=");
        sb.append(this.similarKind);
        sb.append(", clickTimestamp=");
        sb.append(this.clickTimestamp);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getClickTimestamp() {
        return this.clickTimestamp;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final int getSearchType() {
        return this.searchType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSimilarKind() {
        return this.similarKind;
    }

    public VisualSearchRequest(String itemId, int i, String str, long j, String sessionId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.itemId = itemId;
        this.searchType = i;
        this.similarKind = str;
        this.clickTimestamp = j;
        this.sessionId = sessionId;
    }
}
