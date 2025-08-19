package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content;

import X.C14S8;
import X.C18F1;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HistoryReceiveMoreRecommendCardDataItem implements InterfaceC2326081Fud {
    public static final C18F1 Companion = new Object() { // from class: X.18F1
    };

    @SerializedName("more_card")
    public final C14S8 card;

    @SerializedName("card_id_list")
    public final List<Long> cardIdList;

    @SerializedName("expand_num")
    public final Integer expandNum;

    @SerializedName("id")
    public final long id;

    public final HistoryReceiveMoreRecommendCardDataItem copy(C14S8 c14s8, List<Long> list, long j, Integer num) {
        return new HistoryReceiveMoreRecommendCardDataItem(c14s8, list, j, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryReceiveMoreRecommendCardDataItem)) {
            return false;
        }
        HistoryReceiveMoreRecommendCardDataItem historyReceiveMoreRecommendCardDataItem = (HistoryReceiveMoreRecommendCardDataItem) obj;
        return Intrinsics.areEqual(this.card, historyReceiveMoreRecommendCardDataItem.card) && Intrinsics.areEqual(this.cardIdList, historyReceiveMoreRecommendCardDataItem.cardIdList) && this.id == historyReceiveMoreRecommendCardDataItem.id && Intrinsics.areEqual(this.expandNum, historyReceiveMoreRecommendCardDataItem.expandNum);
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_more_recommend_msg";
    }

    public int hashCode() {
        C14S8 c14s8 = this.card;
        int iHashCode = (c14s8 == null ? 0 : c14s8.hashCode()) * 31;
        List<Long> list = this.cardIdList;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.id;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.expandNum;
        return i + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryReceiveMoreRecommendCardDataItem(card=");
        sb.append(this.card);
        sb.append(", cardIdList=");
        sb.append(this.cardIdList);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", expandNum=");
        sb.append(this.expandNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C14S8 getCard() {
        return this.card;
    }

    public final List<Long> getCardIdList() {
        return this.cardIdList;
    }

    public final Integer getExpandNum() {
        return this.expandNum;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public HistoryReceiveMoreRecommendCardDataItem() {
        this(null, null, 0L, null);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryReceiveMoreRecommendCardDataItem(C14S8 c14s8, List<Long> list, long j, Integer num) {
        this.card = c14s8;
        this.cardIdList = list;
        this.id = j;
        this.expandNum = num;
    }
}
