package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.ThreadSubscribeStatus;
import com.bytedance.im.core.proto.UpdateThreadSubscribeStatusResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UpdateThreadSubscribeStatusHandler extends IMBaseHandler<Conversation> {
    public Conversation d;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.DEFAULT;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.update_thread_subscribe_status != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateThreadSubscribeStatusHandler(IMSdkContext imSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.UPDATE_THREAD_SUBSCRIBE_STATUS.getValue(), imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        boolean z;
        UpdateThreadSubscribeStatusResponseBody updateThreadSubscribeStatusResponseBody;
        ResponseBody responseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.p3() && z3(item)) {
            z = true;
        } else {
            z = false;
        }
        Response response = item.e;
        Conversation conversation = null;
        if (response != null && (responseBody = response.body) != null) {
            updateThreadSubscribeStatusResponseBody = responseBody.update_thread_subscribe_status;
        } else {
            updateThreadSubscribeStatusResponseBody = null;
        }
        if (z && updateThreadSubscribeStatusResponseBody != null) {
            ThreadSubscribeStatus threadSubscribeStatus = updateThreadSubscribeStatusResponseBody.status;
            if (threadSubscribeStatus == null) {
                threadSubscribeStatus = ThreadSubscribeStatus.DEFAULT;
            }
            int value = threadSubscribeStatus.getValue();
            Conversation conversation2 = this.d;
            if (conversation2 != null) {
                String conversationId = conversation2.getConversationId();
                int threadSubscribeStatus2 = conversation2.getThreadSubscribeStatus();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processResponse: threadId=");
                sb.append(conversationId);
                sb.append(", oldSubscribeStatus=");
                sb.append(threadSubscribeStatus2);
                sb.append(", newSubscribeStatus=");
                sb.append(value);
                logi("UpdateThreadSubscribeStatusHandler", StringBuilderCache.release(sb));
                conversation2.setThreadSubscribeStatus(value);
                if (threadSubscribeStatus2 != value) {
                    getIMConversationDaoDelegate().LJJJJJ(value, conversationId);
                }
                conversation = conversation2;
            }
            n3(conversation);
            return;
        }
        l3(IMError.LIZ(item));
    }
}
