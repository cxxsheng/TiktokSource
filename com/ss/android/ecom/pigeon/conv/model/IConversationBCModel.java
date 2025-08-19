package com.ss.android.ecom.pigeon.conv.model;

import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;

/* loaded from: classes19.dex */
public interface IConversationBCModel extends IConversationModel {
    String getBizStatus();

    IMParticipant getBuyer();

    IMessageBCModel getLastMessage();

    IMParticipant getLastServer();

    String getPigeonShopId();

    String getPigeonUserId();

    String getTalkId();

    boolean isCurrentConversation();

    void queryReadIndex(boolean z);
}
