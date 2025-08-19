package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.im.core.proto.GetConversationAuditListResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes37.dex */
public class GetConversationAuditListHandler extends IMBaseHandler<ConversationAuditListResult> {
    public GetConversationAuditListHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATION_AUDIT_LIST.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_conversation_audit_list_body != null) {
            return true;
        }
        return false;
    }

    public GetConversationAuditListHandler(IMSdkContext iMSdkContext, IRequestListener<ConversationAuditListResult> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_AUDIT_LIST.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        int size = 0;
        if (requestItem.p3() && z3(requestItem)) {
            GetConversationAuditListResponseBody getConversationAuditListResponseBody = requestItem.e.body.get_conversation_audit_list_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetConversationAuditListHandler Success, next_cursor = ");
            sb.append(getConversationAuditListResponseBody.apply_info_list);
            sb.append(" &list_size = ");
            List<ConversationApplyInfo> list = getConversationAuditListResponseBody.apply_info_list;
            if (list != null) {
                size = list.size();
            }
            sb.append(size);
            logd(StringBuilderCache.release(sb));
            p3(new ConversationAuditListResult(getConversationAuditListResponseBody.next_cursor.longValue(), getConversationAuditListResponseBody.apply_info_list, getConversationAuditListResponseBody.has_more.booleanValue()), requestItem);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GetConversationAuditListHandler Failed, code = ");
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
