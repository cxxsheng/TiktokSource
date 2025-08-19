package com.bytedance.im.core.internal.link.handler.business;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.SetBlocklistRequestBody;
import java.util.List;

/* loaded from: classes37.dex */
public class SetBlockStateHandler extends IMBaseHandler<List<Long>> {
    public final boolean d;

    public SetBlockStateHandler(IMSdkContext iMSdkContext) {
        this(iMSdkContext, false, null);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.set_blocklist_body != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (z3(requestItem) && requestItem.p3()) {
            List<Long> list = requestItem.e.body.set_blocklist_body.failed_list;
            if (this.d) {
                n3(list);
                return;
            }
            List list2 = (List) requestItem.k3(0);
            if (list2 != null) {
                list2.remove(list);
            }
            n3(list2);
            return;
        }
        k3(requestItem);
    }

    public SetBlockStateHandler(IMSdkContext iMSdkContext, boolean z, IRequestListener<List<Long>> iRequestListener) {
        super(IMCMD.SET_BLOCKLIST.getValue(), iMSdkContext, iRequestListener);
        this.d = false;
        this.d = z;
    }

    public final void F3(int i, List list, boolean z) {
        if (list != null && !list.isEmpty()) {
            if (!getIMClient().isLogin()) {
                logi(", should login first");
                return;
            }
            SetBlocklistRequestBody.Builder builder = new SetBlocklistRequestBody.Builder();
            builder.blocklist(list);
            builder.set_block_list(Boolean.valueOf(z));
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.set_blocklist_body(builder.build());
            B3(i, builder2.build(), list);
            return;
        }
        logi(", userList is empty");
    }
}
