package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.proto.BatchDeleteConversationResponseBody;
import com.bytedance.im.core.proto.DeleteConversationRequestBody;
import com.bytedance.im.core.proto.DeleteStrangerConversationRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes37.dex */
public final class BatchDeleteConversationHandler extends BatchHandler<List<? extends String>> {
    public final LinkedHashMap<Integer, List<DeleteConversationRequestBody>> e;
    public final LinkedHashMap<Integer, List<DeleteStrangerConversationRequestBody>> f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public final void G3(final List<String> convIdList) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchDeleteConversationHandler$batchDeleteConversation$runnable$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                long minIndex;
                BatchDeleteConversationHandler batchDeleteConversationHandler = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("before batch-deleteConversation,convIdListSize=");
                sb.append(convIdList.size());
                batchDeleteConversationHandler.logi(StringBuilderCache.release(sb));
                ArrayList arrayList = new ArrayList();
                List<String> list = convIdList;
                BatchDeleteConversationHandler batchDeleteConversationHandler2 = this.a;
                for (String str : list) {
                    Conversation conversationLJLILLLLZI = batchDeleteConversationHandler2.getConversationListModel().LJLILLLLZI(str, true);
                    if (conversationLJLILLLLZI != null) {
                        long maxIndexV1 = batchDeleteConversationHandler2.getIMMsgDaoDelegate().getMaxIndexV1(str);
                        long jF3 = batchDeleteConversationHandler2.getSPUtils().F3(str);
                        Conversation conversation = batchDeleteConversationHandler2.getConversationListModel().a.get(str);
                        if (conversation != null) {
                            minIndex = conversation.getMinIndex();
                        } else {
                            minIndex = 0;
                        }
                        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(minIndex, RangesKt___RangesKt.coerceAtLeast(maxIndexV1, jF3)), conversationLJLILLLLZI.getLastMessageIndex());
                        batchDeleteConversationHandler2.getSPUtils().J4(jCoerceAtLeast, str);
                        ConversationSubInfo subInfo = conversationLJLILLLLZI.getSubInfo();
                        if (ImSdkWaitCheckerOptAB.LIZ(batchDeleteConversationHandler2.imSdkContext)) {
                            batchDeleteConversationHandler2.getDelayTaskWrapperManager().a.r3(conversationLJLILLLLZI.getInboxType(), conversationLJLILLLLZI.getConversationId());
                            if (subInfo != null) {
                                batchDeleteConversationHandler2.getDelayTaskWrapperManager().b.j3(conversationLJLILLLLZI.getInboxType(), Long.valueOf(subInfo.getShortId()));
                            }
                        } else {
                            batchDeleteConversationHandler2.getWaitChecker().s3(conversationLJLILLLLZI.getInboxType(), conversationLJLILLLLZI.getConversationId());
                            if (subInfo != null) {
                                batchDeleteConversationHandler2.getWaitChecker().t3(conversationLJLILLLLZI.getInboxType(), Long.valueOf(subInfo.getShortId()));
                            }
                        }
                        if (!((DeleteConversationUtil) batchDeleteConversationHandler2.getInstance(DeleteConversationUtil.class)).g3(conversationLJLILLLLZI, jCoerceAtLeast, false)) {
                            String tag = ImsdkModuleTag.CLEAR_CHAT_STORAGE.getTag();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("batchDeleteConversation in db is failed,cid=");
                            sb2.append(str);
                            batchDeleteConversationHandler2.logi(tag, StringBuilderCache.release(sb2));
                            arrayList.add(str);
                        } else if (conversationLJLILLLLZI.isStranger()) {
                            DeleteStrangerConversationRequestBody.Builder builder = new DeleteStrangerConversationRequestBody.Builder();
                            builder.conversation_short_id(Long.valueOf(conversationLJLILLLLZI.getConversationShortId()));
                            DeleteStrangerConversationRequestBody deleteStrangerConversationRequestBodyBuild = builder.build();
                            if (!batchDeleteConversationHandler2.f.containsKey(Integer.valueOf(conversationLJLILLLLZI.getInboxType()))) {
                                batchDeleteConversationHandler2.f.put(Integer.valueOf(conversationLJLILLLLZI.getInboxType()), new ArrayList());
                            }
                            List<DeleteStrangerConversationRequestBody> list2 = batchDeleteConversationHandler2.f.get(Integer.valueOf(conversationLJLILLLLZI.getInboxType()));
                            if (list2 != null) {
                                Intrinsics.checkNotNull(deleteStrangerConversationRequestBodyBuild);
                                list2.add(deleteStrangerConversationRequestBodyBuild);
                            }
                        } else {
                            ConversationUnreadCountInfo convUnreadCountInfo = conversationLJLILLLLZI.getConvUnreadCountInfo();
                            if (convUnreadCountInfo != null) {
                                convUnreadCountInfo.LIZ();
                            }
                            DeleteConversationRequestBody.Builder builder2 = new DeleteConversationRequestBody.Builder();
                            builder2.conversation_id(conversationLJLILLLLZI.getConversationId());
                            builder2.conversation_short_id(Long.valueOf(conversationLJLILLLLZI.getConversationShortId()));
                            builder2.conversation_type(Integer.valueOf(conversationLJLILLLLZI.getConversationType()));
                            builder2.last_message_index(Long.valueOf(jCoerceAtLeast));
                            builder2.last_message_index_v2(Long.valueOf(conversationLJLILLLLZI.getMaxIndexV2()));
                            builder2.badge_count(Integer.valueOf(conversationLJLILLLLZI.getBadgeCount()));
                            builder2.mute_badge_count_infos(ConversationExtUtilKt.LJIIIIZZ(conversationLJLILLLLZI, batchDeleteConversationHandler2.imSdkContext));
                            ConversationUnreadCountInfo.Factory factory = ConversationUnreadCountInfo.LIZIZ;
                            ConversationUnreadCountInfo convUnreadCountInfo2 = conversationLJLILLLLZI.getConvUnreadCountInfo();
                            factory.getClass();
                            builder2.conv_unread_union(ConversationUnreadCountInfo.Factory.LIZIZ(convUnreadCountInfo2));
                            if (ImSupportThreadSettings.LIZ(batchDeleteConversationHandler2.imSdkContext)) {
                                builder2.total_thread_important_badge_count(Integer.valueOf(conversationLJLILLLLZI.getTotalThreadImportantBadgeCount()));
                            }
                            if (!batchDeleteConversationHandler2.e.containsKey(Integer.valueOf(conversationLJLILLLLZI.getInboxType()))) {
                                batchDeleteConversationHandler2.e.put(Integer.valueOf(conversationLJLILLLLZI.getInboxType()), new ArrayList());
                            }
                            List<DeleteConversationRequestBody> list3 = batchDeleteConversationHandler2.e.get(Integer.valueOf(conversationLJLILLLLZI.getInboxType()));
                            if (list3 != null) {
                                DeleteConversationRequestBody deleteConversationRequestBodyBuild = builder2.build();
                                Intrinsics.checkNotNullExpressionValue(deleteConversationRequestBodyBuild, "build(...)");
                                list3.add(deleteConversationRequestBodyBuild);
                            }
                        }
                    }
                }
                this.a.getIMConversationDaoDelegate().LJJ(true);
                return arrayList;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchDeleteConversationHandler$batchDeleteConversation$callback$1
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Integer numValueOf;
                List list = (List) obj;
                BatchDeleteConversationHandler batchDeleteConversationHandler = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("after batch-deleteConversation,failedListSize=");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                batchDeleteConversationHandler.logi(StringBuilderCache.release(sb));
                this.a.n3(list);
                final BatchDeleteConversationHandler batchDeleteConversationHandler2 = this.a;
                batchDeleteConversationHandler2.getExecutorFactory().I0().execute(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchDeleteConversationHandler$deleteConvInRemoteAsync$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        for (Map.Entry<Integer, List<DeleteConversationRequestBody>> entry : batchDeleteConversationHandler2.e.entrySet()) {
                            int iIntValue = entry.getKey().intValue();
                            List listChunked = CollectionsKt___CollectionsKt.chunked(entry.getValue(), 20);
                            BatchDeleteConversationHandler batchDeleteConversationHandler3 = batchDeleteConversationHandler2;
                            Iterator it = listChunked.iterator();
                            while (it.hasNext()) {
                                batchDeleteConversationHandler3.F3(new ALambdaS129S0201000_41(batchDeleteConversationHandler3, (BatchDeleteConversationHandler) iIntValue, (int) it.next(), (List<DeleteConversationRequestBody>) 1));
                            }
                        }
                    }
                });
                batchDeleteConversationHandler2.getExecutorFactory().LLIILII().execute(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchDeleteConversationHandler$deleteConvInRemoteAsync$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BatchDeleteStrangerConversationHandler batchDeleteStrangerConversationHandler = new BatchDeleteStrangerConversationHandler(batchDeleteConversationHandler2.imSdkContext, null);
                        LinkedHashMap<Integer, List<DeleteStrangerConversationRequestBody>> batchDeleteStrangerConvInfo = batchDeleteConversationHandler2.f;
                        Intrinsics.checkNotNullParameter(batchDeleteStrangerConvInfo, "batchDeleteStrangerConvInfo");
                        batchDeleteStrangerConversationHandler.logi(ImsdkModuleTag.CLEAR_CHAT_STORAGE.getTag(), "start-batchDeleteStranger");
                        for (Map.Entry<Integer, List<DeleteStrangerConversationRequestBody>> entry : batchDeleteStrangerConvInfo.entrySet()) {
                            int iIntValue = entry.getKey().intValue();
                            Iterator it = CollectionsKt___CollectionsKt.chunked(entry.getValue(), 20).iterator();
                            while (it.hasNext()) {
                                batchDeleteStrangerConversationHandler.F3(new ALambdaS129S0201000_41(batchDeleteStrangerConversationHandler, (BatchDeleteStrangerConversationHandler) iIntValue, (int) it.next(), (List<DeleteStrangerConversationRequestBody>) 2));
                            }
                        }
                        batchDeleteStrangerConversationHandler.logi(ImsdkModuleTag.CLEAR_CHAT_STORAGE.getTag(), "end-batchDeleteStranger");
                    }
                });
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("batchDeleteConversation", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    public BatchDeleteConversationHandler(IMSdkContext iMSdkContext, IRequestListener<List<String>> iRequestListener) {
        super(IMCMD.BATCH_MARK_CONVERSATION_DELETE.getValue(), iMSdkContext, iRequestListener);
        this.e = new LinkedHashMap<>();
        this.f = new LinkedHashMap<>();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        String string;
        ResponseBody responseBody;
        BatchDeleteConversationResponseBody batchDeleteConversationResponseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        String tag = ImsdkModuleTag.CLEAR_CHAT_STORAGE.getTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result-batchDeleteStranger,res = ");
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && (batchDeleteConversationResponseBody = responseBody.batch_delete_conversation_body) != null) {
            string = batchDeleteConversationResponseBody.toString();
        } else {
            string = null;
        }
        sb.append(string);
        logi(tag, StringBuilderCache.release(sb));
    }
}
