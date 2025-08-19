package com.bytedance.im.core.internal.link.handler.notify;

import X.InterfaceC20411114n4;
import com.bytedance.im.core.internal.link.handler.notify.processor.live_consult.LiveConsultProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserNewMsgProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.yiqikan.WatchTogetherNewMsgProcessor;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import java.util.ArrayList;

/* loaded from: classes37.dex */
public class NewMsgNotifyHandler extends BaseNotifyHandler {
    public String d;
    public final ArrayList<InterfaceC20411114n4> e;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(8)) {
            return ExecutorType.MAX_PRIORITY_RECEIVE_MESSAGE;
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void h3(RequestItem requestItem) {
        super.h3(requestItem);
    }

    public NewMsgNotifyHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.NEW_MSG_NOTIFY.getValue(), iMSdkContext);
        ArrayList<InterfaceC20411114n4> arrayList = new ArrayList<>();
        this.e = arrayList;
        arrayList.add(new WatchTogetherNewMsgProcessor(iMSdkContext));
        arrayList.add(new UserNewMsgProcessor(iMSdkContext));
        arrayList.add(new LiveConsultProcessor(iMSdkContext));
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.BaseNotifyHandler, com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        this.d = requestItem.LJLLI();
        super.x3(requestItem, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    @Override // com.bytedance.im.core.internal.link.handler.notify.BaseNotifyHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F3(int r10, com.bytedance.im.core.proto.ResponseBody r11, com.bytedance.im.core.model.TraceStruct r12) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandler.F3(int, com.bytedance.im.core.proto.ResponseBody, com.bytedance.im.core.model.TraceStruct):void");
    }
}
