package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import X.C2326141Fuj;
import X.InterfaceC2326081Fud;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistorySendTextItem implements InterfaceC2326081Fud {
    public static final C2326141Fuj Companion = new Object() { // from class: X.1Fuj
    };

    @SerializedName("conversation_id")
    public final String conversationId;

    @SerializedName("extra_params")
    public final Map<String, Object> extraParams;

    @SerializedName("id")
    public final long id;

    @SerializedName("query_text")
    public final String queryText;

    @SerializedName("query_text_id")
    public final String queryTextId;

    @SerializedName("query_type")
    public final String queryType;

    @SerializedName("raw_query")
    public final String rawQuery;

    @SerializedName("server_message_id")
    public final String serverMessageId;

    public final HistorySendTextItem copy(String str, String str2, String str3, String str4, Map<String, ? extends Object> map, String str5, String str6, long j) {
        return new HistorySendTextItem(str, str2, str3, str4, map, str5, str6, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistorySendTextItem)) {
            return false;
        }
        HistorySendTextItem historySendTextItem = (HistorySendTextItem) obj;
        return Intrinsics.areEqual(this.rawQuery, historySendTextItem.rawQuery) && Intrinsics.areEqual(this.queryText, historySendTextItem.queryText) && Intrinsics.areEqual(this.queryType, historySendTextItem.queryType) && Intrinsics.areEqual(this.queryTextId, historySendTextItem.queryTextId) && Intrinsics.areEqual(this.extraParams, historySendTextItem.extraParams) && Intrinsics.areEqual(this.serverMessageId, historySendTextItem.serverMessageId) && Intrinsics.areEqual(this.conversationId, historySendTextItem.conversationId) && this.id == historySendTextItem.id;
    }

    @Override // X.InterfaceC2326081Fud
    public String getMessageType() {
        return "send_text";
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
        Map<String, Object> map = this.extraParams;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.serverMessageId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.conversationId;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        long j = this.id;
        return iHashCode7 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistorySendTextItem(rawQuery=");
        sb.append(this.rawQuery);
        sb.append(", queryText=");
        sb.append(this.queryText);
        sb.append(", queryType=");
        sb.append(this.queryType);
        sb.append(", queryTextId=");
        sb.append(this.queryTextId);
        sb.append(", extraParams=");
        sb.append(this.extraParams);
        sb.append(", serverMessageId=");
        sb.append(this.serverMessageId);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Map<String, Object> getExtraParams() {
        return this.extraParams;
    }

    @Override // X.InterfaceC2326081Fud
    public long getId() {
        return this.id;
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

    public final String getServerMessageId() {
        return this.serverMessageId;
    }

    public HistorySendTextItem() {
        this(null, null, null, null, null, null, null, 0L);
    }

    @Override // X.InterfaceC2326081Fud
    public String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public HistorySendTextItem(String str, String str2, String str3, String str4, Map<String, ? extends Object> map, String str5, String str6, long j) {
        this.rawQuery = str;
        this.queryText = str2;
        this.queryType = str3;
        this.queryTextId = str4;
        this.extraParams = map;
        this.serverMessageId = str5;
        this.conversationId = str6;
        this.id = j;
    }
}
