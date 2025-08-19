package com.bytedance.im.core.repair.handler;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.proto.GetMessagesCheckInfoInConversationResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CheckConversationMsgV2Handler extends IMBaseHandler<Object> {
    public static final Companion g = new Companion();
    public String d;
    public long e;
    public long f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.READ, DbExePriority.LOW, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(67108864)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckConversationMsgV2Handler(IMSdkContext context) {
        super(IMCMD.GET_MESSAGES_CHECKINFO_IN_CONVERSATION.getValue(), context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "";
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.get_messages_checkinfo_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) throws NumberFormatException {
        List listEmptyList;
        boolean zLJIIL;
        int i;
        boolean z;
        Message lastMessage;
        String uuid;
        ResponseBody responseBody;
        GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody;
        List<Long> list;
        Intrinsics.checkNotNullParameter(item, "item");
        if (z3(item) && item.p3()) {
            String str = this.d;
            Response response = item.e;
            if (response == null || (responseBody = response.body) == null || (getMessagesCheckInfoInConversationResponseBody = responseBody.get_messages_checkinfo_in_conversation_body) == null || (list = getMessagesCheckInfoInConversationResponseBody.index_v2_list) == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (str.length() != 0 && !listEmptyList.isEmpty()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<Long> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
                getIMMsgDaoDelegate().checkMissedMsgIndexV2List(str, mutableList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" missIndexV2List: ");
                sb.append(getCommonUtil().LLLLIIL(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP));
                logi(StringBuilderCache.release(sb));
                Conversation conversation = getConversationListModel().getConversation(this.d);
                if (!this.imSdkContext.LIZIZ(DbType.CONV) && !enableKVSplit()) {
                    if (conversation != null && (lastMessage = conversation.getLastMessage()) != null && (uuid = lastMessage.getUuid()) != null && uuid.length() != 0) {
                        String uuid2 = conversation.getLastMessage().getUuid();
                        if (Intrinsics.areEqual(uuid2, getIMConversationKvDaoDelegate().get(this.d, "last_check_msg_leak_id"))) {
                            zLJIIL = true;
                        } else {
                            getIMConversationKvDaoDelegate().insertOrUpdateKV(this.d, "last_check_msg_leak_id", uuid2);
                            zLJIIL = false;
                        }
                    } else {
                        zLJIIL = false;
                    }
                } else {
                    zLJIIL = ConversationExtUtilKt.LJIIL(conversation, this.imSdkContext);
                }
                int size = mutableList.size();
                int size2 = listEmptyList.size();
                float f = (size * 1.0f) / size2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" totalCount: ");
                sb2.append(size2);
                sb2.append(", totalLeakCount: ");
                sb2.append(size);
                sb2.append(", leakRatio: ");
                sb2.append(f);
                sb2.append(", isDupCheck: ");
                sb2.append(zLJIIL);
                logi(StringBuilderCache.release(sb2));
                if (f > getCloudConfig().getConversationMsgRepairRatio()) {
                    Companion companion = g;
                    IMSdkContext iMSdkContext = this.imSdkContext;
                    long j = this.e;
                    long j2 = this.f;
                    companion.getClass();
                    Pair pairLIZ = Companion.LIZ(iMSdkContext, str, j, j2);
                    Map map = (Map) pairLIZ.getFirst();
                    Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet((Iterable) pairLIZ.getSecond());
                    mutableSet.addAll(getIMMsgDaoDelegate().t2(str));
                    i = size;
                    z = zLJIIL;
                    PullConversationMsgV2Handler pullConversationMsgV2Handler = new PullConversationMsgV2Handler(this.imSdkContext, size, jCurrentTimeMillis, zLJIIL, map, mutableSet);
                    long j3 = this.e;
                    long j4 = this.f;
                    if (str.length() != 0 && j3 >= pullConversationMsgV2Handler.getSPUtils().getBaseMsgIndexV2() && j3 <= j4) {
                        pullConversationMsgV2Handler.i = j3;
                        pullConversationMsgV2Handler.j = j4;
                        Conversation conversation2 = pullConversationMsgV2Handler.getConversationListModel().getConversation(str);
                        if (conversation2 != null) {
                            pullConversationMsgV2Handler.k = conversation2;
                            pullConversationMsgV2Handler.l = str;
                            pullConversationMsgV2Handler.F3(conversation2, j3, j4);
                        }
                    }
                } else {
                    i = size;
                    z = zLJIIL;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (i <= 0) {
                    getIMPerfMonitor().R3(0, 0, jCurrentTimeMillis2, str, "", null, true, z);
                }
            }
        }
    }

    public static final class Companion {
        public static Pair LIZ(IMSdkContext context, String conversationId, long j, long j2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            long conversationMinIndex = context.LJIIIZ().LJIJ().getConversationMinIndex(conversationId);
            if (!context.isPigeon()) {
                conversationMinIndex = Math.max(conversationMinIndex, context.LJIJJLI().F3(conversationId));
            }
            for (Message message : context.LJIIIZ().LIZLLL().getCheckMsgListByIndexV2Range(conversationId, new Range(j, j2))) {
                String uuid = message.getUuid();
                if (uuid == null) {
                    uuid = "";
                }
                long index = message.getIndex();
                long indexInConversationV2 = message.getIndexInConversationV2();
                int svrStatus = message.getSvrStatus();
                boolean zIsDeleted = message.isDeleted();
                if (index > conversationMinIndex && svrStatus == 0 && !zIsDeleted) {
                    linkedHashMap.put(uuid, Long.valueOf(indexInConversationV2));
                } else {
                    linkedHashSet.add(uuid);
                }
            }
            return new Pair(linkedHashMap, linkedHashSet);
        }
    }
}
