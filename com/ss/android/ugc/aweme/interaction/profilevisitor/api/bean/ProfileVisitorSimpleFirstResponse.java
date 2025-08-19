package com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ProfileVisitorSimpleFirstResponse implements Serializable {
    public final long cacheTime;
    public final List<String> validCachedUids;

    public final ProfileVisitorSimpleFirstResponse copy(long j, List<String> list) {
        return new ProfileVisitorSimpleFirstResponse(j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileVisitorSimpleFirstResponse)) {
            return false;
        }
        ProfileVisitorSimpleFirstResponse profileVisitorSimpleFirstResponse = (ProfileVisitorSimpleFirstResponse) obj;
        return this.cacheTime == profileVisitorSimpleFirstResponse.cacheTime && Intrinsics.areEqual(this.validCachedUids, profileVisitorSimpleFirstResponse.validCachedUids);
    }

    public int hashCode() {
        long j = this.cacheTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<String> list = this.validCachedUids;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileVisitorSimpleFirstResponse(cacheTime=");
        sb.append(this.cacheTime);
        sb.append(", validCachedUids=");
        sb.append(this.validCachedUids);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final List<String> getValidCachedUids() {
        return this.validCachedUids;
    }

    public ProfileVisitorSimpleFirstResponse() {
        this(0L, null);
    }

    public ProfileVisitorSimpleFirstResponse(long j, List<String> list) {
        this.cacheTime = j;
        this.validCachedUids = list;
    }
}
