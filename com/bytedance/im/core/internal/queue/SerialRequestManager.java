package com.bytedance.im.core.internal.queue;

import android.os.SystemClock;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public final class SerialRequestManager extends BaseRequestManager {
    public RequestItem f;

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final String i3() {
        return "IM-REQUEST-QUEUE-S";
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void g3() {
        super.g3();
        this.f = null;
    }

    public final synchronized void x3() {
        if (this.c.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(h3());
            sb.append("sendNextRequest, mQueue empty");
            logi(StringBuilderCache.release(sb));
            return;
        }
        if (this.f != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(h3());
            sb2.append("sendNextRequest, has waitingItem");
            logi(StringBuilderCache.release(sb2));
            return;
        }
        RequestItem requestItemPeek = this.c.peek();
        if (requestItemPeek == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(h3());
            sb3.append("sendNextRequest, peeked item null");
            logi(StringBuilderCache.release(sb3));
            return;
        }
        if (requestItemPeek.f7851t <= 0) {
            requestItemPeek.f7851t = SystemClock.uptimeMillis();
        }
        this.f = requestItemPeek;
        s3(requestItemPeek);
    }

    public SerialRequestManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void l3(RequestItem requestItem) {
        super.l3(requestItem);
        if (requestItem == this.f) {
            this.f = null;
            x3();
        }
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void n3(RequestItem requestItem) {
        super.n3(requestItem);
        if (requestItem == this.f) {
            w3(requestItem);
        }
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void p3(RequestItem requestItem) {
        super.p3(requestItem);
        this.f = null;
        x3();
    }

    public final void w3(RequestItem requestItem) {
        u3(103, requestItem);
        u3(105, requestItem);
        this.c.remove(requestItem);
        this.f = null;
        x3();
    }

    @Override // com.bytedance.im.core.internal.queue.BaseRequestManager
    public final void m3(RequestItem requestItem) {
        RequestItem requestItemPeek;
        if (!this.c.contains(requestItem)) {
            this.c.add(requestItem);
            requestItem.s = SystemClock.uptimeMillis();
        }
        if (!this.c.isEmpty() && (requestItemPeek = this.c.peek()) != null && requestItemPeek.a == requestItem.a) {
            x3();
        }
    }
}
