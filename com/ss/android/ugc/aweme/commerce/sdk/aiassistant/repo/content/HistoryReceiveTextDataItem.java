package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content;

import X.C2326111Fug;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistoryReceiveTextDataItem implements InterfaceC2326081Fud {
    public static final C2326111Fug Companion = new Object() { // from class: X.1Fug
    };

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("id")
    public final long id;

    @SerializedName("limit_line")
    public final Integer limitLine;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_pos")
    public final Integer textPos;

    public final HistoryReceiveTextDataItem copy(String str, Integer num, long j, String str2, Integer num2) {
        return new HistoryReceiveTextDataItem(str, num, j, str2, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryReceiveTextDataItem)) {
            return false;
        }
        HistoryReceiveTextDataItem historyReceiveTextDataItem = (HistoryReceiveTextDataItem) obj;
        return Intrinsics.areEqual(this.text, historyReceiveTextDataItem.text) && Intrinsics.areEqual(this.textPos, historyReceiveTextDataItem.textPos) && this.id == historyReceiveTextDataItem.id && Intrinsics.areEqual(this.cardId, historyReceiveTextDataItem.cardId) && Intrinsics.areEqual(this.limitLine, historyReceiveTextDataItem.limitLine);
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_text_msg";
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.textPos;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        long j = this.id;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.cardId;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.limitLine;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryReceiveTextDataItem(text=");
        sb.append(this.text);
        sb.append(", textPos=");
        sb.append(this.textPos);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(", limitLine=");
        sb.append(this.limitLine);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardId() {
        return this.cardId;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public final Integer getLimitLine() {
        return this.limitLine;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTextPos() {
        return this.textPos;
    }

    public HistoryReceiveTextDataItem() {
        this(null, null, 0L, null, null);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryReceiveTextDataItem(String str, Integer num, long j, String str2, Integer num2) {
        this.text = str;
        this.textPos = num;
        this.id = j;
        this.cardId = str2;
        this.limitLine = num2;
    }
}
