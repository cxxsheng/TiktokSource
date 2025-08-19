package com.bytedance.im.core.stranger.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public class MarkAllStrangerConversationsReadHandler extends IMBaseHandler<Boolean> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public MarkAllStrangerConversationsReadHandler(IMSdkContext iMSdkContext, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.MARK_ALL_STRANGER_CONVERSATIONS_READ.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3()) {
            n3(Boolean.TRUE);
            IMMonitor.LJI(requestItem, true).LIZ();
        } else {
            k3(requestItem);
            IMMonitor.LJI(requestItem, false).LIZ();
        }
    }
}
