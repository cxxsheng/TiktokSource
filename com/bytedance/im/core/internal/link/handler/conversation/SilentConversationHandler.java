package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public class SilentConversationHandler extends IMBaseHandler<Boolean> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.block_conversation_body != null) {
            return true;
        }
        return false;
    }

    public SilentConversationHandler(IMSdkContext iMSdkContext, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.BLOCK_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        Object objK3 = requestItem.k3(0);
        if (requestItem.p3() && z3(requestItem)) {
            n3(Boolean.TRUE);
            return;
        }
        k3(requestItem);
        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", objK3);
        iMEventMonitorBuilderLJI.LIZ();
    }
}
