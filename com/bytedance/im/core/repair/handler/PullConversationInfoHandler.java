package com.bytedance.im.core.repair.handler;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CheckConvReportUtils;
import com.bytedance.im.core.internal.utils.ConversationCheckEventUtils;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.im.core.proto.ConversationCheckInfo;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.GetConversationInfoListV2RequestBody;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.repair.handler.PullConversationInfoHandler;
import com.bytedance.im.core.report.ReportManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class PullConversationInfoHandler extends IMBaseHandler {
    public volatile boolean d;
    public CheckConvReportUtils e;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (useHandlerExecutor(134217728)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    /* renamed from: com.bytedance.im.core.repair.handler.PullConversationInfoHandler$1, reason: invalid class name */
    public class AnonymousClass1 implements IRequestListener<MessageBody> {
        public final /* synthetic */ ConversationInfoV2 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ RequestItem c;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) throws JSONException {
            CheckConvReportUtils checkConvReportUtils = PullConversationInfoHandler.this.e;
            if (checkConvReportUtils != null) {
                checkConvReportUtils.g3(null);
            }
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(MessageBody messageBody) {
            final MessageBody messageBody2 = messageBody;
            if (messageBody2 != null) {
                Integer num = messageBody2.status;
                if (num != null && num.intValue() == 1) {
                    HashMap map = new HashMap();
                    map.put("conversation_id", messageBody2.conversation_id);
                    map.put("msg_id", String.valueOf(messageBody2.server_message_id));
                    PullConversationInfoHandler.this.getReportManager().h3(ClientMetricType.COUNTER, "conversation_repair_last_msg_disable", map);
                }
                final ConversationInfoV2 conversationInfoV2 = this.a;
                final int i = this.b;
                final RequestItem requestItem = this.c;
                ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14em
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() throws JSONException {
                        Conversation conversation;
                        int i2;
                        Boolean bool;
                        PullConversationInfoHandler.AnonymousClass1 anonymousClass1 = this.a;
                        ConversationInfoV2 conversationInfoV22 = conversationInfoV2;
                        int i3 = i;
                        MessageBody messageBody3 = messageBody2;
                        RequestItem requestItem2 = requestItem;
                        PullConversationInfoHandler pullConversationInfoHandler = PullConversationInfoHandler.this;
                        long jLIZ = KtUtils.LIZ(requestItem2);
                        pullConversationInfoHandler.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SaveConvResult saveConvResultI3 = pullConversationInfoHandler.getGetConversationInfoHandlerMultiInstanceExt().i3(i3, messageBody3.create_time.longValue(), conversationInfoV22, jLIZ);
                        if (saveConvResultI3 != null && (conversation = saveConvResultI3.LIZIZ) != null && saveConvResultI3.LIZJ) {
                            pullConversationInfoHandler.getConversationListModel().z3(conversation, "PullConversationInfoHandler");
                            ParticipantsPage participantsPage = conversationInfoV22.first_page_participants;
                            if (participantsPage != null && (bool = participantsPage.has_more) != null && bool.booleanValue()) {
                                new LoadMemberHandler(pullConversationInfoHandler.imSdkContext).G3(conversation.getConversationId());
                            }
                            HashMap map2 = new HashMap();
                            map2.put("conversation_id", conversation.getConversationId());
                            ReportManager reportManager = pullConversationInfoHandler.getReportManager();
                            ClientMetricType clientMetricType = ClientMetricType.COUNTER;
                            reportManager.h3(clientMetricType, "repaired_conversation", map2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("leak cid:");
                            sb.append(conversation.getConversationId());
                            sb.append(", msgId:");
                            sb.append(messageBody3.server_message_id);
                            sb.append(", inboxType: ");
                            sb.append(i3);
                            pullConversationInfoHandler.logi(StringBuilderCache.release(sb));
                            if (!pullConversationInfoHandler.d) {
                                pullConversationInfoHandler.getReportManager().h3(clientMetricType, "conversation_repair_performed", null);
                                if (conversationInfoV22.conversation_type.intValue() == IMEnum.ConversationType.GROUP_CHAT) {
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                pullConversationInfoHandler.getIMPerfMonitor().Q3(1, i2, false, conversation.getConversationId(), messageBody3.server_message_id.longValue(), 2, -1, -1L, System.currentTimeMillis() - jCurrentTimeMillis, pullConversationInfoHandler.getConversationCheckEventUtils().g3(), -1, i3);
                                ConversationCheckEventUtils conversationCheckEventUtils = pullConversationInfoHandler.getConversationCheckEventUtils();
                                String cid = conversation.getConversationId();
                                conversationCheckEventUtils.getClass();
                                Intrinsics.checkNotNullParameter(cid, "cid");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("cid: ");
                                sb2.append(cid);
                                sb2.append(" init time: ");
                                sb2.append(conversationCheckEventUtils.getSPUtils().o3());
                                sb2.append(" isIn2Days: ");
                                sb2.append(conversationCheckEventUtils.g3());
                                conversationCheckEventUtils.logi(StringBuilderCache.release(sb2));
                                pullConversationInfoHandler.d = true;
                            }
                            CheckConvReportUtils checkConvReportUtils = pullConversationInfoHandler.e;
                            if (checkConvReportUtils != null) {
                                checkConvReportUtils.g3(conversation);
                            }
                        }
                        return null;
                    }
                };
                PullConversationInfoHandler pullConversationInfoHandler = PullConversationInfoHandler.this;
                DbTaskParams dbTaskParams = new DbTaskParams("PullConversationInfoHandler_processResponse", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                dbTaskParams.LJI = PullConversationInfoHandler.this.getExecutorFactory().LLLLZLLIL();
                pullConversationInfoHandler.executeDB(dbTaskParams);
            }
        }

        public AnonymousClass1(ConversationInfoV2 conversationInfoV2, int i, RequestItem requestItem) {
            this.a = conversationInfoV2;
            this.b = i;
            this.c = requestItem;
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_conversation_info_list_v2_body != null && requestItem.e.body.get_conversation_info_list_v2_body.conversation_info_list != null) {
            return true;
        }
        return false;
    }

    public PullConversationInfoHandler(IMSdkContext iMSdkContext, int i) {
        super(IMCMD.GET_CONVERSATION_INFO_LIST_V2.getValue(), iMSdkContext);
        this.d = false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        List<ConversationInfoV2> list;
        Boolean bool;
        int iIntValue = requestItem.d.inbox_type.intValue();
        if (requestItem.p3() && z3(requestItem) && (list = requestItem.e.body.get_conversation_info_list_v2_body.conversation_info_list) != null && !list.isEmpty()) {
            this.e = new CheckConvReportUtils(this.imSdkContext, list.size());
            for (ConversationInfoV2 conversationInfoV2 : list) {
                if (conversationInfoV2 != null && ((bool = conversationInfoV2.is_participant) == null || bool.booleanValue())) {
                    new PullConversationMsgHandler(this.imSdkContext, new AnonymousClass1(conversationInfoV2, iIntValue, requestItem)).G3(iIntValue, conversationInfoV2.conversation_short_id.longValue(), conversationInfoV2.conversation_type.intValue(), 0L, conversationInfoV2.conversation_id);
                }
            }
        }
    }

    public final void F3(int i, List<ConversationCheckInfo> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (ConversationCheckInfo conversationCheckInfo : list) {
                if (conversationCheckInfo != null) {
                    GetConversationInfoV2RequestBody.Builder builder = new GetConversationInfoV2RequestBody.Builder();
                    builder.conversation_id(conversationCheckInfo.conversation_id);
                    builder.conversation_short_id(conversationCheckInfo.conversation_short_id);
                    builder.conversation_type(conversationCheckInfo.conversation_type);
                    builder.member_param(getGroupMemberHelper().j3(conversationCheckInfo.conversation_type.intValue(), "PullConversationInfoHandler "));
                    arrayList.add(builder.build());
                    if (arrayList.size() == 50) {
                        RequestBody.Builder builder2 = new RequestBody.Builder();
                        builder2.get_conversation_info_list_v2_body(new GetConversationInfoListV2RequestBody(arrayList));
                        B3(i, builder2.build(), new Object[0]);
                        arrayList = new ArrayList();
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                RequestBody.Builder builder3 = new RequestBody.Builder();
                builder3.get_conversation_info_list_v2_body(new GetConversationInfoListV2RequestBody(arrayList));
                B3(i, builder3.build(), new Object[0]);
            }
        }
    }
}
