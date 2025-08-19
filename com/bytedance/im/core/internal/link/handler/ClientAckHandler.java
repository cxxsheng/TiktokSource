package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public class ClientAckHandler extends IMBaseHandler {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final int v3() {
        return 1;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public ClientAckHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.CLIENT_ACK.getValue(), iMSdkContext);
    }
}
