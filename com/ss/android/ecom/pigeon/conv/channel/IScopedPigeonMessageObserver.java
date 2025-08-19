package com.ss.android.ecom.pigeon.conv.channel;

import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.PigeonReceiveMsgExtra;
import com.ss.android.ecom.pigeon.user.dto.PigeonMember;
import java.util.List;

/* loaded from: classes19.dex */
public interface IScopedPigeonMessageObserver<CONV_TYPE extends IConversationModel, MSG_TYPE extends IMessageModel> {
    void onAddMembers(CONV_TYPE conv_type, List<PigeonMember> list);

    void onAddMessage(MSG_TYPE msg_type);

    void onDeleteConversation(CONV_TYPE conv_type, int i);

    void onGetMessage(MSG_TYPE msg_type, int i, PigeonReceiveMsgExtra pigeonReceiveMsgExtra);

    void onInitLoadMessage(List<? extends MSG_TYPE> list);

    void onLoadHistoryMessage(List<? extends MSG_TYPE> list, boolean z);

    void onLoadHistoryNewerMessage(List<? extends MSG_TYPE> list);

    void onRemoveMembers(CONV_TYPE conv_type, List<PigeonMember> list);

    void onUpdateConversation(CONV_TYPE conv_type, int i);

    void onUpdateMessage(MSG_TYPE msg_type, int i);
}
