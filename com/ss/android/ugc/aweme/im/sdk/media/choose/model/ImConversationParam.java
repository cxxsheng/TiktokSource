package com.ss.android.ugc.aweme.im.sdk.media.choose.model;

import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes29.dex */
public final class ImConversationParam implements Serializable {
    public String aiExt;
    public String conversationId;
    public String enterMethodForMob;
    public boolean isConsultChat;
    public boolean isDirectSendWhenChoose;
    public Map<String, String> logExtras;
    public String pageId;
    public MsgRefInfoWrapper referenceInfo;

    public final String getAiExt() {
        return this.aiExt;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getEnterMethodForMob() {
        return this.enterMethodForMob;
    }

    public final Map<String, String> getLogExtras() {
        return this.logExtras;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final MsgRefInfoWrapper getReferenceInfo() {
        return this.referenceInfo;
    }

    public final boolean isConsultChat() {
        return this.isConsultChat;
    }

    public final boolean isDirectSendWhenChoose() {
        return this.isDirectSendWhenChoose;
    }

    public final void setAiExt(String str) {
        this.aiExt = str;
    }

    public final void setConsultChat(boolean z) {
        this.isConsultChat = z;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setDirectSendWhenChoose(boolean z) {
        this.isDirectSendWhenChoose = z;
    }

    public final void setEnterMethodForMob(String str) {
        this.enterMethodForMob = str;
    }

    public final void setLogExtras(Map<String, String> map) {
        this.logExtras = map;
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setReferenceInfo(MsgRefInfoWrapper msgRefInfoWrapper) {
        this.referenceInfo = msgRefInfoWrapper;
    }
}
