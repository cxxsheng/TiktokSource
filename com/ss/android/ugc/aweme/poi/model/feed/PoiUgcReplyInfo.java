package com.ss.android.ugc.aweme.poi.model.feed;

import X.C1079070e4s;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PoiUgcReplyInfo implements Serializable {
    public static final C1079070e4s Companion = new Object() { // from class: X.0e4s
    };
    public static final long serialVersionUID = 1;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("reply_id")
    public final Long replyId;

    @SerializedName("reply_type")
    public final int replyType;

    public final PoiUgcReplyInfo copy(Long l, int i, String str) {
        return new PoiUgcReplyInfo(l, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUgcReplyInfo)) {
            return false;
        }
        PoiUgcReplyInfo poiUgcReplyInfo = (PoiUgcReplyInfo) obj;
        return Intrinsics.areEqual(this.replyId, poiUgcReplyInfo.replyId) && this.replyType == poiUgcReplyInfo.replyType && Intrinsics.areEqual(this.content, poiUgcReplyInfo.content);
    }

    public int hashCode() {
        Long l = this.replyId;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + this.replyType) * 31;
        String str = this.content;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcReplyInfo(replyId=");
        sb.append(this.replyId);
        sb.append(", replyType=");
        sb.append(this.replyType);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final Long getReplyId() {
        return this.replyId;
    }

    public final int getReplyType() {
        return this.replyType;
    }

    public PoiUgcReplyInfo() {
        this(null, 0, null);
    }

    public PoiUgcReplyInfo(Long l, int i, String str) {
        this.replyId = l;
        this.replyType = i;
        this.content = str;
    }
}
