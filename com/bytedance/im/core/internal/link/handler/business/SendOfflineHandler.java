package com.bytedance.im.core.internal.link.handler.business;

import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public final class SendOfflineHandler extends IMBaseHandler {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public SendOfflineHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.SEND_OFFLINE.getValue(), iMSdkContext);
    }
}
