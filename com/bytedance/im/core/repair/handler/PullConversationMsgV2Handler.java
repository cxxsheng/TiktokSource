package com.bytedance.im.core.repair.handler;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GetMessageInfoByIndexV2RangeRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PullConversationMsgV2Handler extends IMBaseHandler<Object> {
    public final int d;
    public final long e;
    public final boolean f;
    public final Map<String, Long> g;
    public final Set<String> h;
    public long i;
    public long j;
    public Conversation k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public long f7867m;
    public int n;
    public final Map<String, Set<Long>> o;
    public final Set<String> p;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(268435456)) {
            return ExecutorType.DEFAULT;
        }
        Intrinsics.checkNotNull(null);
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.get_message_info_by_index_v2_range_body != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r19, java.lang.Runnable r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.repair.handler.PullConversationMsgV2Handler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void F3(Conversation conversation, long j, long j2) {
        String conversationId;
        if (conversation != null && j >= getSPUtils().getBaseMsgIndexV2() && j <= j2 && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(conversationId);
            sb.append(" pull: [");
            sb.append(j);
            sb.append(", ");
            sb.append(j2);
            sb.append(']');
            logi(StringBuilderCache.release(sb));
            long conversationShortId = conversation.getConversationShortId();
            int conversationType = conversation.getConversationType();
            getMessageUtils().getClass();
            MessageDirection messageDirection = MessageDirection.OLDER;
            int inboxType = conversation.getInboxType();
            this.n = inboxType;
            GetMessageInfoByIndexV2RangeRequestBody.Builder builder = new GetMessageInfoByIndexV2RangeRequestBody.Builder();
            builder.conversation_id(conversationId);
            builder.conversation_short_id(Long.valueOf(conversationShortId));
            builder.conversation_type(Integer.valueOf(conversationType));
            builder.direction(messageDirection);
            builder.min_index_in_conversation_v2(Long.valueOf(j));
            builder.max_index_in_conversation_v2(Long.valueOf(j2));
            GetMessageInfoByIndexV2RangeRequestBody getMessageInfoByIndexV2RangeRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.get_message_info_by_index_v2_range_body(getMessageInfoByIndexV2RangeRequestBodyBuild);
            B3(inboxType, builder2.build(), new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullConversationMsgV2Handler(IMSdkContext iMSdkContext, int i, long j, boolean z, Map<String, Long> localMsgMapBefore, Set<String> filterMsgSet) {
        super(IMCMD.GET_MESSAGE_INFO_BY_INDEX_V2_RANGE.getValue(), iMSdkContext);
        Intrinsics.checkNotNullParameter(localMsgMapBefore, "localMsgMapBefore");
        Intrinsics.checkNotNullParameter(filterMsgSet, "filterMsgSet");
        this.d = i;
        this.e = j;
        this.f = z;
        this.g = localMsgMapBefore;
        this.h = filterMsgSet;
        this.l = "";
        this.o = new LinkedHashMap();
        this.p = new LinkedHashSet();
    }
}
