package com.bytedance.im.core.internal.link.handler.business;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.CheckInBlockListRequestBody;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;

/* loaded from: classes37.dex */
public class GetBlockStateHandler extends IMBaseHandler<Boolean> {
    public GetBlockStateHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.CHECK_IN_BLOCKLIST.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.check_in_blocklist_body != null) {
            return true;
        }
        return false;
    }

    public GetBlockStateHandler(IMSdkContext iMSdkContext, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.CHECK_IN_BLOCKLIST.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (z3(requestItem) && requestItem.p3()) {
            n3(requestItem.e.body.check_in_blocklist_body.in_blocklist);
        } else {
            k3(requestItem);
        }
    }

    public final void F3(int i, long j, String str, long j2, int i2, boolean z) {
        if (!getIMClient().isLogin()) {
            logi(", should login first");
            return;
        }
        CheckInBlockListRequestBody.Builder builder = new CheckInBlockListRequestBody.Builder();
        if (z) {
            builder.block_type(Boolean.TRUE);
            builder.conv_id(str);
            builder.conv_short_id(Long.valueOf(j2));
            builder.conv_id(str);
            builder.conv_type(ConversationType.fromValue(i2));
            builder.user_to_check(Long.valueOf(j));
        } else {
            builder.block_type(Boolean.FALSE);
            builder.user_to_check(Long.valueOf(j));
            builder.conv_type(ConversationType.fromValue(i2));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.check_in_blocklist_body(builder.build());
        B3(i, builder2.build(), new Object[0]);
    }
}
