package com.bytedance.im.core.internal.queue.wrapper;

import X.InterfaceC20395514kY;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;

/* loaded from: classes37.dex */
public class SendMsgRequestManagerInterceptor extends BaseRequestManagerInterceptor {
    @Override // X.InterfaceC20423914p8
    public final RequestManagerPriority getPriority() {
        return RequestManagerPriority.HIGH;
    }

    public SendMsgRequestManagerInterceptor(InterfaceC20395514kY interfaceC20395514kY) {
        super(interfaceC20395514kY);
    }

    @Override // X.InterfaceC20423914p8
    public final boolean LIZIZ(RequestItem requestItem) {
        if (requestItem.h3() == IMCMD.SEND_MESSAGE.getValue()) {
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
        if (iIntValue == IMCMD.SEND_MESSAGE.getValue()) {
            return true;
        }
        return false;
    }
}
