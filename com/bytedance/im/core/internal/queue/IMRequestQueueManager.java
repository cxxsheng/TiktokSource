package com.bytedance.im.core.internal.queue;

import X.InterfaceC20423914p8;
import com.bytedance.im.core.internal.queue.wrapper.NormalCmdRequestManagerInterceptor;
import com.bytedance.im.core.internal.queue.wrapper.ReceiveMsgRequestManagerInterceptor;
import com.bytedance.im.core.internal.queue.wrapper.SendMsgRequestManagerInterceptor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class IMRequestQueueManager extends MultiInstanceBaseObject {
    public final List<InterfaceC20423914p8> a;

    public IMRequestQueueManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SendMsgRequestManagerInterceptor(new SendMsgRequestManager(iMSdkContext)));
        arrayList.add(new ReceiveMsgRequestManagerInterceptor(new ReceiveMsgRequestManager(iMSdkContext)));
        arrayList.add(new NormalCmdRequestManagerInterceptor(new ParallelRequestManager(iMSdkContext)));
        this.a = arrayList;
    }

    public final void L(RequestItem requestItem) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC20423914p8 interfaceC20423914p8 = (InterfaceC20423914p8) it.next();
            if (interfaceC20423914p8.LIZIZ(requestItem)) {
                interfaceC20423914p8.LIZ().L(requestItem);
                return;
            }
        }
    }
}
