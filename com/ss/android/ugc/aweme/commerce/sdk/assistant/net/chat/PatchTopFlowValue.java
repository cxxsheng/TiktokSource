package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PatchTopFlowValue {

    @SerializedName("top_flow")
    public final Card card;

    public final PatchTopFlowValue copy(Card card) {
        return new PatchTopFlowValue(card);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PatchTopFlowValue) && Intrinsics.areEqual(this.card, ((PatchTopFlowValue) obj).card);
    }

    public int hashCode() {
        Card card = this.card;
        if (card == null) {
            return 0;
        }
        return card.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchTopFlowValue(card=");
        sb.append(this.card);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Card getCard() {
        return this.card;
    }

    public PatchTopFlowValue() {
        this(null);
    }

    public PatchTopFlowValue(Card card) {
        this.card = card;
    }
}
