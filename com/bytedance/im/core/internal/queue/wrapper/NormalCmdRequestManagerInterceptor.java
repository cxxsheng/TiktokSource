package com.bytedance.im.core.internal.queue.wrapper;

import X.InterfaceC20395514kY;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.proto.Response;

/* loaded from: classes37.dex */
public class NormalCmdRequestManagerInterceptor extends BaseRequestManagerInterceptor {
    @Override // X.InterfaceC20423914p8
    public final boolean LIZIZ(RequestItem requestItem) {
        return true;
    }

    @Override // X.InterfaceC20423914p8
    public final boolean LIZJ(Response response) {
        return true;
    }

    @Override // X.InterfaceC20423914p8
    public final RequestManagerPriority getPriority() {
        return RequestManagerPriority.MEDIUM;
    }

    public NormalCmdRequestManagerInterceptor(InterfaceC20395514kY interfaceC20395514kY) {
        super(interfaceC20395514kY);
    }
}
