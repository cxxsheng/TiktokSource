package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageByInitRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RetryInitConversationKvHandler extends IMBaseHandler<Boolean> {
    public int d;
    public int e;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.SPLIT_KV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.message_by_init != null) {
            return true;
        }
        return false;
    }

    public final void F3(long j) {
        MessageByInitRequestBody.Builder builder = new MessageByInitRequestBody.Builder();
        builder.page(Integer.valueOf(this.d));
        if (j > 0) {
            builder.version(Long.valueOf(j));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.message_by_init(builder.build());
        RequestBody requestBodyBuild = builder2.build();
        SendRequestParams sendRequestParams = new SendRequestParams();
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("RetryInitConversationKvHandler", true);
        sendRequestParams.LIZJ = traceLog;
        sendRequestParams.LIZIZ = this.e;
        sendRequestParams.LIZ = requestBodyBuild;
        D3(sendRequestParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryInitConversationKvHandler(IMSdkContext imSdkContext, IRequestListener<Boolean> listener) {
        super(IMCMD.GET_MESSAGE_BY_INIT.getValue(), imSdkContext, listener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = 1;
        this.e = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a8  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r19, java.lang.Runnable r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.RetryInitConversationKvHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }
}
