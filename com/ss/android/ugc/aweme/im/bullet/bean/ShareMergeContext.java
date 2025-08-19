package com.ss.android.ugc.aweme.im.bullet.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeContext {

    @SerializedName("is_share_merge")
    public final boolean isShareMerge;

    @SerializedName("msg_id")
    public final long msgId;

    @SerializedName("origin_share_merge_msg_id")
    public final Long originShareMergeMsgId;

    @SerializedName("share_merge_conversation_id")
    public final String shareMergeConversationId;

    public final ShareMergeContext copy(long j, String str, boolean z, Long l) {
        return new ShareMergeContext(j, str, z, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMergeContext)) {
            return false;
        }
        ShareMergeContext shareMergeContext = (ShareMergeContext) obj;
        return this.msgId == shareMergeContext.msgId && Intrinsics.areEqual(this.shareMergeConversationId, shareMergeContext.shareMergeConversationId) && this.isShareMerge == shareMergeContext.isShareMerge && Intrinsics.areEqual(this.originShareMergeMsgId, shareMergeContext.originShareMergeMsgId);
    }

    public int hashCode() {
        long j = this.msgId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.shareMergeConversationId;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.isShareMerge ? 1231 : 1237)) * 31;
        Long l = this.originShareMergeMsgId;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMergeContext(msgId=");
        sb.append(this.msgId);
        sb.append(", shareMergeConversationId=");
        sb.append(this.shareMergeConversationId);
        sb.append(", isShareMerge=");
        sb.append(this.isShareMerge);
        sb.append(", originShareMergeMsgId=");
        sb.append(this.originShareMergeMsgId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final Long getOriginShareMergeMsgId() {
        return this.originShareMergeMsgId;
    }

    public final String getShareMergeConversationId() {
        return this.shareMergeConversationId;
    }

    public final boolean isShareMerge() {
        return this.isShareMerge;
    }

    public ShareMergeContext() {
        this(0L, null, false, null);
    }

    public ShareMergeContext(long j, String str, boolean z, Long l) {
        this.msgId = j;
        this.shareMergeConversationId = str;
        this.isShareMerge = z;
        this.originShareMergeMsgId = l;
    }
}
