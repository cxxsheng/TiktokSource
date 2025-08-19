package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content;

import X.C18F0;
import X.C21294618Ez;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HistoryReceiveFeedbackCardDataItem implements InterfaceC2326081Fud {
    public static final C21294618Ez Companion = new Object() { // from class: X.18Ez
    };

    @SerializedName("feedback_card")
    public final C18F0 card;

    @SerializedName("id")
    public final long id;

    public final HistoryReceiveFeedbackCardDataItem copy(C18F0 c18f0, long j) {
        return new HistoryReceiveFeedbackCardDataItem(c18f0, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryReceiveFeedbackCardDataItem)) {
            return false;
        }
        HistoryReceiveFeedbackCardDataItem historyReceiveFeedbackCardDataItem = (HistoryReceiveFeedbackCardDataItem) obj;
        return Intrinsics.areEqual(this.card, historyReceiveFeedbackCardDataItem.card) && this.id == historyReceiveFeedbackCardDataItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_feedback_msg";
    }

    public int hashCode() {
        C18F0 c18f0 = this.card;
        int iHashCode = c18f0 == null ? 0 : c18f0.hashCode();
        long j = this.id;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryReceiveFeedbackCardDataItem(card=");
        sb.append(this.card);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C18F0 getCard() {
        return this.card;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public HistoryReceiveFeedbackCardDataItem() {
        this(null, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryReceiveFeedbackCardDataItem(C18F0 c18f0, long j) {
        this.card = c18f0;
        this.id = j;
    }
}
