package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.GetCmdMessageRangeResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetCmdMessageByRangeHandler extends IMBaseHandler<GetCmdMessageRangeResponseBody> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e != null && requestItem.e.body.get_cmd_message_range_body != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCmdMessageByRangeHandler(IMSdkContext context, IRequestListener<GetCmdMessageRangeResponseBody> callback) {
        super(IMCMD.GET_CMD_MESSAGE_RANGE.getValue(), context, callback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!z3(item)) {
            k3(item);
        } else {
            n3(item.e.body.get_cmd_message_range_body);
        }
    }
}
