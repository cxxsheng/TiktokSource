package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.UnReadCountReportRequestBody;

/* loaded from: classes37.dex */
public class UnreadCountReportHandler extends IMBaseHandler {
    public static UnReadCountReportRequestBody d;
    public static long e;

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

    public UnreadCountReportHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.UNREAD_COUNT_REPORT.getValue(), iMSdkContext);
    }
}
