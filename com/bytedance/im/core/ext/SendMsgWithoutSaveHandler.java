package com.bytedance.im.core.ext;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;

/* loaded from: classes37.dex */
public final class SendMsgWithoutSaveHandler extends IMBaseHandler<Message> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        Response response2;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && response.body != null && (response2 = requestItem.e) != null && (responseBody = response2.body) != null && responseBody.send_message_body != null) {
            return true;
        }
        return false;
    }

    public SendMsgWithoutSaveHandler(IMSdkContext iMSdkContext, IRequestListener<Message> iRequestListener) {
        super(IMCMD.SEND_MESSAGE.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0111  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(final com.bytedance.im.core.internal.queue.RequestItem r14, java.lang.Runnable r15) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.ext.SendMsgWithoutSaveHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }
}
