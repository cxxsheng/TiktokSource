package com.bytedance.im.core.internal.link.handler;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.ConversationMessage;
import com.bytedance.im.core.proto.GetMessageInfoByIndexV2RangeRequestBody;
import com.bytedance.im.core.proto.GetMessageInfoByIndexV2RangeResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessageInfo;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PullConversationOldestMsgHandler extends IMBaseHandler<List<? extends Message>> {
    public final List<Message> d;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.LOW, DbType.MSG);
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

    public final void F3(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        final String conversationId = conversation.getConversationId();
        long jMax = 1;
        if (!this.imSdkContext.isPigeon()) {
            jMax = Math.max(1L, Math.max(conversation.getMinIndex(), getSPUtils().F3(conversationId)));
        }
        Long l = (Long) executeReadBlock("PullOldestMsgHandler_pull", DbType.MSG, DbExePriority.LOW, 0L, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.PullConversationOldestMsgHandler$pull$maxIndexV2$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Long.valueOf(this.a.getIMMsgDaoDelegate().getMinIndexV2(conversationId));
            }
        });
        Intrinsics.checkNotNull(l);
        long jLongValue = Long.valueOf(Math.max(l.longValue(), 50)).longValue();
        if (jLongValue < jMax) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pull: indexV2 range invalid, minIndexV2=");
            sb.append(jMax);
            sb.append(", maxIndexV2=");
            sb.append(jLongValue);
            logi("PullOldestMsgHandler", StringBuilderCache.release(sb));
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "indexV2 range invalid";
            l3(iMError);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pull: convId=");
        sb2.append(conversation.getConversationId());
        sb2.append(", minIndexV2=");
        sb2.append(jMax);
        sb2.append(", maxIndexV2=");
        sb2.append(jLongValue);
        logi("PullOldestMsgHandler", StringBuilderCache.release(sb2));
        GetMessageInfoByIndexV2RangeRequestBody.Builder builder = new GetMessageInfoByIndexV2RangeRequestBody.Builder();
        builder.conversation_id(conversation.getConversationId());
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.min_index_in_conversation_v2(Long.valueOf(jMax));
        builder.max_index_in_conversation_v2(Long.valueOf(jLongValue));
        builder.direction(MessageDirection.NEWER);
        GetMessageInfoByIndexV2RangeRequestBody getMessageInfoByIndexV2RangeRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_message_info_by_index_v2_range_body(getMessageInfoByIndexV2RangeRequestBodyBuild);
        B3(conversation.getInboxType(), builder2.build(), new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullConversationOldestMsgHandler(IMSdkContext imSdkContext, IRequestListener<List<Message>> iRequestListener) {
        super(IMCMD.GET_MESSAGE_INFO_BY_INDEX_V2_RANGE.getValue(), imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.d = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        boolean z;
        GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody;
        ResponseBody responseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z2 = false;
        Object[] objArr = 0;
        if (item.p3() && z3(item)) {
            z = true;
        } else {
            z = false;
        }
        Response response = item.e;
        ISQLiteDatabase iSQLiteDatabaseG3 = null;
        if (response != null && (responseBody = response.body) != null) {
            getMessageInfoByIndexV2RangeResponseBody = responseBody.get_message_info_by_index_v2_range_body;
        } else {
            getMessageInfoByIndexV2RangeResponseBody = null;
        }
        if (z && getMessageInfoByIndexV2RangeResponseBody != null) {
            final List<MessageInfo> listEmptyList = getMessageInfoByIndexV2RangeResponseBody.infos;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List<ConversationMessage> listEmptyList2 = getMessageInfoByIndexV2RangeResponseBody.thread_messages;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                logi("PullOldestMsgHandler", "msg list empty");
                CollectionsKt__CollectionsKt.emptyList();
            } else {
                final ArrayList arrayList = new ArrayList();
                try {
                    if (!getIMDBManager().o3()) {
                        iSQLiteDatabaseG3 = getTransactionDelegate().g3("PullOldestMsgHandler.processResponse");
                        G3(0, listEmptyList, arrayList);
                    } else {
                        IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        iMMessageDBProxy.v3("", "PullOldestMsgHandler.processResponse", new Function0<Unit>() { // from class: com.bytedance.im.core.internal.link.handler.PullConversationOldestMsgHandler$processResponse$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                this.this$0.G3(objArr2, listEmptyList, arrayList);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                        ConversationThreadMessageProcessor.i3((ConversationThreadMessageProcessor) getInstance(ConversationThreadMessageProcessor.class), 0, listEmptyList2, "PullOldestMsgHandler");
                    }
                    getTransactionDelegate().h3(iSQLiteDatabaseG3, "PullOldestMsgHandler.processResponse", true);
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.PullConversationOldestMsgHandler", "prres1", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("PullOldestMsgHandler", th);
                        getIMPerfMonitor().V3(6, th);
                    } finally {
                        getTransactionDelegate().h3(iSQLiteDatabaseG3, "PullOldestMsgHandler.processResponse", false);
                    }
                }
            }
            Boolean bool = getMessageInfoByIndexV2RangeResponseBody.has_more;
            if (bool != null) {
                bool.booleanValue();
            }
            Long l = getMessageInfoByIndexV2RangeResponseBody.next_index_in_conversation_v2;
            if (l != null) {
                l.longValue();
            }
            CollectionsKt___CollectionsJvmKt.reverse(this.d);
            n3(this.d);
            return;
        }
        l3(IMError.LIZ(item));
    }

    public final void G3(int i, List<MessageInfo> list, List<Message> list2) {
        SaveMsgResult saveMsgResultO3;
        for (MessageInfo messageInfo : list) {
            if (messageInfo != null && messageInfo.body != null && getMessageUtils().r3(messageInfo.body, 0L) && (saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(i, messageInfo.body, true, 6)) != null && saveMsgResultO3.message != null) {
                MessageUtils messageUtils = getMessageUtils();
                int svrStatus = saveMsgResultO3.message.getSvrStatus();
                messageUtils.getClass();
                if (svrStatus == 0) {
                    Message message = saveMsgResultO3.message;
                    Intrinsics.checkNotNullExpressionValue(message, "message");
                    list2.add(message);
                }
            }
        }
    }
}
