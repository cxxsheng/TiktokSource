package com.bytedance.im.core.dependency;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageBody;

/* loaded from: classes37.dex */
public interface IExtendMsgHandler {
    int genMsgSvrStatus(Message message, MessageBody messageBody);

    void hackContent(Message message);

    MessageBody hackMessage(MessageBody messageBody, int i);

    boolean isMsgUnread(Message message);

    void notifyMessageDropped(MessageBody messageBody);

    void onNewMsgNotify(MessageBody messageBody);
}
