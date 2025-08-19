package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.utils.recycle.IMDiskRestorePageResp;

/* loaded from: classes37.dex */
public final class LoadDeletedConvListHandler extends IMBaseHandler<IMDiskRestorePageResp> {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean r3() {
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.load_deleted_conversation_body != null) {
            return true;
        }
        return false;
    }

    public LoadDeletedConvListHandler(IMSdkContext iMSdkContext, IRequestListener<IMDiskRestorePageResp> iRequestListener) {
        super(IMCMD.LOAD_DELETED_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0115  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(final com.bytedance.im.core.internal.queue.RequestItem r14, java.lang.Runnable r15) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.LoadDeletedConvListHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }
}
