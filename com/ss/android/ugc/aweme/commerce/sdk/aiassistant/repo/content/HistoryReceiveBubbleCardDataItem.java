package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content;

import X.C0USD;
import X.C21294218Ev;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HistoryReceiveBubbleCardDataItem implements InterfaceC2326081Fud {
    public static final C21294218Ev Companion = new Object() { // from class: X.18Ev
    };

    @SerializedName("bubble_card")
    public final C0USD card;

    @SerializedName("id")
    public final long id;

    public final HistoryReceiveBubbleCardDataItem copy(C0USD c0usd, long j) {
        return new HistoryReceiveBubbleCardDataItem(c0usd, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryReceiveBubbleCardDataItem)) {
            return false;
        }
        HistoryReceiveBubbleCardDataItem historyReceiveBubbleCardDataItem = (HistoryReceiveBubbleCardDataItem) obj;
        return Intrinsics.areEqual(this.card, historyReceiveBubbleCardDataItem.card) && this.id == historyReceiveBubbleCardDataItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_bubble_msg";
    }

    public int hashCode() {
        C0USD c0usd = this.card;
        int iHashCode = c0usd == null ? 0 : c0usd.hashCode();
        long j = this.id;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryReceiveBubbleCardDataItem(card=");
        sb.append(this.card);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0USD getCard() {
        return this.card;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public HistoryReceiveBubbleCardDataItem() {
        this(null, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryReceiveBubbleCardDataItem(C0USD c0usd, long j) {
        this.card = c0usd;
        this.id = j;
    }
}
