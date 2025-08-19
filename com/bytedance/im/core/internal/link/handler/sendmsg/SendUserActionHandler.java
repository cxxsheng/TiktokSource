package com.bytedance.im.core.internal.link.handler.sendmsg;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.SendUserActionResponseBody;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class SendUserActionHandler extends IMBaseHandler<SendUserActionResponseBody> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public SendUserActionHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.SEND_USER_ACTION.getValue(), iMSdkContext);
    }

    public SendUserActionHandler(IMSdkContext iMSdkContext, IRequestListener<SendUserActionResponseBody> iRequestListener) {
        super(IMCMD.SEND_USER_ACTION.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3()) {
            SendUserActionResponseBody sendUserActionResponseBody = requestItem.e.body.send_user_action_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SendUserActionHandler handleResponse, logId: ");
            sb.append(requestItem.e.log_id);
            logi(StringBuilderCache.release(sb));
            n3(sendUserActionResponseBody);
            return;
        }
        if (requestItem.e != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SendUserActionHandler handleResponse failed, logId: ");
            sb2.append(requestItem.e.log_id);
            loge(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("SendUserActionHandler handleResponse failed: ");
        sb3.append(requestItem.p3());
        loge(StringBuilderCache.release(sb3));
    }
}
