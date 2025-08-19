package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FoldGroupBox {
    public Conversation LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FoldGroupBox) && Intrinsics.areEqual(this.LIZ, ((FoldGroupBox) obj).LIZ);
    }

    public final int hashCode() {
        Conversation conversation = this.LIZ;
        if (conversation == null) {
            return 0;
        }
        return conversation.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldGroupBox(latestConversation=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FoldGroupBox(Conversation conversation) {
        this.LIZ = conversation;
    }
}
