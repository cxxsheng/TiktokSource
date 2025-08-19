package com.ss.android.ecom.pigeon.conv.channel;

import com.ss.android.ecom.pigeon.message.model.IMessageModel;

/* loaded from: classes19.dex */
public interface IP2PMessageObserver<MSG_TYPE extends IMessageModel> {
    void onGetP2PMessage(int i, MSG_TYPE msg_type);
}
