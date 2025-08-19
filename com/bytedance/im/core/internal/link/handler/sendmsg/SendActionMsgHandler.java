package com.bytedance.im.core.internal.link.handler.sendmsg;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.SendMessageResponseBody;
import com.bytedance.im.core.proto.SendMessageStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* loaded from: classes37.dex */
public final class SendActionMsgHandler extends IMBaseHandler<Message> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.send_message_body != null) {
            return true;
        }
        return false;
    }

    public SendActionMsgHandler(IMSdkContext iMSdkContext, IRequestListener<Message> iRequestListener) {
        super(IMCMD.SEND_MESSAGE.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        Message message = (Message) requestItem.k3(0);
        if (message == null) {
            return;
        }
        if (z) {
            SendMessageResponseBody sendMessageResponseBody = requestItem.e.body.send_message_body;
            Integer num = sendMessageResponseBody.status;
            if (num != null) {
                message.addLocalExt("s:send_response_extra_code", String.valueOf(num));
            }
            String str = sendMessageResponseBody.extra_info;
            if (str != null) {
                message.addLocalExt("s:send_response_extra_msg", str);
            } else {
                message.clearLocalExt("s:send_response_extra_msg");
            }
            Long l = sendMessageResponseBody.check_code;
            if (l != null) {
                message.addLocalExt("s:send_response_check_code", String.valueOf(l));
            } else {
                message.clearLocalExt("s:send_response_check_code");
            }
            String str2 = sendMessageResponseBody.check_message;
            if (str2 != null) {
                message.addLocalExt("s:send_response_check_msg", str2);
            } else {
                message.clearLocalExt("s:send_response_check_msg");
            }
            Integer num2 = sendMessageResponseBody.status;
            if (num2 != null && (num2.intValue() == SendMessageStatus.SEND_SUCCEED.getValue() || sendMessageResponseBody.status.intValue() == SendMessageStatus.CHECK_MSG_NOT_PASS_BUT_SELF_VISIBLE.getValue())) {
                message.setMsgStatus(2);
                Long l2 = sendMessageResponseBody.server_message_id;
                if (l2 != null) {
                    message.setMsgId(l2.longValue());
                }
                message.clearLocalExt("s:err_code");
                message.clearLocalExt("s:err_msg");
                message.addLocalExt("s:log_id", requestItem.LJLLI());
                n3(message);
            } else {
                message.setMsgStatus(3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(requestItem.h);
                sb.append("");
                message.addLocalExt("s:err_code", StringBuilderCache.release(sb));
                message.addLocalExt("s:err_msg", requestItem.i3());
                k3(requestItem);
            }
        } else {
            message.setMsgStatus(3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(requestItem.h);
            sb2.append("");
            message.addLocalExt("s:err_code", StringBuilderCache.release(sb2));
            message.addLocalExt("s:err_msg", requestItem.i3());
            k3(requestItem);
        }
        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, z);
        iMEventMonitorBuilderLJI.LIZJ.put("create_time", Long.valueOf(message.getCreatedAt()));
        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", message.getConversationId());
        iMEventMonitorBuilderLJI.LIZJ.put(PushMessageHelper.MESSAGE_TYPE, Integer.valueOf(message.getMsgType()));
        iMEventMonitorBuilderLJI.LIZJ.put("message_uuid", message.getUuid());
        iMEventMonitorBuilderLJI.LIZ();
    }
}
