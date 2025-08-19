package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationAuditUnReadResult;
import com.bytedance.im.core.proto.GetConversationAuditUnreadResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class GetConversationAuditUnReadHandler extends IMBaseHandler<ConversationAuditUnReadResult> {
    public GetConversationAuditUnReadHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATION_AUDIT_UNREAD.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_conversation_audit_unread_body != null) {
            return true;
        }
        return false;
    }

    public GetConversationAuditUnReadHandler(IMSdkContext iMSdkContext, IRequestListener<ConversationAuditUnReadResult> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_AUDIT_UNREAD.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        long jLongValue;
        boolean z = false;
        if (requestItem.p3() && z3(requestItem)) {
            GetConversationAuditUnreadResponseBody getConversationAuditUnreadResponseBody = requestItem.e.body.get_conversation_audit_unread_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetConversationAuditUnReadHandler Success, unReadCount = ");
            sb.append(getConversationAuditUnreadResponseBody.unread_count);
            sb.append(" &lastApply is null = ");
            if (getConversationAuditUnreadResponseBody.last_apply_info == null) {
                z = true;
            }
            sb.append(z);
            logd(StringBuilderCache.release(sb));
            Long l = getConversationAuditUnreadResponseBody.unread_count;
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
            ConversationAuditUnReadResult conversationAuditUnReadResult = new ConversationAuditUnReadResult(jLongValue, getConversationAuditUnreadResponseBody.last_apply_info);
            conversationAuditUnReadResult.LIZJ = getConversationAuditUnreadResponseBody.ext;
            n3(conversationAuditUnReadResult);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GetConversationAuditUnReadHandler Failed, code = ");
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
