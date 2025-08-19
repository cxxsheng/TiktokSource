package com.ss.android.ecom.pigeon.message.datasource;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.conv.channel.IP2PMessageObserver;
import com.ss.android.ecom.pigeon.conv.channel.IScopedPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;

/* loaded from: classes19.dex */
public interface IMessageDataSource<CONV_TYPE extends IConversationModel, MSG_TYPE extends IMessageModel> {
    MSG_TYPE LIZ();

    void addMessage(MSG_TYPE msg_type, IOperationCallback<? super MSG_TYPE> iOperationCallback);

    void deleteMessage(MSG_TYPE msg_type, boolean z, IOperationCallback<? super MSG_TYPE> iOperationCallback);

    CONV_TYPE getCurrentConversation();

    void getMsgByServerId(long j, IOperationCallback<? super MSG_TYPE> iOperationCallback);

    void loadMoreHistory();

    void pause();

    void recallMessage(MSG_TYPE msg_type, String str, IOperationCallback<? super Boolean> iOperationCallback);

    void release();

    void resume();

    void sendMessage(MSG_TYPE msg_type, IOperationCallback<? super MSG_TYPE> iOperationCallback);

    void setP2PMessageObserver(IP2PMessageObserver<MSG_TYPE> iP2PMessageObserver);

    void setScopedPigeonMessageObserver(IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver);

    void start(MessageDataSourceConfig messageDataSourceConfig);
}
