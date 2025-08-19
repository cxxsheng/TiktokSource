package com.bytedance.im.core.internal.link.handler.notify;

import com.bytedance.im.core.client.IStrangerHandler;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.StrangerModel;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes37.dex */
public final class StrangerNewMsgNotifyHandler extends BaseNotifyHandler {
    public StrangerNewMsgNotifyHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.STRANGER_NEW_MSG_NOTIFY.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.BaseNotifyHandler
    public final void F3(int i, ResponseBody responseBody, TraceStruct traceStruct) {
        NewMessageNotify newMessageNotify;
        String str;
        if (responseBody != null && (newMessageNotify = responseBody.has_new_message_notify) != null) {
            MessageBody messageBody = newMessageNotify.message;
            StrangerModel strangerModel = getStrangerModel();
            Message messageW3 = getConvertUtils().w3(messageBody);
            Iterator it = ((HashSet) strangerModel.d).iterator();
            while (it.hasNext()) {
                ((IStrangerHandler) it.next()).onNewMessage(messageW3);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive new stranger msg, cid:");
            Long l = null;
            if (messageBody == null) {
                str = null;
            } else {
                str = messageBody.conversation_id;
            }
            sb.append(str);
            sb.append(", msgId:");
            if (messageBody != null) {
                l = messageBody.server_message_id;
            }
            sb.append(l);
            logi(StringBuilderCache.release(sb));
            StrangerManager strangerManager = getStrangerManager();
            NewMessageNotify newMessageNotify2 = responseBody.has_new_message_notify;
            if (strangerManager.getIMClient().getOptions().enableStranger && newMessageNotify2 != null) {
                strangerManager.logi("receiveStrangerMsgDeprecated");
                strangerManager.LLJLL();
            }
        }
    }
}
