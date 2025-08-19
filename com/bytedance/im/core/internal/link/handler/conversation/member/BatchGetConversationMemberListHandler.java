package com.bytedance.im.core.internal.link.handler.conversation.member;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.BatchGetConversationMemberListRequestBody;
import com.bytedance.im.core.proto.BatchGetConversationMemberListResponseBody;
import com.bytedance.im.core.proto.GetConversationMemberListRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BatchGetConversationMemberListHandler extends BaseGetConversationMemberListHandler<List<? extends GetConvMemberListResult>> {
    public final Map<String, Long> d;
    public final Map<String, ProcessResult> e;
    public final Map<String, HashMap<Long, Member>> f;
    public final Map<String, Conversation> g;

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final String H3() {
        return "BatchGetConvMemberList";
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler, com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BatchGetConversationMemberListHandler(IMSdkContext imSdkContext) {
        this(imSdkContext, null);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final HashMap<Long, Member> F3(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        return (HashMap) ((LinkedHashMap) this.f).get(convId);
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final long G3(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Long l = (Long) ((LinkedHashMap) this.d).get(convId);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public final boolean O3(List<ProcessResult> list) {
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = true;
            while (it.hasNext()) {
                if (!M3((ProcessResult) it.next()) || !z) {
                    z = false;
                }
            }
            return z;
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && (batchGetConversationMemberListResponseBody = responseBody.batch_get_conversation_member_list_body) != null && batchGetConversationMemberListResponseBody.batch_member_list != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final void K3(String convId, HashMap<Long, Member> convMemberMap) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(convMemberMap, "convMemberMap");
        this.f.put(convId, convMemberMap);
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final void L3(long j, String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        this.d.put(convId, Long.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchGetConversationMemberListHandler(IMSdkContext imSdkContext, IRequestListener<List<GetConvMemberListResult>> iRequestListener) {
        super(IMCMD.BATCH_GET_CONVERSATION_MEMBER_LIST.getValue(), imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
    }

    public final void N3(int i, List<GetConversationMemberListRequestBody> list) {
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        BatchGetConversationMemberListRequestBody.Builder builder = new BatchGetConversationMemberListRequestBody.Builder();
        builder.batch_member_list(list);
        BatchGetConversationMemberListRequestBody batchGetConversationMemberListRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.batch_get_conversation_member_list_body(batchGetConversationMemberListRequestBodyBuild);
        B3(i, builder2.build(), new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0232  */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.bytedance.im.core.client.mi.AbstractMultiInstanceObject, com.bytedance.im.core.internal.link.handler.IMBaseHandler, com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler, com.bytedance.im.core.internal.link.handler.conversation.member.BatchGetConversationMemberListHandler, com.bytedance.im.core.mi.MultiInstanceBaseForIMClient, com.bytedance.im.core.mi.MultiInstanceBaseObject] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r29, java.lang.Runnable r30) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.member.BatchGetConversationMemberListHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }
}
