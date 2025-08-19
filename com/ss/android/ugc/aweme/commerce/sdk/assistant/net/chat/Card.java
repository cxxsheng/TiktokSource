package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import X.C0USC;
import X.C14QB;
import X.C959450axw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class Card {

    @SerializedName("card_list")
    public final List<CardItem> cardList;

    @SerializedName("feedback_tag")
    public final C959450axw feedbackTag;

    @SerializedName("more_info")
    public final C14QB moreCard;

    @SerializedName("show_info")
    public final C0USC showInfo;

    public final Card copy(List<CardItem> list, C14QB c14qb, C959450axw c959450axw, C0USC c0usc) {
        return new Card(list, c14qb, c959450axw, c0usc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Card)) {
            return false;
        }
        Card card = (Card) obj;
        return Intrinsics.areEqual(this.cardList, card.cardList) && Intrinsics.areEqual(this.moreCard, card.moreCard) && Intrinsics.areEqual(this.feedbackTag, card.feedbackTag) && Intrinsics.areEqual(this.showInfo, card.showInfo);
    }

    public int hashCode() {
        List<CardItem> list = this.cardList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C14QB c14qb = this.moreCard;
        int iHashCode2 = (iHashCode + (c14qb == null ? 0 : c14qb.hashCode())) * 31;
        C959450axw c959450axw = this.feedbackTag;
        int iHashCode3 = (iHashCode2 + (c959450axw == null ? 0 : c959450axw.hashCode())) * 31;
        C0USC c0usc = this.showInfo;
        return iHashCode3 + (c0usc != null ? c0usc.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Card(cardList=");
        sb.append(this.cardList);
        sb.append(", moreCard=");
        sb.append(this.moreCard);
        sb.append(", feedbackTag=");
        sb.append(this.feedbackTag);
        sb.append(", showInfo=");
        sb.append(this.showInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CardItem> getCardList() {
        return this.cardList;
    }

    public final C959450axw getFeedbackTag() {
        return this.feedbackTag;
    }

    public final C14QB getMoreCard() {
        return this.moreCard;
    }

    public final C0USC getShowInfo() {
        return this.showInfo;
    }

    public Card() {
        this(null, null, null, null);
    }

    public Card(List<CardItem> list, C14QB c14qb, C959450axw c959450axw, C0USC c0usc) {
        this.cardList = list;
        this.moreCard = c14qb;
        this.feedbackTag = c959450axw;
        this.showInfo = c0usc;
    }
}
