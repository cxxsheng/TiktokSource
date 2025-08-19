package com.bytedance.im.core.internal.queue;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class SendMsgRequestManager extends ParallelRequestManager {
    @Override // com.bytedance.im.core.internal.queue.ParallelRequestManager, com.bytedance.im.core.internal.queue.BaseRequestManager
    public final String h3() {
        return "SendMsgRequestManager";
    }

    @Override // com.bytedance.im.core.internal.queue.ParallelRequestManager, com.bytedance.im.core.internal.queue.BaseRequestManager
    public final String i3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM-REQ-P");
        sb.append("-S");
        return StringBuilderCache.release(sb);
    }

    public SendMsgRequestManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }
}
