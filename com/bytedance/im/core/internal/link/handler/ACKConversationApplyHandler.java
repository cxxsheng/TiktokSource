package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.AckConversationApplyResponseBody;
import com.bytedance.im.core.proto.ApplyErrorCode;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;

/* loaded from: classes37.dex */
public class ACKConversationApplyHandler extends IMBaseHandler<ConversationApplyInfo> {
    public ACKConversationApplyHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.ACK_CONVERSATION_APPLY.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.ack_conversation_apply_body != null) {
            return true;
        }
        return false;
    }

    public ACKConversationApplyHandler(IMSdkContext iMSdkContext, IRequestListener<ConversationApplyInfo> iRequestListener) {
        super(IMCMD.ACK_CONVERSATION_APPLY.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            AckConversationApplyResponseBody ackConversationApplyResponseBody = requestItem.e.body.ack_conversation_apply_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ACKConversationApplyHandler Success, response_status = ");
            sb.append(ackConversationApplyResponseBody.status);
            logd(StringBuilderCache.release(sb));
            if (ackConversationApplyResponseBody.status.intValue() == ApplyErrorCode.APPLY_SUCCESS.getValue()) {
                p3(ackConversationApplyResponseBody.apply_info, requestItem);
                return;
            }
            if (ackConversationApplyResponseBody.apply_info != null) {
                requestItem.u = GsonProtectorUtils.toJson(GsonUtil.getGson(), ackConversationApplyResponseBody.apply_info);
            }
            k3(requestItem);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ACKConversationApplyHandler Failed, code = ");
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
