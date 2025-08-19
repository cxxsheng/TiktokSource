package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import java.util.Map;

/* loaded from: classes20.dex */
public final class SearchAiHistoryModelExt {

    @SerializedName("client_server_extra")
    public String clientServerExtra;

    @SerializedName("is_answer_empty")
    public Boolean isAnswerEmpty;

    @SerializedName("renderStatusMap")
    public Map<String, String> renderStatusMap;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("search_source")
    public String searchSource;

    @SerializedName("send_query_type")
    public Type sendQueryType;

    public final String getClientServerExtra() {
        return this.clientServerExtra;
    }

    public final Map<String, String> getRenderStatusMap() {
        return this.renderStatusMap;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchSource() {
        return this.searchSource;
    }

    public final Type getSendQueryType() {
        return this.sendQueryType;
    }

    public final Boolean isAnswerEmpty() {
        return this.isAnswerEmpty;
    }

    public final void setAnswerEmpty(Boolean bool) {
        this.isAnswerEmpty = bool;
    }

    public final void setClientServerExtra(String str) {
        this.clientServerExtra = str;
    }

    public final void setRenderStatusMap(Map<String, String> map) {
        this.renderStatusMap = map;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSearchSource(String str) {
        this.searchSource = str;
    }

    public final void setSendQueryType(Type type) {
        this.sendQueryType = type;
    }
}
