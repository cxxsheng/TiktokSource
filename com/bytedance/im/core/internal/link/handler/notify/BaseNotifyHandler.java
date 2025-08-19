package com.bytedance.im.core.internal.link.handler.notify;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public abstract class BaseNotifyHandler extends IMBaseHandler {
    public abstract void F3(int i, ResponseBody responseBody, TraceStruct traceStruct);

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.p3() && requestItem.e != null) {
            return true;
        }
        return false;
    }

    public BaseNotifyHandler(int i, IMSdkContext iMSdkContext) {
        super(i, iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public void x3(RequestItem requestItem, Runnable runnable) {
        String str;
        if (z3(requestItem) && requestItem.e.body != null) {
            Response response = requestItem.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleResponse success,logId:");
            sb.append(response.log_id);
            logi(StringBuilderCache.release(sb));
            F3(response.inbox_type.intValue(), response.body, requestItem.f);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleResponse fail ,logId:");
        Response response2 = requestItem.e;
        if (response2 == null) {
            str = null;
        } else {
            str = response2.log_id;
        }
        sb2.append(str);
        logi(StringBuilderCache.release(sb2));
    }

    public BaseNotifyHandler(int i, IMSdkContext iMSdkContext, IRequestListener iRequestListener) {
        super(i, iMSdkContext, iRequestListener);
    }
}
