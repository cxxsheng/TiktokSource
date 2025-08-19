package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content;

import X.C2326101Fuf;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistoryReceiveCardDataItem implements InterfaceC2326081Fud {
    public static final C2326101Fuf Companion = new Object() { // from class: X.1Fuf
    };

    @SerializedName("card")
    public final HistoryChatCard card;

    @SerializedName("id")
    public final long id;

    public final HistoryReceiveCardDataItem copy(HistoryChatCard historyChatCard, long j) {
        return new HistoryReceiveCardDataItem(historyChatCard, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryReceiveCardDataItem)) {
            return false;
        }
        HistoryReceiveCardDataItem historyReceiveCardDataItem = (HistoryReceiveCardDataItem) obj;
        return Intrinsics.areEqual(this.card, historyReceiveCardDataItem.card) && this.id == historyReceiveCardDataItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_card_msg";
    }

    public int hashCode() {
        HistoryChatCard historyChatCard = this.card;
        int iHashCode = historyChatCard == null ? 0 : historyChatCard.hashCode();
        long j = this.id;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryReceiveCardDataItem(card=");
        sb.append(this.card);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HistoryChatCard getCard() {
        return this.card;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public HistoryReceiveCardDataItem() {
        this(null, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryReceiveCardDataItem(HistoryChatCard historyChatCard, long j) {
        this.card = historyChatCard;
        this.id = j;
    }
}
