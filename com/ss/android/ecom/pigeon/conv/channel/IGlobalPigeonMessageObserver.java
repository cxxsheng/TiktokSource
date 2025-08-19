package com.ss.android.ecom.pigeon.conv.channel;

import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.PigeonReceiveMsgExtra;

/* loaded from: classes19.dex */
public interface IGlobalPigeonMessageObserver<MSG_TYPE extends IMessageModel> {
    void onAddMessage(MSG_TYPE msg_type);

    void onGetMessage(MSG_TYPE msg_type, int i, PigeonReceiveMsgExtra pigeonReceiveMsgExtra);

    void onUpdateMessage(MSG_TYPE msg_type, int i);
}
