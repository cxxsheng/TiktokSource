package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.ApplyErrorCode;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.SendConversationApplyResponseBody;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class SendConversationApplyHandler extends IMBaseHandler<String> {
    public SendConversationApplyHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.SEND_CONVERSATION_APPLY.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.send_conversation_apply_body != null) {
            return true;
        }
        return false;
    }

    public SendConversationApplyHandler(IMSdkContext iMSdkContext, IRequestListener<String> iRequestListener) {
        super(IMCMD.SEND_CONVERSATION_APPLY.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            SendConversationApplyResponseBody sendConversationApplyResponseBody = requestItem.e.body.send_conversation_apply_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SendConversationApplyHandler Success, response_status = ");
            sb.append(sendConversationApplyResponseBody.status);
            logd(StringBuilderCache.release(sb));
            if (sendConversationApplyResponseBody.status.intValue() == ApplyErrorCode.APPLY_SUCCESS.getValue()) {
                n3("Success");
                return;
            } else {
                k3(requestItem);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SendConversationApplyHandler Failed, code = ");
        sb2.append(requestItem.h);
        sb2.append(" &status = ");
        sb2.append(requestItem.getStatus());
        sb2.append(" &checkCode = ");
        sb2.append(requestItem.getCheckCode());
        sb2.append(" &checkMsg = ");
        sb2.append(requestItem.getCheckMsg());
        sb2.append(" &logId = ");
        sb2.append(requestItem.LJLLI());
        loge(StringBuilderCache.release(sb2));
        IMMonitor.LJI(requestItem, false).LIZ();
        k3(requestItem);
    }
}
