package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChatBubbleSetResponse extends BaseResponse {

    @SerializedName("source")
    public Integer a;

    @SerializedName("expire_time")
    public Long b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatBubbleSetResponse)) {
            return false;
        }
        ChatBubbleSetResponse chatBubbleSetResponse = (ChatBubbleSetResponse) obj;
        return Intrinsics.areEqual(this.a, chatBubbleSetResponse.a) && Intrinsics.areEqual(this.b, chatBubbleSetResponse.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBubbleSetResponse(source=");
        sb.append(this.a);
        sb.append(", expireTime=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LJJLIIIJLJLI() {
        return this.b;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public ChatBubbleSetResponse() {
        this(null, null);
    }

    public ChatBubbleSetResponse(Integer num, Long l) {
        this.a = num;
        this.b = l;
    }
}
