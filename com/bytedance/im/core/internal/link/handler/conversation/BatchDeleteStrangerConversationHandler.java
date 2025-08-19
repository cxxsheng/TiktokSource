package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.BatchDeleteStrangerConversationResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BatchDeleteStrangerConversationHandler extends BatchHandler<List<? extends String>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public BatchDeleteStrangerConversationHandler(IMSdkContext iMSdkContext, IRequestListener<List<String>> iRequestListener) {
        super(IMCMD.BATCH_DELETE_STRANGER_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        String string;
        ResponseBody responseBody;
        BatchDeleteStrangerConversationResponseBody batchDeleteStrangerConversationResponseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        String tag = ImsdkModuleTag.CLEAR_CHAT_STORAGE.getTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result-batchDeleteStranger,res = ");
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && (batchDeleteStrangerConversationResponseBody = responseBody.batch_delete_stranger_conversation_body) != null) {
            string = batchDeleteStrangerConversationResponseBody.toString();
        } else {
            string = null;
        }
        sb.append(string);
        logi(tag, StringBuilderCache.release(sb));
    }
}
