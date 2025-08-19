package com.bytedance.im.core.model;

import java.util.List;

/* loaded from: classes37.dex */
public interface ISimpleMessageObserver {
    void onAddMessage(int i, Message message);

    void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra);

    void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics);

    void onSendMessageAsyncResp(Message message, boolean z);
}
