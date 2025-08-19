package com.bytedance.im.core.internal.queue;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class ReceiveMsgRequestManager extends ParallelRequestManager {
    @Override // com.bytedance.im.core.internal.queue.ParallelRequestManager, com.bytedance.im.core.internal.queue.BaseRequestManager
    public final String h3() {
        return "ReceiveMsgRequestManager";
    }

    @Override // com.bytedance.im.core.internal.queue.ParallelRequestManager, com.bytedance.im.core.internal.queue.BaseRequestManager
    public final String i3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM-REQ-P");
        sb.append("-R");
        return StringBuilderCache.release(sb);
    }

    public ReceiveMsgRequestManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }
}
