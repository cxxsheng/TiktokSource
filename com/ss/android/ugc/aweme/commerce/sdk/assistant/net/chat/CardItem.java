package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CardItem {

    @SerializedName("card_data")
    public final String cardData;

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("lynx_data")
    public final String lynxData;

    @SerializedName("search_id")
    public final String searchId;

    @SerializedName("status")
    public final Integer status;

    public final CardItem copy(Integer num, String str, String str2, String str3, String str4, Integer num2) {
        return new CardItem(num, str, str2, str3, str4, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardItem)) {
            return false;
        }
        CardItem cardItem = (CardItem) obj;
        return Intrinsics.areEqual(this.cardType, cardItem.cardType) && Intrinsics.areEqual(this.lynxData, cardItem.lynxData) && Intrinsics.areEqual(this.cardData, cardItem.cardData) && Intrinsics.areEqual(this.searchId, cardItem.searchId) && Intrinsics.areEqual(this.cardId, cardItem.cardId) && Intrinsics.areEqual(this.status, cardItem.status);
    }

    public int hashCode() {
        Integer num = this.cardType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.lynxData;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardData;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.status;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardItem(cardType=");
        sb.append(this.cardType);
        sb.append(", lynxData=");
        sb.append(this.lynxData);
        sb.append(", cardData=");
        sb.append(this.cardData);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardData() {
        return this.cardData;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final String getLynxData() {
        return this.lynxData;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public CardItem() {
        this(null, null, null, null, null, null);
    }

    public CardItem(Integer num, String str, String str2, String str3, String str4, Integer num2) {
        this.cardType = num;
        this.lynxData = str;
        this.cardData = str2;
        this.searchId = str3;
        this.cardId = str4;
        this.status = num2;
    }
}
