package com.bytedance.im.core.internal.link.handler.notify;

import android.util.Pair;
import com.bytedance.im.core.internal.link.handler.notify.NewP2PMsgNotifyHandler;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.NewP2PMessageNotify;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.SendType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes37.dex */
public class NewP2PMsgNotifyHandler extends BaseNotifyHandler {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    public NewP2PMsgNotifyHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.NEW_P2P_MSG_NOTIFY.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.BaseNotifyHandler
    public final void F3(final int i, ResponseBody responseBody, TraceStruct traceStruct) {
        int value;
        NewP2PMessageNotify newP2PMessageNotify = responseBody.has_new_p2p_message_notify;
        final Pair pair = null;
        if (newP2PMessageNotify == null) {
            logi("receive NewP2PMessageNotify:null");
        } else {
            SendType sendType = newP2PMessageNotify.send_type;
            if (sendType == null) {
                value = 0;
            } else {
                value = sendType.getValue();
            }
            if (newP2PMessageNotify.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_STRANGER.getValue()) {
                logi("receive stranger update message, trigger");
                getStrangerManager().g3(new Runnable() { // from class: X.14kj
                    @Override // java.lang.Runnable
                    public final void run() {
                        NewP2PMsgNotifyHandler newP2PMsgNotifyHandler = this.a;
                        int i2 = i;
                        if (newP2PMsgNotifyHandler.getCommonUtil().isStrangerSyncOptimization()) {
                            newP2PMsgNotifyHandler.logi("stranger exp");
                            newP2PMsgNotifyHandler.getGetRecentStrangerHandlerMultiInstanceExt().h3(i2, "version");
                        } else {
                            newP2PMsgNotifyHandler.logi("stranger online");
                        }
                    }
                });
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive NewP2PMessageNotify, inbox:");
                sb.append(i);
                sb.append(", sendType:");
                sb.append(value);
                logi(StringBuilderCache.release(sb));
                ConvertUtils convertUtils = getConvertUtils();
                convertUtils.getClass();
                Message message = new Message(convertUtils.getModuleDepend());
                message.setSender(newP2PMessageNotify.sender.longValue());
                message.setSecSender(newP2PMessageNotify.sec_sender);
                message.setConversationId(newP2PMessageNotify.conversation_id);
                message.setConversationShortId(newP2PMessageNotify.conversation_short_id.longValue());
                message.setConversationType(newP2PMessageNotify.conversation_type.intValue());
                message.setMsgType(newP2PMessageNotify.message_type.intValue());
                message.setContent(newP2PMessageNotify.content);
                message.setExt(newP2PMessageNotify.ext);
                message.setCreatedAt(newP2PMessageNotify.create_time.longValue());
                pair = new Pair(Integer.valueOf(value), message);
            }
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14ki
            @Override // java.lang.Runnable
            public final void run() {
                NewP2PMsgNotifyHandler newP2PMsgNotifyHandler = this.a;
                int i2 = i;
                Pair pair2 = pair;
                if (pair2 != null) {
                    ObserverUtils observerUtils = newP2PMsgNotifyHandler.getObserverUtils();
                    int iIntValue = ((Integer) pair2.first).intValue();
                    Message message2 = (Message) pair2.second;
                    Iterator it = ((CopyOnWriteArraySet) observerUtils.i).iterator();
                    while (it.hasNext()) {
                        IP2PMessageObserver iP2PMessageObserver = (IP2PMessageObserver) it.next();
                        if (iP2PMessageObserver != null) {
                            iP2PMessageObserver.onGetP2PMessage(i2, iIntValue, message2);
                        }
                    }
                    if (((Message) pair2.second).getMsgType() == MessageType.MESSAGE_TYPE_READ_COMMAND.getValue()) {
                        newP2PMsgNotifyHandler.getBatchGetMultiConversationParticipantsReadIndexHelper().j3(i2, (Message) pair2.second);
                        return;
                    }
                    return;
                }
                newP2PMsgNotifyHandler.getClass();
            }
        });
    }
}
