package com.bytedance.im.core.internal.queue.wrapper;

import X.InterfaceC20395514kY;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;

/* loaded from: classes37.dex */
public class ReceiveMsgRequestManagerInterceptor extends BaseRequestManagerInterceptor {
    @Override // X.InterfaceC20423914p8
    public final RequestManagerPriority getPriority() {
        return RequestManagerPriority.HIGH;
    }

    public ReceiveMsgRequestManagerInterceptor(InterfaceC20395514kY interfaceC20395514kY) {
        super(interfaceC20395514kY);
    }

    @Override // X.InterfaceC20423914p8
    public final boolean LIZIZ(RequestItem requestItem) {
        if (requestItem.h3() == IMCMD.NEW_MSG_NOTIFY.getValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20423914p8
    public final boolean LIZJ(Response response) {
        int iIntValue;
        Integer num = response.cmd;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue == IMCMD.NEW_MSG_NOTIFY.getValue()) {
            return true;
        }
        return false;
    }
}
