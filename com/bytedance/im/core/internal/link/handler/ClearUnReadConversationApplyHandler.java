package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public class ClearUnReadConversationApplyHandler extends IMBaseHandler<String> {
    public ClearUnReadConversationApplyHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.CLEAR_CONVERSATION_AUDIT_UNREAD.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.clear_conversation_audit_unread_body != null) {
            return true;
        }
        return false;
    }

    public ClearUnReadConversationApplyHandler(IMSdkContext iMSdkContext, IRequestListener<String> iRequestListener) {
        super(IMCMD.CLEAR_CONVERSATION_AUDIT_UNREAD.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            n3("Success");
        } else {
            k3(requestItem);
        }
    }
}
