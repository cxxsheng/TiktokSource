package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import X.C0USD;
import X.C14S8;
import X.C18F0;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistoryChatCard {

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("feedback_tag")
    public final C18F0 feedbackTag;

    @SerializedName("leading_word")
    public final String leadingWord;

    @SerializedName("leading_word_index")
    public final Integer leadingWordIndex;

    @SerializedName("leading_word_type")
    public final Integer leadingWordType;

    @SerializedName("lynx_data")
    public final String lynxData;

    @SerializedName("more_card")
    public final C14S8 moreCard;

    @SerializedName("search_id")
    public final String searchId;

    @SerializedName("show_info")
    public final C0USD showInfo;

    @Deprecated(message = "废弃字段，后续不使用，融合需求全量后删除")
    public static /* synthetic */ void getLeadingWord$annotations() {
    }

    @Deprecated(message = "废弃字段，后续不使用，融合需求全量后删除")
    public static /* synthetic */ void getLeadingWordIndex$annotations() {
    }

    @Deprecated(message = "废弃字段，后续不使用，融合需求全量后删除")
    public static /* synthetic */ void getLeadingWordType$annotations() {
    }

    public final HistoryChatCard copy(String str, Integer num, String str2, String str3, Integer num2, Integer num3, C14S8 c14s8, C0USD c0usd, C18F0 c18f0, String str4) {
        return new HistoryChatCard(str, num, str2, str3, num2, num3, c14s8, c0usd, c18f0, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryChatCard)) {
            return false;
        }
        HistoryChatCard historyChatCard = (HistoryChatCard) obj;
        return Intrinsics.areEqual(this.lynxData, historyChatCard.lynxData) && Intrinsics.areEqual(this.cardType, historyChatCard.cardType) && Intrinsics.areEqual(this.searchId, historyChatCard.searchId) && Intrinsics.areEqual(this.leadingWord, historyChatCard.leadingWord) && Intrinsics.areEqual(this.leadingWordIndex, historyChatCard.leadingWordIndex) && Intrinsics.areEqual(this.leadingWordType, historyChatCard.leadingWordType) && Intrinsics.areEqual(this.moreCard, historyChatCard.moreCard) && Intrinsics.areEqual(this.showInfo, historyChatCard.showInfo) && Intrinsics.areEqual(this.feedbackTag, historyChatCard.feedbackTag) && Intrinsics.areEqual(this.cardId, historyChatCard.cardId);
    }

    public int hashCode() {
        String str = this.lynxData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.cardType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.searchId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leadingWord;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.leadingWordIndex;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.leadingWordType;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C14S8 c14s8 = this.moreCard;
        int iHashCode7 = (iHashCode6 + (c14s8 == null ? 0 : c14s8.hashCode())) * 31;
        C0USD c0usd = this.showInfo;
        int iHashCode8 = (iHashCode7 + (c0usd == null ? 0 : c0usd.hashCode())) * 31;
        C18F0 c18f0 = this.feedbackTag;
        int iHashCode9 = (iHashCode8 + (c18f0 == null ? 0 : c18f0.hashCode())) * 31;
        String str4 = this.cardId;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryChatCard(lynxData=");
        sb.append(this.lynxData);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(", leadingWord=");
        sb.append(this.leadingWord);
        sb.append(", leadingWordIndex=");
        sb.append(this.leadingWordIndex);
        sb.append(", leadingWordType=");
        sb.append(this.leadingWordType);
        sb.append(", moreCard=");
        sb.append(this.moreCard);
        sb.append(", showInfo=");
        sb.append(this.showInfo);
        sb.append(", feedbackTag=");
        sb.append(this.feedbackTag);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final C18F0 getFeedbackTag() {
        return this.feedbackTag;
    }

    public final String getLeadingWord() {
        return this.leadingWord;
    }

    public final Integer getLeadingWordIndex() {
        return this.leadingWordIndex;
    }

    public final Integer getLeadingWordType() {
        return this.leadingWordType;
    }

    public final String getLynxData() {
        return this.lynxData;
    }

    public final C14S8 getMoreCard() {
        return this.moreCard;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final C0USD getShowInfo() {
        return this.showInfo;
    }

    public HistoryChatCard() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public HistoryChatCard(String str, Integer num, String str2, String str3, Integer num2, Integer num3, C14S8 c14s8, C0USD c0usd, C18F0 c18f0, String str4) {
        this.lynxData = str;
        this.cardType = num;
        this.searchId = str2;
        this.leadingWord = str3;
        this.leadingWordIndex = num2;
        this.leadingWordType = num3;
        this.moreCard = c14s8;
        this.showInfo = c0usd;
        this.feedbackTag = c18f0;
        this.cardId = str4;
    }
}
