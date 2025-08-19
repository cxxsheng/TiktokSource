package com.bytedance.im.core.internal.queue;

import com.bytedance.im.core.mi.IMSdkContext;

/* loaded from: classes37.dex */
public class ParallelRequestManager extends BaseRequestManager {
    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public String h3() {
        return "ParallelRequestManager";
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public String i3() {
        return "IM-REQ-P";
    }

    public ParallelRequestManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void m3(RequestItem requestItem) {
        s3(requestItem);
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void l3(RequestItem requestItem) {
        super.l3(requestItem);
        s3(requestItem);
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void n3(RequestItem requestItem) {
        super.n3(requestItem);
        u3(103, requestItem);
        u3(105, requestItem);
        this.c.remove(requestItem);
    }
}
