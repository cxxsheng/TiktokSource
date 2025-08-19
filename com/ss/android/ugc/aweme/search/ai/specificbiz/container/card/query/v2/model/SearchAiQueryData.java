package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model;

import X.C1207320hPj;
import X.InterfaceC1204960hLv;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchAiQueryData extends C1207320hPj implements Serializable, InterfaceC1204960hLv {

    @SerializedName("conversation_id")
    public String _conversationId;
    public transient AiCardClientDataHolder a;
    public transient boolean b;

    @SerializedName("bubble_info")
    public AiQueryBubbleInfo bubbleInfo = new AiQueryBubbleInfo();

    @Override // X.InterfaceC1204960hLv
    public boolean isUseClientStyle() {
        return false;
    }

    @Override // X.InterfaceC1204960hLv
    public void setConversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
    }

    public void setSaveHistory(int i) {
    }

    @Override // X.InterfaceC1204960hLv
    public void setUseClientStyle(boolean z) {
    }

    public final AiQueryBubbleInfo getBubbleInfo() {
        return this.bubbleInfo;
    }

    @Override // X.InterfaceC1204960hLv
    public String getConversationId() {
        return this._conversationId;
    }

    public final AiCardClientDataHolder getLocalData() {
        return this.a;
    }

    public final boolean isSelected() {
        return this.b;
    }

    @Override // X.InterfaceC1204960hLv
    public Boolean checkIsFold() {
        return isFold();
    }

    @Override // X.InterfaceC1204960hLv
    public String obtainFoldId() {
        return getFoldId();
    }

    @Override // X.InterfaceC1204960hLv
    public boolean needSaveHistory() {
        Integer needSaveHistory = getNeedSaveHistory();
        if (needSaveHistory != null && needSaveHistory.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1204960hLv
    public AiConversationSearchInfo getConversationInfo() {
        String conversationId;
        Integer conversationRank;
        String searchId;
        AiConversationSearchInfo aiConversationSearchInfo = new AiConversationSearchInfo();
        AiQueryBubbleInfo aiQueryBubbleInfo = this.bubbleInfo;
        String str = null;
        if (aiQueryBubbleInfo != null) {
            conversationId = aiQueryBubbleInfo.getConversationId();
        } else {
            conversationId = null;
        }
        aiConversationSearchInfo.setConversationId(conversationId);
        AiQueryBubbleInfo aiQueryBubbleInfo2 = this.bubbleInfo;
        if (aiQueryBubbleInfo2 != null) {
            conversationRank = aiQueryBubbleInfo2.getConversationRank();
        } else {
            conversationRank = null;
        }
        aiConversationSearchInfo.setConversationRank(conversationRank);
        AiQueryBubbleInfo aiQueryBubbleInfo3 = this.bubbleInfo;
        if (aiQueryBubbleInfo3 != null && (searchId = aiQueryBubbleInfo3.getSearchId()) != null) {
            str = searchId;
        } else {
            AiCardClientDataHolder aiCardClientDataHolder = this.a;
            if (aiCardClientDataHolder != null) {
                str = aiCardClientDataHolder.c;
            }
        }
        aiConversationSearchInfo.setSearchId(str);
        return aiConversationSearchInfo;
    }

    public final void setBubbleInfo(AiQueryBubbleInfo aiQueryBubbleInfo) {
        this.bubbleInfo = aiQueryBubbleInfo;
    }

    @Override // X.InterfaceC1204960hLv
    public void setConversationId(String str) {
        this._conversationId = str;
    }

    public final void setLocalData(AiCardClientDataHolder aiCardClientDataHolder) {
        this.a = aiCardClientDataHolder;
    }

    public final void setSelected(boolean z) {
        this.b = z;
    }

    @Override // X.C1207320hPj, X.InterfaceC1204960hLv
    public void updateIsFold(boolean z) {
        super.updateIsFold(z);
    }
}
