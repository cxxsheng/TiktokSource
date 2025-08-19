package com.bytedance.common.wschannel.client;

import android.content.Intent;
import android.os.Message;
import android.os.Parcelable;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.WsConstants;
import com.bytedance.common.wschannel.client.ClientMsgParser;
import com.bytedance.common.wschannel.model.ClientServiceTrace;
import com.bytedance.common.wschannel.model.WsChannelMsg;

/* loaded from: classes3.dex */
public class ReceivePayloadParse extends BaseIntentParse {
    public ReceivePayloadParse(ClientMsgParser.ParserListener parserListener) {
        super(parserListener);
    }

    @Override // com.bytedance.common.wschannel.client.IntentParse
    public void parse(Intent intent, ClientServiceTrace clientServiceTrace) {
        intent.setExtrasClassLoader(WsChannelMsg.class.getClassLoader());
        WsChannelMsg wsChannelMsg = (WsChannelMsg) intent.getParcelableExtra("payload");
        if (!WsConstants.getOptLogic().get().booleanValue()) {
            Message message = new Message();
            message.getData().putParcelable("payload", wsChannelMsg);
            message.getData().setClassLoader(WsChannelMsg.class.getClassLoader());
            Parcelable parcelable = message.getData().getParcelable("payload");
            if (parcelable instanceof WsChannelMsg) {
                wsChannelMsg = (WsChannelMsg) parcelable;
            } else {
                return;
            }
        }
        if (wsChannelMsg != null) {
            Logger.debug();
            if (clientServiceTrace != null) {
                wsChannelMsg.receiveDataFromIpcTs = clientServiceTrace.onReceiveDataFromIpcTs;
            }
            this.mListener.onReceive(wsChannelMsg);
        }
    }
}
