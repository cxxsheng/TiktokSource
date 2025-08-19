package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* loaded from: classes34.dex */
public interface IPaidLiveMessageListener extends OnMessageListener {
    void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage);

    void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage);

    public static final class DefaultImpls {
        public static void onPaidLiveTypeModifyMessage(IPaidLiveMessageListener iPaidLiveMessageListener, IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
        }

        public static void LIZ(IPaidLiveMessageListener iPaidLiveMessageListener, IMessage iMessage) {
            if (iMessage instanceof IPaidLiveDataMessage) {
                iPaidLiveMessageListener.onPaidLiveDataMessage((IPaidLiveDataMessage) iMessage);
            } else {
                if (!(iMessage instanceof IPaidLiveTypeModifyMessage)) {
                    return;
                }
                iPaidLiveMessageListener.onPaidLiveTypeModifyMessage((IPaidLiveTypeModifyMessage) iMessage);
            }
        }
    }
}
