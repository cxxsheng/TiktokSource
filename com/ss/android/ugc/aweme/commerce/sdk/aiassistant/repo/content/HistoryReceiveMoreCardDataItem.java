package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content;

import X.C21294318Ew;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatMoreData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HistoryReceiveMoreCardDataItem implements InterfaceC2326081Fud {
    public static final C21294318Ew Companion = new Object() { // from class: X.18Ew
    };

    @SerializedName("more_card")
    public final HistoryChatMoreData card;

    @SerializedName("id")
    public final long id;

    public final HistoryReceiveMoreCardDataItem copy(HistoryChatMoreData historyChatMoreData, long j) {
        return new HistoryReceiveMoreCardDataItem(historyChatMoreData, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryReceiveMoreCardDataItem)) {
            return false;
        }
        HistoryReceiveMoreCardDataItem historyReceiveMoreCardDataItem = (HistoryReceiveMoreCardDataItem) obj;
        return Intrinsics.areEqual(this.card, historyReceiveMoreCardDataItem.card) && this.id == historyReceiveMoreCardDataItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_more_msg";
    }

    public int hashCode() {
        HistoryChatMoreData historyChatMoreData = this.card;
        int iHashCode = historyChatMoreData == null ? 0 : historyChatMoreData.hashCode();
        long j = this.id;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryReceiveMoreCardDataItem(card=");
        sb.append(this.card);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HistoryChatMoreData getCard() {
        return this.card;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public HistoryReceiveMoreCardDataItem() {
        this(null, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryReceiveMoreCardDataItem(HistoryChatMoreData historyChatMoreData, long j) {
        this.card = historyChatMoreData;
        this.id = j;
    }
}
