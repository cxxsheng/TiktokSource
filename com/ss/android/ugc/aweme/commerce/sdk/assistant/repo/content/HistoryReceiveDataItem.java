package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import X.C2324951Fso;
import X.InterfaceC2326081Fud;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistoryReceiveDataItem implements InterfaceC2326081Fud {
    public static final C2324951Fso Companion = new Object() { // from class: X.1Fso
    };

    @SerializedName("card_info")
    public final List<HistoryChatCard> cardInfoList;

    @SerializedName("conversation_id")
    public final String conversationId;

    @SerializedName("duration")
    public final Long duration;

    @SerializedName("id")
    public final long id;

    @SerializedName("is_complete")
    public final boolean isComplete;

    @SerializedName("more_data")
    public final HistoryChatMoreData moreData;

    @SerializedName("msg_query_id")
    public final String msgQueryId;

    @SerializedName("query_text")
    public final String queryText;

    @SerializedName("query_text_id")
    public final String queryTextId;

    @SerializedName("query_type")
    public final String queryType;

    @SerializedName("raw_query")
    public final String rawQuery;

    @SerializedName("search_result_from")
    public final String searchResultFrom;

    @SerializedName("search_result_type")
    public final String searchResultType;

    @SerializedName("server_message_id")
    public final String serverMessageId;

    @SerializedName("strategy_type")
    public final String strategyType;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_pos")
    public final Integer textPos;

    public final HistoryReceiveDataItem copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, Long l, String str11, Integer num, List<HistoryChatCard> list, HistoryChatMoreData historyChatMoreData, long j) {
        return new HistoryReceiveDataItem(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, z, l, str11, num, list, historyChatMoreData, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryReceiveDataItem)) {
            return false;
        }
        HistoryReceiveDataItem historyReceiveDataItem = (HistoryReceiveDataItem) obj;
        return Intrinsics.areEqual(this.rawQuery, historyReceiveDataItem.rawQuery) && Intrinsics.areEqual(this.queryText, historyReceiveDataItem.queryText) && Intrinsics.areEqual(this.queryType, historyReceiveDataItem.queryType) && Intrinsics.areEqual(this.queryTextId, historyReceiveDataItem.queryTextId) && Intrinsics.areEqual(this.msgQueryId, historyReceiveDataItem.msgQueryId) && Intrinsics.areEqual(this.searchResultFrom, historyReceiveDataItem.searchResultFrom) && Intrinsics.areEqual(this.searchResultType, historyReceiveDataItem.searchResultType) && Intrinsics.areEqual(this.serverMessageId, historyReceiveDataItem.serverMessageId) && Intrinsics.areEqual(this.strategyType, historyReceiveDataItem.strategyType) && Intrinsics.areEqual(this.conversationId, historyReceiveDataItem.conversationId) && this.isComplete == historyReceiveDataItem.isComplete && Intrinsics.areEqual(this.duration, historyReceiveDataItem.duration) && Intrinsics.areEqual(this.text, historyReceiveDataItem.text) && Intrinsics.areEqual(this.textPos, historyReceiveDataItem.textPos) && Intrinsics.areEqual(this.cardInfoList, historyReceiveDataItem.cardInfoList) && Intrinsics.areEqual(this.moreData, historyReceiveDataItem.moreData) && this.id == historyReceiveDataItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "receive_chat_msg";
    }

    public int hashCode() {
        String str = this.rawQuery;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.queryText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.queryType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.queryTextId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.msgQueryId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.searchResultFrom;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.searchResultType;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.serverMessageId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.strategyType;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.conversationId;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + (this.isComplete ? 1231 : 1237)) * 31;
        Long l = this.duration;
        int iHashCode11 = (iHashCode10 + (l == null ? 0 : l.hashCode())) * 31;
        String str11 = this.text;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num = this.textPos;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        List<HistoryChatCard> list = this.cardInfoList;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        HistoryChatMoreData historyChatMoreData = this.moreData;
        int iHashCode15 = (iHashCode14 + (historyChatMoreData != null ? historyChatMoreData.hashCode() : 0)) * 31;
        long j = this.id;
        return iHashCode15 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "HistoryReceiveDataItem(rawQuery=" + this.rawQuery + ", queryText=" + this.queryText + ", queryType=" + this.queryType + ", queryTextId=" + this.queryTextId + ", msgQueryId=" + this.msgQueryId + ", searchResultFrom=" + this.searchResultFrom + ", searchResultType=" + this.searchResultType + ", serverMessageId=" + this.serverMessageId + ", strategyType=" + this.strategyType + ", conversationId=" + this.conversationId + ", isComplete=" + this.isComplete + ", duration=" + this.duration + ", text=" + this.text + ", textPos=" + this.textPos + ", cardInfoList=" + this.cardInfoList + ", moreData=" + this.moreData + ", id=" + this.id + ')';
    }

    public final List<HistoryChatCard> getCardInfoList() {
        return this.cardInfoList;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Long getDuration() {
        return this.duration;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
    }

    public final HistoryChatMoreData getMoreData() {
        return this.moreData;
    }

    public final String getMsgQueryId() {
        return this.msgQueryId;
    }

    public final String getQueryText() {
        return this.queryText;
    }

    public final String getQueryTextId() {
        return this.queryTextId;
    }

    public final String getQueryType() {
        return this.queryType;
    }

    public final String getRawQuery() {
        return this.rawQuery;
    }

    public final String getSearchResultFrom() {
        return this.searchResultFrom;
    }

    public final String getSearchResultType() {
        return this.searchResultType;
    }

    public final String getServerMessageId() {
        return this.serverMessageId;
    }

    public final String getStrategyType() {
        return this.strategyType;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTextPos() {
        return this.textPos;
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public HistoryReceiveDataItem() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistoryReceiveDataItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, Long l, String str11, Integer num, List<HistoryChatCard> list, HistoryChatMoreData historyChatMoreData, long j) {
        this.rawQuery = str;
        this.queryText = str2;
        this.queryType = str3;
        this.queryTextId = str4;
        this.msgQueryId = str5;
        this.searchResultFrom = str6;
        this.searchResultType = str7;
        this.serverMessageId = str8;
        this.strategyType = str9;
        this.conversationId = str10;
        this.isComplete = z;
        this.duration = l;
        this.text = str11;
        this.textPos = num;
        this.cardInfoList = list;
        this.moreData = historyChatMoreData;
        this.id = j;
    }
}
