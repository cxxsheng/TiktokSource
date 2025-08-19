package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationAuditSwitchResult;
import com.bytedance.im.core.proto.GetConversationAuditSwitchResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class GetConversationAuditSwitchHandler extends IMBaseHandler<ConversationAuditSwitchResult> {
    public GetConversationAuditSwitchHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATION_AUDIT_SWITCH.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_conversation_audit_switch_body != null) {
            return true;
        }
        return false;
    }

    public GetConversationAuditSwitchHandler(IMSdkContext iMSdkContext, IRequestListener<ConversationAuditSwitchResult> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_AUDIT_SWITCH.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody = requestItem.e.body.get_conversation_audit_switch_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetConversationAuditSwitchHandler Success, switch_status = ");
            sb.append(getConversationAuditSwitchResponseBody.switch_status);
            logd(StringBuilderCache.release(sb));
            n3(new ConversationAuditSwitchResult(getConversationAuditSwitchResponseBody.switch_status, getConversationAuditSwitchResponseBody.ext));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GetConversationAuditSwitchHandler Failed, code = ");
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
