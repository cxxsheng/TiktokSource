package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiConversationInfo implements Serializable {

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("con_short_id")
    public long conShortId;

    public final PoiConversationInfo copy(long j, String str) {
        return new PoiConversationInfo(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiConversationInfo)) {
            return false;
        }
        PoiConversationInfo poiConversationInfo = (PoiConversationInfo) obj;
        return this.conShortId == poiConversationInfo.conShortId && Intrinsics.areEqual(this.avatarUrl, poiConversationInfo.avatarUrl);
    }

    public int hashCode() {
        long j = this.conShortId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.avatarUrl;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiConversationInfo(conShortId=");
        sb.append(this.conShortId);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final long getConShortId() {
        return this.conShortId;
    }

    public PoiConversationInfo() {
        this(0L, null);
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setConShortId(long j) {
        this.conShortId = j;
    }

    public PoiConversationInfo(long j, String str) {
        this.conShortId = j;
        this.avatarUrl = str;
    }
}
