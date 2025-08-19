package com.bytedance.im.core.internal.link.handler.sendmsg;

import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public class P2PSendHandler extends IMBaseHandler {
    public static long d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public P2PSendHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.SEND_MESSAGE_P2P.getValue(), iMSdkContext);
    }
}
