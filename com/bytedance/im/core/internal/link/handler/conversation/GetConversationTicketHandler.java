package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public class GetConversationTicketHandler extends IMBaseHandler<String> {
    public GetConversationTicketHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_TICKET.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_ticket_body != null) {
            return true;
        }
        return false;
    }

    public GetConversationTicketHandler(IMSdkContext iMSdkContext, IRequestListener<String> iRequestListener) {
        super(IMCMD.GET_TICKET.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            n3(requestItem.e.body.get_ticket_body.ticket);
            IMMonitor.LJI(requestItem, true).LIZ();
        } else {
            k3(requestItem);
            IMMonitor.LJI(requestItem, false).LIZ();
        }
    }
}
