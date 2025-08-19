package com.bytedance.im.core.internal.link.handler.notify.processor.yiqikan;

import X.InterfaceC20411114n4;
import com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.ResponseBody;

/* loaded from: classes37.dex */
public class WatchTogetherNewMsgProcessor extends MultiInstanceBaseObject implements InterfaceC20411114n4 {
    public WatchTogetherNewMsgProcessor(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // X.InterfaceC20411114n4
    public final boolean r0(int i, ResponseBody responseBody) {
        if (isDouyin() && i == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20411114n4
    public final void V2(int i, ResponseBody responseBody, TraceStruct traceStruct, String str) {
        ((NewMsgNotifyHandlerExtend) getInstance(NewMsgNotifyHandlerExtend.class)).g3(responseBody);
    }
}
