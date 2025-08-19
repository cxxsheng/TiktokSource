package com.bytedance.im.core.internal.link.handler;

import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.link.handler.GetOpenConversationListHandler;
import com.bytedance.im.core.internal.manager.ConversationLastMsgInfoUpdateManager;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.GetOpenConvsRequestBody;
import com.bytedance.im.core.proto.GetOpenConvsResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.OpenConvsBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public class GetOpenConversationListHandler extends IMBaseHandler {
    public long d;
    public int e;
    public int f;
    public final int g;
    public final long h;
    public final ConcurrentHashMap<String, MessageBody> i;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE;
    }

    public final void G3() {
        getIMHandlerCenter().getConversationInfoList(this.g, new HashMap(this.i), false, new IRequestListener<List<SaveConvResult>>() { // from class: com.bytedance.im.core.internal.link.handler.GetOpenConversationListHandler.1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<SaveConvResult> list) {
                List<SaveConvResult> list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    Iterator<SaveConvResult> it = list2.iterator();
                    while (it.hasNext()) {
                        Conversation conversation = it.next().LIZIZ;
                        if (conversation != null && conversation.getLastMessage() == null) {
                            final GetOpenConversationListHandler getOpenConversationListHandler = GetOpenConversationListHandler.this;
                            new LoadMessageHandler(getOpenConversationListHandler.imSdkContext, new IRequestListener<List<Message>>() { // from class: com.bytedance.im.core.internal.link.handler.GetOpenConversationListHandler.2
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    GetOpenConversationListHandler getOpenConversationListHandler2 = GetOpenConversationListHandler.this;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("createLoadMessageListener onFailure: ");
                                    sb.append(iMError.toString());
                                    getOpenConversationListHandler2.loge("GetOpenConversationListHandler", StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(List<Message> list3) {
                                    final List<Message> list4 = list3;
                                    if (list4 != null && !list4.isEmpty()) {
                                        final GetOpenConversationListHandler getOpenConversationListHandler2 = GetOpenConversationListHandler.this;
                                        getOpenConversationListHandler2.getClass();
                                        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gW
                                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                            public final Object LJLJLLL() {
                                                GetOpenConversationListHandler getOpenConversationListHandler3 = getOpenConversationListHandler2;
                                                List<Message> list5 = list4;
                                                getOpenConversationListHandler3.getClass();
                                                Message message = list5.get(0);
                                                for (Message message2 : list5) {
                                                    if (message2.getOrderIndex() > message.getOrderIndex()) {
                                                        message = message2;
                                                    }
                                                }
                                                Conversation conversationI3 = getOpenConversationListHandler3.getIMConversationDaoReadDelegate().i3(message.getConversationId());
                                                if (ImSdkHighFreqSqlOpt2AB.LIZ(getOpenConversationListHandler3.imSdkContext)) {
                                                    if (((ConversationLastMsgInfoUpdateManager) getOpenConversationListHandler3.getInstance(ConversationLastMsgInfoUpdateManager.class)).h3(conversationI3, list5)) {
                                                        DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                                                        builder.LIZIZ();
                                                        getOpenConversationListHandler3.getIMConversationDaoDelegate().LJJIJIL(conversationI3, builder.LIZ());
                                                    }
                                                } else if (conversationI3 != null) {
                                                    conversationI3.setLastMessage(message);
                                                    getOpenConversationListHandler3.getIMConversationDaoDelegate().updateConversation(conversationI3);
                                                    return conversationI3;
                                                }
                                                return conversationI3;
                                            }
                                        };
                                        final GetOpenConversationListHandler getOpenConversationListHandler3 = GetOpenConversationListHandler.this;
                                        getOpenConversationListHandler3.getClass();
                                        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14fz
                                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                            public final void LLIIJI(Object obj) {
                                                GetOpenConversationListHandler getOpenConversationListHandler4 = getOpenConversationListHandler3;
                                                Conversation conversation2 = (Conversation) obj;
                                                if (conversation2 == null) {
                                                    getOpenConversationListHandler4.getClass();
                                                    return;
                                                }
                                                ConversationListModel conversationListModel = getOpenConversationListHandler4.getConversationListModel();
                                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                                builder.withOldReason(5);
                                                builder.withConversation(conversation2);
                                                builder.from("GetOpenConversationListHandler_onCallback");
                                                conversationListModel.k1(builder.build());
                                            }
                                        };
                                        Executor executorLLLLLLLLL = GetOpenConversationListHandler.this.getExecutorFactory().LLLLLLLLL();
                                        GetOpenConversationListHandler getOpenConversationListHandler4 = GetOpenConversationListHandler.this;
                                        DbTaskParams dbTaskParams = new DbTaskParams("GetOpenConversationListHandler_createLoadMessageListener", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
                                        dbTaskParams.LJFF = iTaskCallback;
                                        dbTaskParams.LJI = executorLLLLLLLLL;
                                        getOpenConversationListHandler4.executeDB(dbTaskParams);
                                        return;
                                    }
                                    GetOpenConversationListHandler getOpenConversationListHandler5 = GetOpenConversationListHandler.this;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("createLoadMessageListener.result: ");
                                    sb.append(list4);
                                    getOpenConversationListHandler5.logi("GetOpenConversationListHandler", StringBuilderCache.release(sb));
                                }
                            }).G3(conversation, conversation.getInboxType(), conversation.getConversationId(), conversation.getConversationShortId(), MessageDirection.OLDER, Long.MAX_VALUE, 20);
                        }
                    }
                }
            }
        });
        final ArrayList arrayList = new ArrayList(this.i.keySet());
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14di
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                GetOpenConversationListHandler getOpenConversationListHandler = this.a;
                List list = arrayList;
                getOpenConversationListHandler.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Conversation conversationLJLILLLLZI = getOpenConversationListHandler.getConversationListModel().LJLILLLLZI((String) it.next(), false);
                    if (conversationLJLILLLLZI != null) {
                        arrayList2.add(conversationLJLILLLLZI);
                    }
                }
                return arrayList2;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14g0
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                GetOpenConversationListHandler getOpenConversationListHandler = this.a;
                getOpenConversationListHandler.getClass();
                for (Conversation conversation : (List) obj) {
                    ConversationListModel conversationListModel = getOpenConversationListHandler.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversation);
                    builder.withOldReason(14);
                    builder.from("GetOpenConversationListHandler_onCallback");
                    conversationListModel.k1(builder.build());
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("GetOpenConversationListHandler_updateConversationListFromLocal", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
        this.i.clear();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_open_convs_body != null) {
            return true;
        }
        return false;
    }

    public final void F3(long j) {
        GetOpenConvsRequestBody.Builder builder = new GetOpenConvsRequestBody.Builder();
        builder.open_conv_limit(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
        builder.open_conv_reverse(Boolean.FALSE);
        builder.open_conv_version(Long.valueOf(j));
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_open_convs_body(builder.build());
        B3(this.g, builder2.build(), new Object[0]);
    }

    public GetOpenConversationListHandler(IMSdkContext iMSdkContext, int i) {
        super(IMCMD.GET_OPEN_CONV.getValue(), iMSdkContext);
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0L;
        this.g = i;
        this.h = getIMClient().getBridge().getUid();
        this.i = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            this.f = 0;
            GetOpenConvsResponseBody getOpenConvsResponseBody = requestItem.e.body.get_open_convs_body;
            StringBuilder sb = new StringBuilder();
            int i = 0;
            int i2 = 0;
            for (OpenConvsBody openConvsBody : getOpenConvsResponseBody.open_convs) {
                if (!TextUtils.isEmpty(openConvsBody.parent_con_id)) {
                    MessageBody.Builder builder = new MessageBody.Builder();
                    builder.conversation_id(openConvsBody.parent_con_id);
                    builder.conversation_short_id(openConvsBody.parent_con_short_id);
                    builder.conversation_type(openConvsBody.parent_conv_type);
                    builder.create_time(0L);
                    this.i.put(openConvsBody.parent_con_id, builder.build());
                    i++;
                    i2++;
                    if (i >= 20) {
                        logi("GetOpenConversationListHandler", "one page checkWait");
                        G3();
                        i = 0;
                    }
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(openConvsBody.parent_con_short_id);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("open conv ids: ");
            sb2.append(sb.toString());
            logi("GetOpenConversationListHandler", StringBuilderCache.release(sb2));
            if (i > 0) {
                logi("GetOpenConversationListHandler", "last page checkWait");
                G3();
            }
            this.e += i2;
            Boolean bool = getOpenConvsResponseBody.open_conv_has_more;
            Long l = getOpenConvsResponseBody.next_openconv_version;
            if (bool != null && bool.booleanValue() && l != null && l.longValue() > 0) {
                this.d = getOpenConvsResponseBody.next_openconv_version.longValue();
                F3(getOpenConvsResponseBody.next_openconv_version.longValue());
                logi("GetOpenConversationListHandler", "request next page open convs");
            }
            Boolean bool2 = getOpenConvsResponseBody.open_conv_has_more;
            Long l2 = getOpenConvsResponseBody.next_openconv_version;
            if (bool2 == null || !bool2.booleanValue() || l2 == null || l2.longValue() <= 0) {
                IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
                long j = this.e;
                long j2 = this.h;
                int i3 = this.g;
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_open_conv";
                teaEventMonitorBuilder.LIZ(Long.valueOf(j), "open_conv_count");
                teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "uid");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "inbox_type");
                teaEventMonitorBuilder.LJFF();
            }
        } else if (this.f > 3) {
            loge("GetOpenConversationListHandler", "error retry max times return");
        } else {
            synchronized (this) {
                this.f++;
            }
            loge("GetOpenConversationListHandler", "do error retry");
            F3(this.d);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("already open conv size ");
        sb3.append(this.e);
        logi("GetOpenConversationListHandler", StringBuilderCache.release(sb3));
    }
}
