package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GetDynamicStrategyRequest implements Serializable {

    @SerializedName("actionbar_request")
    public DynamicAcbRequest actionbarRequest;

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_short_id")
    public long conversationShortId;

    @SerializedName("feature_panel_request")
    public DynamicFeaturePanelRequest featurePanelRequest;

    public final DynamicAcbRequest getActionbarRequest() {
        return this.actionbarRequest;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getConversationShortId() {
        return this.conversationShortId;
    }

    public final DynamicFeaturePanelRequest getFeaturePanelRequest() {
        return this.featurePanelRequest;
    }

    public final void setActionbarRequest(DynamicAcbRequest dynamicAcbRequest) {
        this.actionbarRequest = dynamicAcbRequest;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationShortId(long j) {
        this.conversationShortId = j;
    }

    public final void setFeaturePanelRequest(DynamicFeaturePanelRequest dynamicFeaturePanelRequest) {
        this.featurePanelRequest = dynamicFeaturePanelRequest;
    }
}
