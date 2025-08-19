package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble;

import X.C1748170vU4;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ChatBubbleDetailResponseParams extends BaseResponse {

    @SerializedName("user_current_bubble")
    public C1748170vU4 a;

    @SerializedName("bubble_list")
    public List<C1748170vU4> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatBubbleDetailResponseParams)) {
            return false;
        }
        ChatBubbleDetailResponseParams chatBubbleDetailResponseParams = (ChatBubbleDetailResponseParams) obj;
        return Intrinsics.areEqual(this.a, chatBubbleDetailResponseParams.a) && Intrinsics.areEqual(this.b, chatBubbleDetailResponseParams.b);
    }

    public final int hashCode() {
        C1748170vU4 c1748170vU4 = this.a;
        int iHashCode = (c1748170vU4 == null ? 0 : c1748170vU4.hashCode()) * 31;
        List<C1748170vU4> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBubbleDetailResponseParams(userCurrentBubble=");
        sb.append(this.a);
        sb.append(", bubbleList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1748170vU4> LJJLIIIJLJLI() {
        return this.b;
    }

    public ChatBubbleDetailResponseParams() {
        this(null, null);
    }

    public ChatBubbleDetailResponseParams(C1748170vU4 c1748170vU4, List<C1748170vU4> list) {
        this.a = c1748170vU4;
        this.b = list;
    }
}
