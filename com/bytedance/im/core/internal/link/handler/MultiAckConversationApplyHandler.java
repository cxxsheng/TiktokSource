package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MultiAckConversationApplyResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MultiAckConversationApplyHandler extends IMBaseHandler<MultiAckConversationApplyResponseBody> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    public MultiAckConversationApplyHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.MULTI_ACK_CONVERSATION_APPLY.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.e != null && item.e.body != null && item.e.body.multi_ack_conversation_apply_body != null) {
            return true;
        }
        return false;
    }

    public MultiAckConversationApplyHandler(IMSdkContext iMSdkContext, IRequestListener<MultiAckConversationApplyResponseBody> iRequestListener) {
        super(IMCMD.MULTI_ACK_CONVERSATION_APPLY.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable doneCall) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(doneCall, "doneCall");
        if (z3(item)) {
            MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody = item.e.body.multi_ack_conversation_apply_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiAckConversationApplyHandler Success, response_status = ");
            sb.append(multiAckConversationApplyResponseBody.status);
            sb.append(", status_msg = ");
            sb.append(multiAckConversationApplyResponseBody.status_msg);
            logi(StringBuilderCache.release(sb));
            p3(multiAckConversationApplyResponseBody, item);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiAckConversationApplyHandler Failed, code = ");
        sb2.append(item.h);
        sb2.append(", status = ");
        sb2.append(item.getStatus());
        sb2.append(", checkCode = ");
        sb2.append(item.getCheckCode());
        sb2.append(", checkMsg = ");
        sb2.append(item.getCheckMsg());
        sb2.append(", logId = ");
        sb2.append(item.LJLLI());
        loge(StringBuilderCache.release(sb2));
        IMMonitor.LJI(item, false).LIZ();
        k3(item);
    }
}
