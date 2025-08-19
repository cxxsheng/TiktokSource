package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.ClearDeletedConversationResponseBody;
import com.bytedance.im.core.proto.DeletedConversationBasicInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.utils.recycle.DeletedConvBean;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ClearDeletedConvListHandler extends BatchHandler<List<? extends String>> {
    public final ConcurrentLinkedQueue<String> e;
    public final AtomicInteger f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.clear_deleted_conversation_body != null) {
            return true;
        }
        return false;
    }

    public final void G3(List<DeletedConvBean> list) {
        if (list.isEmpty()) {
            n3(Collections.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (DeletedConvBean deletedConvBean : list) {
            DeletedConversationBasicInfo.Builder builder = new DeletedConversationBasicInfo.Builder();
            builder.conversation_id(deletedConvBean.LIZ);
            builder.conversation_short_id(Long.valueOf(deletedConvBean.LIZIZ));
            builder.conversation_type(Integer.valueOf(deletedConvBean.LIZJ));
            arrayList.add(builder.build());
        }
        List listChunked = CollectionsKt___CollectionsKt.chunked(arrayList, 20);
        this.f.set(listChunked.size());
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            F3(new ALambdaS566S0200000_41(this, (ClearDeletedConvListHandler) it.next(), (List<DeletedConversationBasicInfo>) 34));
        }
    }

    public ClearDeletedConvListHandler(IMSdkContext iMSdkContext, IRequestListener<List<String>> iRequestListener) {
        super(IMCMD.CLEAR_DELETED_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
        this.e = new ConcurrentLinkedQueue<>();
        this.f = new AtomicInteger(0);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        ResponseBody responseBody;
        ClearDeletedConversationResponseBody clearDeletedConversationResponseBody;
        List<DeletedConversationBasicInfo> list;
        Intrinsics.checkNotNullParameter(item, "item");
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && (clearDeletedConversationResponseBody = responseBody.clear_deleted_conversation_body) != null && (list = clearDeletedConversationResponseBody.success) != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.e.add(((DeletedConversationBasicInfo) it.next()).conversation_id);
            }
        }
        if (this.f.get() <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("永久删除会话_cmd=");
            sb.append(this.a);
            sb.append("_回调业务_size=");
            sb.append(this.e.size());
            logi(StringBuilderCache.release(sb));
            if (!this.e.isEmpty()) {
                n3(CollectionsKt___CollectionsKt.toList(this.e));
            } else {
                m3(item.e);
            }
        }
    }
}
