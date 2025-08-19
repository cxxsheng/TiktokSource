package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data;

import X.C1207320hPj;
import X.InterfaceC1204960hLv;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiVideoCardInfo extends C1207320hPj implements Serializable, QModel, InterfaceC1204960hLv {

    @SerializedName("conversation_id")
    public String _conversationId;

    @SerializedName("conversation_info")
    public AiConversationSearchInfo _conversationInfo;

    @SerializedName("aweme_info")
    public final Aweme aweme;
    public Boolean isPassVideoSecurityCheck;

    @SerializedName("search_id")
    public final String searchId;

    @Override // X.InterfaceC1204960hLv
    public boolean isUseClientStyle() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    @Override // X.InterfaceC1204960hLv
    public void setUseClientStyle(boolean z) {
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    @Override // X.InterfaceC1204960hLv
    public AiConversationSearchInfo getConversationInfo() {
        return this._conversationInfo;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String get_conversationId() {
        return this._conversationId;
    }

    public final AiConversationSearchInfo get_conversationInfo() {
        return this._conversationInfo;
    }

    public final Boolean isPassVideoSecurityCheck() {
        return this.isPassVideoSecurityCheck;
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
    public String getConversationId() {
        AiConversationSearchInfo aiConversationSearchInfo = this._conversationInfo;
        if (aiConversationSearchInfo != null) {
            return aiConversationSearchInfo.getConversationId();
        }
        return null;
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
    public void setConversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
        this._conversationInfo = aiConversationSearchInfo;
    }

    public final void setPassVideoSecurityCheck(Boolean bool) {
        this.isPassVideoSecurityCheck = bool;
    }

    public final void set_conversationId(String str) {
        this._conversationId = str;
    }

    public final void set_conversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
        this._conversationInfo = aiConversationSearchInfo;
    }

    @Override // X.C1207320hPj, X.InterfaceC1204960hLv
    public void updateIsFold(boolean z) {
        super.updateIsFold(z);
    }

    @Override // X.InterfaceC1204960hLv
    public void setConversationId(String str) {
        AiConversationSearchInfo aiConversationSearchInfo = this._conversationInfo;
        if (aiConversationSearchInfo != null) {
            aiConversationSearchInfo.setConversationId(str);
        }
    }

    public void setSaveHistory(int i) {
        setNeedSaveHistory(Integer.valueOf(i));
    }
}
