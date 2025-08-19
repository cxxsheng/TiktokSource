package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes26.dex */
public final class OldJsbSwitcherConfig {

    @SerializedName("imActivityEmoticon")
    public final boolean imActivityEmoticon;

    @SerializedName("openChatRoom")
    public final boolean openChatRoom;

    @SerializedName("requestJoinImGroup")
    public final boolean requestJoinImGroup;

    @SerializedName("sendGroupInviteCardToChat")
    public final boolean sendGroupInviteCardToChat;

    @SerializedName("sendMessage")
    public final boolean sendMessage;

    @SerializedName("shareWebToChat")
    public final boolean shareWebToChat;

    @SerializedName("syncElderlyPeopleAnswerResultToChat")
    public final boolean syncElderlyPeopleAnswerResultToChat;

    @SerializedName("UpdateRecommendGroupStateMethod")
    public final boolean updateRecommendGroupStateMethod;

    public final boolean getImActivityEmoticon() {
        return this.imActivityEmoticon;
    }

    public final boolean getOpenChatRoom() {
        return this.openChatRoom;
    }

    public final boolean getRequestJoinImGroup() {
        return this.requestJoinImGroup;
    }

    public final boolean getSendGroupInviteCardToChat() {
        return this.sendGroupInviteCardToChat;
    }

    public final boolean getSendMessage() {
        return this.sendMessage;
    }

    public final boolean getShareWebToChat() {
        return this.shareWebToChat;
    }

    public final boolean getSyncElderlyPeopleAnswerResultToChat() {
        return this.syncElderlyPeopleAnswerResultToChat;
    }

    public final boolean getUpdateRecommendGroupStateMethod() {
        return this.updateRecommendGroupStateMethod;
    }
}
