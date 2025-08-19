package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAIData implements Serializable {

    @SerializedName("copilot_data")
    public AiCopilotData copilotData;

    @SerializedName("is_ai_deep_mode")
    public boolean isAiDeepMode;

    @SerializedName("need_ai_search_real_time_req")
    public boolean needAiSearchRealtimeReq;

    @SerializedName("ai_search_real_time_req")
    public Map<String, Object> realTimeReq;

    @SerializedName("top_tips_data")
    public TopTipsData topTipsData;

    @SerializedName("jump_schema")
    public String jumpSchema = "";

    @SerializedName("text_click_schema")
    public String textClickSchema = "";

    public final AiCopilotData getCopilotData() {
        return this.copilotData;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final boolean getNeedAiSearchRealtimeReq() {
        return this.needAiSearchRealtimeReq;
    }

    public final Map<String, Object> getRealTimeReq() {
        return this.realTimeReq;
    }

    public final String getTextClickSchema() {
        return this.textClickSchema;
    }

    public final TopTipsData getTopTipsData() {
        return this.topTipsData;
    }

    public final boolean isAiDeepMode() {
        return this.isAiDeepMode;
    }

    public final void setAiDeepMode(boolean z) {
        this.isAiDeepMode = z;
    }

    public final void setCopilotData(AiCopilotData aiCopilotData) {
        this.copilotData = aiCopilotData;
    }

    public final void setNeedAiSearchRealtimeReq(boolean z) {
        this.needAiSearchRealtimeReq = z;
    }

    public final void setRealTimeReq(Map<String, Object> map) {
        this.realTimeReq = map;
    }

    public final void setTopTipsData(TopTipsData topTipsData) {
        this.topTipsData = topTipsData;
    }

    public final void setJumpSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpSchema = str;
    }

    public final void setTextClickSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.textClickSchema = str;
    }
}
