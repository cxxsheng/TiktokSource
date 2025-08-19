package com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EnterpriseConnectionCancellationRequest implements Serializable {

    @SerializedName("douyin_conversation_id")
    public final String conversationId;

    public final EnterpriseConnectionCancellationRequest copy(String str) {
        return new EnterpriseConnectionCancellationRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EnterpriseConnectionCancellationRequest) && Intrinsics.areEqual(this.conversationId, ((EnterpriseConnectionCancellationRequest) obj).conversationId);
    }

    public int hashCode() {
        String str = this.conversationId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseConnectionCancellationRequest(conversationId=");
        sb.append(this.conversationId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public EnterpriseConnectionCancellationRequest() {
        this(null);
    }

    public EnterpriseConnectionCancellationRequest(String str) {
        this.conversationId = str;
    }
}
