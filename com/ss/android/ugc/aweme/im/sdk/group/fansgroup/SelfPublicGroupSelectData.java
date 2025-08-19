package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SelfPublicGroupSelectData implements Serializable {
    public final String conversationId;
    public final Long selectTime;

    public final SelfPublicGroupSelectData copy(String str, Long l) {
        return new SelfPublicGroupSelectData(str, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelfPublicGroupSelectData)) {
            return false;
        }
        SelfPublicGroupSelectData selfPublicGroupSelectData = (SelfPublicGroupSelectData) obj;
        return Intrinsics.areEqual(this.conversationId, selfPublicGroupSelectData.conversationId) && Intrinsics.areEqual(this.selectTime, selfPublicGroupSelectData.selectTime);
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.selectTime;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelfPublicGroupSelectData(conversationId=");
        sb.append(this.conversationId);
        sb.append(", selectTime=");
        sb.append(this.selectTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Long getSelectTime() {
        return this.selectTime;
    }

    public SelfPublicGroupSelectData(String str, Long l) {
        this.conversationId = str;
        this.selectTime = l;
    }
}
