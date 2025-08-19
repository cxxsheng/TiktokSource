package com.bytedance.im.core.internal.link.handler;

import O.O;
import X.C20364414fX;
import X.C20365714fk;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.exp.ImSdkDeleteConversationOptAB;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.CmdHandleResultType;
import com.bytedance.im.core.internal.link.handler.CommandMessageHandler;
import com.bytedance.im.core.internal.link.handler.CommandMessageHandler.AnonymousClass12;
import com.bytedance.im.core.internal.link.handler.bean.MemberVersionContinueCheck;
import com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetMessageByIdHandler;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task_manage.delay_task.param.GetConvSubInfoTaskParam;
import com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvSubInfoDelayTaskWrapper;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.IMDebugUtils;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CheckCmdReceivedCompleteInfo;
import com.bytedance.im.core.model.CmdNotCompleteInfo;
import com.bytedance.im.core.model.CmdReceivedVersionRangeManager;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.CommandMsgMuteReadBadgeCountInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.FeedShareEndCommandMessage;
import com.bytedance.im.core.model.GroupMemberHelper;
import com.bytedance.im.core.model.IAspectWrapper;
import com.bytedance.im.core.model.IAspectWrapper$FilterMsgParam$Builder$build$1;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.MarkCommandMessage;
import com.bytedance.im.core.model.MarkMessageListModel;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ParticipantDiffInfo;
import com.bytedance.im.core.model.SendMessageCheck;
import com.bytedance.im.core.model.SilentCommandMessage;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.VoipCommandMessage;
import com.bytedance.im.core.model.metrics.MissFeedShareCmdMessage;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.MuteMessageType;
import com.bytedance.im.core.proto.MuteReadBadgeCountInfo;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.proto.StatusCode;
import com.bytedance.im.core.proto.ThreadReadBadgeCountInfo;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.aggregation.BaseAggregationTask;
import com.bytedance.im.core.utils.aggregation.GetConvMemberListManualTriggerTask;
import com.bytedance.im.core.utils.aggregation.GetConvMemberListTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class CommandMessageHandler extends MultiInstanceBaseObject {

    /* renamed from: com.bytedance.im.core.internal.link.handler.CommandMessageHandler$9, reason: invalid class name */
    public class AnonymousClass9 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Conversation a;

        @Override // java.lang.Runnable
        public final void run() {
            CommandMessageHandler.this.getConversationListModel().s3(this.a);
        }

        public AnonymousClass9(Conversation conversation) {
            this.a = conversation;
        }
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.CommandMessageHandler$8, reason: invalid class name */
    public class AnonymousClass8 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Conversation a;

        @Override // java.lang.Runnable
        public final void run() {
            ConversationListModel conversationListModel = CommandMessageHandler.this.getConversationListModel();
            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
            builder.withConversation(this.a);
            builder.LIZ.LIZJ = true;
            builder.withOldReason(4);
            builder.withNewReason(IMEnum.ConversationChangeReason.LEAVE_CONVERSATION);
            builder.from("reloadLocalConversation");
            conversationListModel.k1(builder.build());
        }

        public AnonymousClass8(Conversation conversation) {
            this.a = conversation;
        }
    }

    public CommandMessageHandler(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.CommandMessageHandler$12, reason: invalid class name */
    public class AnonymousClass12 implements IRequestListener<Message> {
        public AnonymousClass12() {
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            CommandMessageHandler commandMessageHandler = CommandMessageHandler.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommandMessageHandlerhandleMsgVisible GetMessageById 失败 = ");
            sb.append(iMError.toString());
            commandMessageHandler.logi(StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(Message message) {
            final Message message2 = message;
            CommandMessageHandler commandMessageHandler = CommandMessageHandler.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommandMessageHandlerhandleMsgVisible GetMessageById 成功 = ");
            sb.append(message2.toString());
            commandMessageHandler.logi(StringBuilderCache.release(sb));
            ObserverUtils observerUtils = CommandMessageHandler.this.getObserverUtils();
            observerUtils.getClass();
            observerUtils.onUpdateMessage(Collections.singletonList(message2), 9);
            final CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
            commandMessageHandler2.getClass();
            commandMessageHandler2.executeDB(new DbTaskParams("updateMsgBySinglePull", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14gX
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final boolean z;
                    final CommandMessageHandler commandMessageHandler3 = commandMessageHandler2;
                    final Message message3 = message2;
                    final boolean zJ3 = commandMessageHandler3.J3(message3);
                    final Conversation conversation = commandMessageHandler3.getIMConversationDaoDelegate().getConversation(message3.getConversationId());
                    if (conversation != null && conversation.getLastMessage() != null) {
                        long jComputeUnreadCount = commandMessageHandler3.getIMConversationDaoDelegate().computeUnreadCount(conversation);
                        if (jComputeUnreadCount != conversation.getUnreadCount()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        conversation.setUnreadCount(jComputeUnreadCount);
                        if (message3.getUuid().equals(conversation.getLastMessage().getUuid()) && message3.getIndex() > conversation.getLastMessageIndex()) {
                            conversation.setLastMessage(message3);
                            conversation.setLastMessageIndex(message3.getIndex());
                            z = true;
                        }
                        if (ImSdkHighFreqSqlOpt2AB.LIZ(commandMessageHandler3.imSdkContext)) {
                            DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                            builder.LJIILJJIL = true;
                            builder.LJIILL = true;
                            builder.LIZIZ();
                            commandMessageHandler3.getIMConversationDaoDelegate().LJJIJIL(conversation, builder.LIZ());
                        } else {
                            commandMessageHandler3.getIMConversationDaoDelegate().updateConversation(conversation);
                        }
                        commandMessageHandler3.getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.13
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                CommandMessageHandler.this.getObserverUtils().onUpdateMessage(Collections.singletonList(message3), -1);
                                if (z || zJ3) {
                                    ConversationListModel conversationListModel = CommandMessageHandler.this.getConversationListModel();
                                    UpdateConversationInfo.Builder builder2 = new UpdateConversationInfo.Builder();
                                    builder2.LIZ.conversations = new Conversation[]{conversation};
                                    builder2.withOldReason(2);
                                    builder2.from("CommandMessage_updateMsgBySinglePull");
                                    conversationListModel.k1(builder2.build());
                                }
                            }
                        });
                        return null;
                    }
                    return null;
                }
            }));
        }
    }

    public static boolean A3(MessageBody messageBody) {
        if (messageBody != null) {
            if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.getValue() || messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_IM_SYNC.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean J3(Message message) {
        List<Long> mentionIds;
        if (message.isRecalled() && (mentionIds = message.getMentionIds()) != null && !mentionIds.isEmpty()) {
            return getIMMentionDaoDelegate().delete(message.getConversationId(), message.getUuid());
        }
        return false;
    }

    public final void u3(MessageBody messageBody) {
        String safeString;
        if (messageBody.ext != null) {
            safeString = getCommonUtil().getSafeString(messageBody.ext.get("s:client_message_id"));
        } else {
            safeString = "";
        }
        if (!TextUtils.isEmpty(safeString)) {
            F3(messageBody, safeString);
        }
    }

    public final boolean z3(MessageBody messageBody) {
        if (messageBody != null) {
            if (messageBody.message_type.intValue() >= MessageType.MESSAGE_TYPE_COMMAND.getValue() || messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.getValue() || messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_IM_SYNC.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B3(CommandMessage commandMessage) {
        ThreadReadBadgeCountInfo threadReadBadgeCountInfo;
        ArrayList arrayList = new ArrayList();
        List<CommandMsgMuteReadBadgeCountInfo> list = commandMessage.LJIIZILJ;
        if (list != null) {
            for (CommandMsgMuteReadBadgeCountInfo commandMsgMuteReadBadgeCountInfo : list) {
                ConvertUtils convertUtils = getConvertUtils();
                int i = commandMsgMuteReadBadgeCountInfo.LIZ;
                convertUtils.getClass();
                MuteMessageType muteMessageTypeV3 = ConvertUtils.v3(i);
                if (muteMessageTypeV3 != null) {
                    arrayList.add(new MuteReadBadgeCountInfo(muteMessageTypeV3, Integer.valueOf(commandMsgMuteReadBadgeCountInfo.LIZIZ)));
                }
            }
        }
        if (commandMessage.LJIJJLI <= 0 && commandMessage.LJIL <= 0) {
            threadReadBadgeCountInfo = null;
        } else {
            threadReadBadgeCountInfo = new ThreadReadBadgeCountInfo(Integer.valueOf(commandMessage.LJIJJLI), Integer.valueOf(commandMessage.LJIL));
        }
        return C3(commandMessage.LIZJ, commandMessage.LIZLLL, commandMessage.LJFF, commandMessage.LJI, commandMessage.LJII, arrayList, commandMessage.LJIIIZ, threadReadBadgeCountInfo, true);
    }

    public final void K3(final MessageBody messageBody) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ref_");
        sb.append(messageBody.ext.get("s:server_message_id"));
        final String strRelease = StringBuilderCache.release(sb);
        List<Pair> list = (List) queryKvDBSync("updateReferenceMessagesByRecall", DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14hk
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                CommandMessageHandler commandMessageHandler = this.a;
                return commandMessageHandler.getIMMsgKvDaoDelegate().L2(strRelease);
            }
        });
        if (!list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            for (Pair pair : list) {
                final String str = (String) pair.first;
                ReferenceInfo.Builder builderNewBuilder = ((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), (String) pair.second, ReferenceInfo.class)).newBuilder();
                builderNewBuilder.referenced_message_status(MessageStatus.RECALLED);
                ReferenceInfo referenceInfoBuild = builderNewBuilder.build();
                final String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), referenceInfoBuild);
                writeKvDB("updateReferenceMessagesByRecall", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14hj
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        CommandMessageHandler commandMessageHandler = this.a;
                        return Boolean.valueOf(commandMessageHandler.getIMMsgKvDaoDelegate().Z2(str, strRelease, json));
                    }
                });
                Message messageLLLIIIIL = getIMMsgDaoDelegate().LLLIIIIL(messageBody.conversation_id, str);
                if (messageLLLIIIIL != null) {
                    messageLLLIIIIL.setRefMsg(referenceInfoBuild);
                    arrayList.add(messageLLLIIIIL);
                }
            }
            if (!arrayList.isEmpty()) {
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14hZ
                    @Override // java.lang.Runnable
                    public final void run() {
                        CommandMessageHandler commandMessageHandler = this.a;
                        commandMessageHandler.getObserverUtils().onUpdateMessage(arrayList, -1);
                    }
                });
            }
        }
    }

    public final boolean k3(MessageBody messageBody) {
        IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
        String str = messageBody.conversation_id;
        messageBody.conversation_type.intValue();
        final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
        if (conversationK3 != null && conversationK3.getCoreInfo() != null && conversationK3.isMember()) {
            String str2 = messageBody.ext.get("a:dissolve_history_invisible");
            HashMap map = new HashMap(conversationK3.getCoreInfo().getExt());
            map.put("a:dissolve_history_invisible", String.valueOf(str2));
            conversationK3.getCoreInfo().setExt(map);
            if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                getIMConversationCoreDaoDelegate().LJJJJJL(conversationK3.getConversationId(), conversationK3.getCoreInfo());
            } else {
                getIMConversationDaoDelegate().updateConversation(conversationK3);
            }
        }
        boolean zDissolveConversation = getIMConversationDaoDelegate().dissolveConversation(messageBody.conversation_id);
        if (conversationK3 != null) {
            conversationK3.setDissolved(1);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CommandMessageHandler.this.getConversationListModel().onDissolveConversation(conversationK3);
                }
            });
            ConversationSubInfo subInfo = conversationK3.getSubInfo();
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.r3(conversationK3.getInboxType(), messageBody.conversation_id);
                if (subInfo != null) {
                    getDelayTaskWrapperManager().b.j3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                }
            } else {
                getWaitChecker().s3(conversationK3.getInboxType(), messageBody.conversation_id);
                if (subInfo != null) {
                    getWaitChecker().t3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                }
            }
        }
        if (!zDissolveConversation) {
            if (getIMConversationDaoDelegate().getConversation(messageBody.conversation_id) == null) {
                zDissolveConversation = true;
            } else {
                zDissolveConversation = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dissolve conversation result is ");
            sb.append(zDissolveConversation);
            sb.append(" conversationId is ");
            sb.append(messageBody.conversation_id);
            logi(StringBuilderCache.release(sb));
        }
        return zDissolveConversation;
    }

    public final int o3(MessageBody messageBody) {
        SilentCommandMessage silentCommandMessage;
        try {
            int iIntValue = messageBody.message_type.intValue();
            logi("conversationInfoF msgType: " + iIntValue);
            if (iIntValue == MessageType.MESSAGE_TYPE_COMMAND.getValue()) {
                CommandMessage commandMessage = (CommandMessage) GsonUtil.getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(messageBody.content)), CommandMessage.class);
                if (commandMessage != null) {
                    int i = commandMessage.LIZ;
                    if (i != 3 && i != 4) {
                        if (i != 6) {
                            if (i == 7) {
                                return 2;
                            }
                        } else {
                            return 1;
                        }
                    } else {
                        return 3;
                    }
                }
            } else if (iIntValue == MessageType.MESSAGE_TYPE_BLOCK_COMMAND.getValue() && (silentCommandMessage = (SilentCommandMessage) GsonUtil.getGson().fromJson(messageBody.content, SilentCommandMessage.class)) != null) {
                int iLIZIZ = silentCommandMessage.LIZIZ();
                if (iLIZIZ != 1) {
                    if (iLIZIZ != 2) {
                        return 0;
                    }
                    return 1;
                }
                return 2;
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "getUpdateType", "java/lang/Exception", ProfileManager.VERSION);
            loge("getUpdateType error", e);
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b7, code lost:
    
        if (r10.isEmpty() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
    
        if (r25.isBeenMentionedAnyway() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c9, code lost:
    
        if (r25.getIndex() <= r4.getReadIndex()) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        r8.add(r25);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I3(final com.bytedance.im.core.model.Message r25) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.I3(com.bytedance.im.core.model.Message):void");
    }

    public final boolean w3(final MessageBody messageBody) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandMessageHandler_命令消息处理_start=");
        sb.append(ImsdkModuleTag.Recover_Msg.getTag());
        sb.append("_msg=");
        sb.append(messageBody);
        logi(StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject(messageBody.content);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("message_ids");
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    long jOptLong = jSONArrayOptJSONArray.optLong(i);
                    if (jOptLong > 0) {
                        arrayList.add(Long.valueOf(jOptLong));
                    }
                }
            }
            String strOptString = jSONObject.optString("conversation_id");
            if (TextUtils.isEmpty(strOptString)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CommandMessageHandler_命令消息处理_");
                sb2.append(ImsdkModuleTag.Recover_Msg.getTag());
                sb2.append("_cid=");
                sb2.append(strOptString);
                sb2.append("_会话id异常");
                logi(StringBuilderCache.release(sb2));
                return false;
            }
            long jOptLong2 = jSONObject.optLong("conversation_short_id", -1L);
            int iOptInt = jSONObject.optInt("conversation_type", -1);
            try {
                if (jOptLong2 != -1 && iOptInt != -1) {
                    long jOptLong3 = jSONObject.optLong("min_index", -1L);
                    if (jOptLong3 != -1) {
                        getSPUtils().K4(jOptLong3, strOptString);
                    }
                    Conversation conversation = getConversationListModel().getConversation(strOptString);
                    if (conversation != null) {
                        if (conversation.isRestoring) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("CommandMessageHandler_命令消息处理_");
                            sb3.append(ImsdkModuleTag.Recover_Msg.getTag());
                            sb3.append("_cid=");
                            sb3.append(strOptString);
                            sb3.append("_已有恢复逻辑正在执行中");
                            logi(StringBuilderCache.release(sb3));
                            return false;
                        }
                        if (jOptLong3 != -1) {
                            conversation.setMinIndexWithOutCheck(jOptLong3, "handleUpdateMinIndexCmd");
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("CommandMessageHandler_命令消息处理_");
                    sb4.append(ImsdkModuleTag.Recover_Msg.getTag());
                    sb4.append("_cid=");
                    sb4.append(strOptString);
                    sb4.append("_hasConvInLocal=");
                    if (conversation != null) {
                        z = true;
                    }
                    sb4.append(z);
                    logi(StringBuilderCache.release(sb4));
                    new RestoreDeletedConvListHandler(this.imSdkContext, null).J3(strOptString, jOptLong2, iOptInt, jOptLong3, true, arrayList, new Function1() { // from class: X.14eS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            CommandMessageHandler commandMessageHandler = this.a;
                            MessageBody messageBody2 = messageBody;
                            commandMessageHandler.getClass();
                            commandMessageHandler.r3(messageBody2, null, Boolean.TRUE.equals(obj), true, "");
                            return null;
                        }
                    });
                    return true;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("CommandMessageHandler_命令消息处理_");
                sb5.append(ImsdkModuleTag.Recover_Msg.getTag());
                sb5.append("_cid=");
                sb5.append(strOptString);
                sb5.append("_会话shortId和convType异常");
                logi(StringBuilderCache.release(sb5));
                return false;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleRestoreDeletedConv", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("CommandMessageHandler_命令消息处理_start=");
                sb6.append(ImsdkModuleTag.Recover_Msg.getTag());
                sb6.append("_err=");
                sb6.append(e);
                loge(StringBuilderCache.release(sb6));
                return true;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean h3(final CommandMessage commandMessage) {
        long jMax;
        boolean zG3;
        final Conversation conversation;
        final String str = commandMessage.LIZJ;
        final Conversation conversationK3 = getIMConversationDaoReadDelegate().k3(str);
        if (conversationK3 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteConversation but conversation null, cid:");
            sb.append(str);
            loge(StringBuilderCache.release(sb));
            return true;
        }
        if (!this.imSdkContext.isPigeon()) {
            jMax = Math.max(commandMessage.LJIIJ, Math.max(getSPUtils().F3(str), conversationK3.getMinIndex()));
            if (jMax != commandMessage.LJIIJ) {
                getIMPerfMonitor().o3(commandMessage.LJIIJ, jMax, str);
            }
        } else {
            jMax = commandMessage.LJIIJ;
        }
        List<String> listEmptyList = Collections.emptyList();
        if (ImSupportThreadSettings.LIZ(this.imSdkContext) && conversationK3.isGroupChat() && !ImSdkDeleteConversationOptAB.LIZIZ(this.imSdkContext)) {
            listEmptyList = getIMConversationDaoDelegate().LJIIJ(conversationK3.getConversationShortId());
        }
        if ((!getIMClient().getOptions().delConversationJudgeIndex || jMax <= ImSdkSlowDbOpCostLimitSettings.DEFAULT || conversationK3.getLastMessageIndex() <= jMax) && commandMessage.LJJIJIIJIL != 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid:");
            sb2.append(str);
            logi(StringBuilderCache.release(sb2));
            if (getCommonUtil().l3() && !conversationK3.isStranger()) {
                zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).p3(conversationK3, jMax, true);
            } else {
                zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).g3(conversationK3, jMax, true);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("delete conversation result ");
            sb3.append(zG3);
            sb3.append(" conversation ");
            sb3.append(str);
            logi(StringBuilderCache.release(sb3));
            if (zG3) {
                if (!ConversationExtUtilKt.LJIILIIL(conversationK3) || conversationK3.isMember()) {
                    getSPUtils().J4(jMax, str);
                }
                getConversationListModel().w3(conversationK3.getConversationId());
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CommandMessageHandler.this.getConversationListModel().r3(conversationK3, true);
                        CommandMessageHandler.this.getObserverUtils().onClearMessage(str, true);
                    }
                });
            }
            ConversationSubInfo subInfo = conversationK3.getSubInfo();
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.r3(commandMessage.LIZIZ, str);
                if (subInfo != null) {
                    getDelayTaskWrapperManager().b.j3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                }
            } else {
                getWaitChecker().s3(commandMessage.LIZIZ, str);
                if (subInfo != null) {
                    getWaitChecker().t3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                }
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("index illegal, cid:");
            sb4.append(str);
            sb4.append(", localMaxIndex:");
            sb4.append(conversationK3.getLastMessageIndex());
            sb4.append(", maxIndex:");
            sb4.append(commandMessage.LJIIJ);
            logi(StringBuilderCache.release(sb4));
            zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).k3(conversationK3, jMax);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("delete msg, delete conversation result ");
            sb5.append(zG3);
            sb5.append(" conversation ");
            sb5.append(str);
            logi(StringBuilderCache.release(sb5));
            if (!zG3) {
                zG3 = !getIMMsgDaoDelegate().hasMsgWhenOrderLessMinIndex(str, jMax);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("delete msg, delete conversation result, check result ");
                sb6.append(zG3);
                sb6.append(" conversation ");
                sb6.append(str);
                logi(StringBuilderCache.release(sb6));
            }
            if (zG3) {
                if (!ConversationExtUtilKt.LJIILIIL(conversationK3) || conversationK3.isMember()) {
                    conversationK3.setMinIndex(jMax);
                    getSPUtils().J4(jMax, str);
                    conversationK3.setMinIndexV2(commandMessage.LJIIJJI);
                }
                final Map<String, String> localExt = conversationK3.getLocalExt();
                localExt.remove("a:s_un_read_red_packet_msg");
                getIMConversationDaoDelegate().updateConversationMinIndexAndLocalExt(conversationK3);
                if (commandMessage.LJJIJIIJIL == 2) {
                    B3(commandMessage);
                    conversation = getIMConversationDaoDelegate().getConversation(conversationK3.getConversationId());
                } else {
                    localExt.put("s:conv_wait_info", ProfileManager.VERSION);
                    conversation = null;
                }
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14hL
                    @Override // java.lang.Runnable
                    public final void run() {
                        CommandMessageHandler commandMessageHandler = this.a;
                        String str2 = str;
                        Conversation conversation2 = conversationK3;
                        Map<String, String> map = localExt;
                        CommandMessage commandMessage2 = commandMessage;
                        Conversation conversation3 = conversation;
                        Conversation conversation4 = commandMessageHandler.getConversationListModel().getConversation(str2);
                        if (conversation4 != null) {
                            conversation4.setMinIndex(conversation2.getMinIndex());
                            conversation4.setMinIndexV2(conversation2.getMinIndexV2());
                            conversation4.setLocalExt(map);
                            conversation2 = conversation4;
                        }
                        if (commandMessage2.LJJIJIIJIL == 2) {
                            if (conversation3 != null) {
                                conversation2.setLastMessage(conversation3.getLastMessage());
                                conversation2.setLastHintMessage(conversation3.getLastHintMessage());
                            } else {
                                conversation2.setLastMessage(null);
                                conversation2.setLastHintMessage(null);
                            }
                            commandMessageHandler.getObserverUtils().onClearMessage(str2, true);
                        }
                        ConversationListModel conversationListModel = commandMessageHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation2);
                        builder.LIZ.LIZJ = true;
                        builder.withOldReason(2);
                        builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                        builder.from("deleteConversation");
                        conversationListModel.k1(builder.build());
                    }
                });
            }
        }
        for (String str2 : listEmptyList) {
            if (zG3 && j3(str2, false)) {
                zG3 = true;
            } else {
                zG3 = false;
            }
        }
        return zG3;
    }

    public final void s3(MessageBody messageBody, boolean z) {
        getCmdMsgIntegrityManager().l3(messageBody, z);
    }

    public final void F3(final MessageBody messageBody, final String str) {
        executeDB(new DbTaskParams("CommandMessage_saveLocalPlaceholderMsg", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14hO
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                CommandMessageHandler commandMessageHandler = this.a;
                String str2 = str;
                Message messageY3 = commandMessageHandler.getConvertUtils().y3(null, messageBody, str2);
                messageY3.setSvrStatus(1);
                messageY3.setDeleted(1);
                commandMessageHandler.getIMMsgDaoDelegate().insertMessage(messageY3);
                commandMessageHandler.getLeakMsgRepairManager().LJIIZILJ(messageY3.getConversationId(), Collections.singletonList(messageY3));
                return null;
            }
        }));
    }

    public final Object l3(String str, ITaskRunnable iTaskRunnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbTask run command ");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        return iTaskRunnable.LJLJLLL();
    }

    public final void p3(int i, MessageBody messageBody) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handRollCommand msg:");
        sb.append(messageBody);
        sb.append(" msgSource: ");
        sb.append(i);
        logd(StringBuilderCache.release(sb));
        getRollbackMsgManager().h3(messageBody);
    }

    public final boolean i3(Conversation conversation, Message message) {
        if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() && conversation.isLastHintMessageUpdated() && !TextUtils.isEmpty(message.getUuid()) && TextUtils.equals(message.getUuid(), conversation.getLastHintMessageUuid())) {
            logi("lastHintMessage deleted, query another");
            conversation.setLastHintMessage(getIMMsgDaoDelegate().getLastHintMessage(conversation.getConversationId()));
            getIMConversationDaoDelegate().updateConversationLastHintMsgUuid(conversation.getConversationId(), conversation.getLastHintMessageUuid());
            return true;
        }
        return false;
    }

    public final void m3(int i, MessageBody messageBody) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedShareEndCommand, msgSource=");
            sb.append(i);
            sb.append(", content=");
            sb.append(messageBody.content);
            logd("XRTC_IM_CMD", StringBuilderCache.release(sb));
            FeedShareEndCommandMessage feedShareEndCommandMessage = (FeedShareEndCommandMessage) GsonUtil.getGson().fromJson(messageBody.content, FeedShareEndCommandMessage.class);
            if (feedShareEndCommandMessage != null) {
                getIMClient().getBridge().handleFeedShareEndCmd(feedShareEndCommandMessage.LIZIZ(), feedShareEndCommandMessage.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "feedShareEndCommand", "java/lang/Exception", ProfileManager.VERSION);
            loge("feedShareEndCommand error", e);
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0064: INVOKE 
      (r5 I:com.bytedance.im.core.internal.link.handler.CommandMessageHandler)
      (r6 I:com.bytedance.im.core.proto.MessageBody)
      (r7 I:com.bytedance.im.core.model.CommandMessage)
      (r8 I:boolean)
      (r9 I:boolean)
      (r10 I:java.lang.String)
     VIRTUAL call: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.r3(com.bytedance.im.core.proto.MessageBody, com.bytedance.im.core.model.CommandMessage, boolean, boolean, java.lang.String):void A[MD:(com.bytedance.im.core.proto.MessageBody, com.bytedance.im.core.model.CommandMessage, boolean, boolean, java.lang.String):void (m)] (LINE:33882212), block:B:15:0x0053 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0064: INVOKE 
      (r5v0 ?? I:com.bytedance.im.core.internal.link.handler.CommandMessageHandler)
      (r6 I:com.bytedance.im.core.proto.MessageBody)
      (r7 I:com.bytedance.im.core.model.CommandMessage)
      (r8 I:boolean)
      (r9 I:boolean)
      (r10 I:java.lang.String)
     VIRTUAL call: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.r3(com.bytedance.im.core.proto.MessageBody, com.bytedance.im.core.model.CommandMessage, boolean, boolean, java.lang.String):void A[MD:(com.bytedance.im.core.proto.MessageBody, com.bytedance.im.core.model.CommandMessage, boolean, boolean, java.lang.String):void (m)] (LINE:33882212), block:B:15:0x0053 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0064: INVOKE 
      (r5v0 ?? I:com.bytedance.im.core.internal.link.handler.CommandMessageHandler)
      (r6v0 ?? I:com.bytedance.im.core.proto.MessageBody)
      (r7 I:com.bytedance.im.core.model.CommandMessage)
      (r8 I:boolean)
      (r9 I:boolean)
      (r10 I:java.lang.String)
     VIRTUAL call: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.r3(com.bytedance.im.core.proto.MessageBody, com.bytedance.im.core.model.CommandMessage, boolean, boolean, java.lang.String):void A[MD:(com.bytedance.im.core.proto.MessageBody, com.bytedance.im.core.model.CommandMessage, boolean, boolean, java.lang.String):void (m)] (LINE:33882212), block:B:15:0x0053 */
    public final void v3(CommandMessage commandMessage, MessageBody messageBody) {
        CommandMessageHandler commandMessageHandlerR3;
        MessageBody messageBodyR3;
        CommandMessage commandMessageR3;
        try {
            String str = messageBody.content;
            if (str != null && !str.isEmpty()) {
                if (C20365714fk.LIZ[((MarkCommandMessage) GsonUtil.getGson().fromJson(messageBody.content, MarkCommandMessage.class)).getActionType().ordinal()] != 1) {
                    r3(messageBody, commandMessage, true, true, "");
                    return;
                } else {
                    x3(commandMessage, messageBody);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("messageBody content invalid: ");
            sb.append(messageBody.content);
            logi(StringBuilderCache.release(sb));
            r3(messageBody, commandMessage, false, true, "handleMarkNew messageBody content invalid");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleMarkNew", "java/lang/Throwable", ProfileManager.VERSION);
            commandMessageHandlerR3.r3(messageBodyR3, commandMessageR3, false, true, Log.getStackTraceString(th));
            commandMessageHandlerR3.loge(th.getMessage());
        }
    }

    public final void x3(final CommandMessage commandMessage, final MessageBody messageBody) {
        final String str = messageBody.conversation_id;
        Integer num = null;
        if (str == null) {
            str = null;
        }
        Long l = messageBody.conversation_short_id;
        if (l == null) {
            l = null;
        }
        Integer num2 = messageBody.conversation_type;
        if (num2 != null) {
            num = num2;
        }
        if (str != null && !str.isEmpty() && l != null && num != null) {
            getIMHandlerCenter().pullMarkMessage(str, l.longValue(), num.intValue(), 0L, 5, false, ActionType.CONV_TOP_MSG, new IRequestListener<MarkMessageListModel>() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.4
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(MarkMessageListModel markMessageListModel) {
                    CommandMessageHandler commandMessageHandler = CommandMessageHandler.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cid: ");
                    sb.append(str);
                    sb.append(", pullMarkMessage success: ");
                    sb.append(markMessageListModel);
                    commandMessageHandler.logi(StringBuilderCache.release(sb));
                    CommandMessageHandler.this.r3(messageBody, commandMessage, true, true, "");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    String string;
                    if (iMError != null) {
                        if (iMError.getCode() == StatusCode.USER_NOT_IN_GROUP.getValue()) {
                            CommandMessageHandler.this.r3(messageBody, commandMessage, true, true, "");
                            CommandMessageHandler commandMessageHandler = CommandMessageHandler.this;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cid ");
                            sb.append(str);
                            sb.append("pullMarkMessage, not in conversation, check true");
                            commandMessageHandler.logi(StringBuilderCache.release(sb));
                            return;
                        }
                        string = iMError.toString();
                    } else {
                        string = "";
                    }
                    CommandMessageHandler.this.r3(messageBody, commandMessage, false, true, string);
                    CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cid: ");
                    sb2.append(str);
                    sb2.append(", pullMarkMessage fail: ");
                    sb2.append(string);
                    commandMessageHandler2.logi(StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params invalid, cid: ");
        sb.append(str);
        sb.append(", shortCid: ");
        sb.append(l);
        sb.append(", conversationType");
        sb.append(num);
        logi(StringBuilderCache.release(sb));
        r3(messageBody, commandMessage, false, true, "handleTopMessage param error");
    }

    public final void y3(int i, MessageBody messageBody) {
        boolean z;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleVoipCommand, msgSource=");
            sb.append(i);
            sb.append(", content=");
            sb.append(messageBody.content);
            logd("XRTC_IM_CMD", StringBuilderCache.release(sb));
            VoipCommandMessage voipCommandMessage = (VoipCommandMessage) GsonUtil.getGson().fromJson(messageBody.content, VoipCommandMessage.class);
            if (voipCommandMessage != null) {
                IClientBridge bridge = getIMClient().getBridge();
                long jLJ = voipCommandMessage.LJ();
                long jLJFF = voipCommandMessage.LJFF();
                long jLIZIZ = voipCommandMessage.LIZIZ();
                long jLJI = voipCommandMessage.LJI();
                int iLIZLLL = voipCommandMessage.LIZLLL();
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                bridge.handleVoipCmd(jLJ, jLJFF, jLIZIZ, jLJI, iLIZLLL, z, messageBody.create_time.longValue(), voipCommandMessage.LJII(), voipCommandMessage.LIZ(), voipCommandMessage.LIZJ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleVoipCommand", "java/lang/Exception", ProfileManager.VERSION);
            loge("handleVoipCmd error", e);
        }
    }

    public final boolean G3(Message message, String str) {
        JSONObject jSONObjectOptJSONObject;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            logi("check msg, message or checkJson is null");
            return false;
        }
        logi("check msg, updateCheckMessage");
        IMDebugUtils iMDebugUtils = getIMDebugUtils();
        Intrinsics.checkNotNullParameter(message, "message");
        if (!iMDebugUtils.imSdkContext.isPigeon() && !message.isSelf()) {
            iMDebugUtils.g3("current user is not the sender of this message");
        }
        try {
            SendMessageCheck sendMessageCheck = (SendMessageCheck) GsonUtil.getGson().fromJson(str, SendMessageCheck.class);
            if (sendMessageCheck == null) {
                logi("check msg, sendMessageCheck is null");
                return false;
            }
            if (sendMessageCheck.checkCode != 0 && !TextUtils.equals(message.getLocalExtValue("s:send_response_check_code"), String.valueOf(sendMessageCheck.checkCode))) {
                message.addLocalExt("s:send_response_check_code", String.valueOf(sendMessageCheck.checkCode));
                z = true;
            } else {
                z = false;
            }
            try {
                if (!TextUtils.isEmpty(sendMessageCheck.checkMsg) && !TextUtils.equals(message.getLocalExtValue("s:send_response_check_msg"), sendMessageCheck.checkMsg)) {
                    logi("check msg, is not enable fix checkMsg");
                    IMSdkContext context = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (ABSettingsManager.LIZ(context, "im_sdk_fix_check_msg_override_settings", true, true)) {
                        try {
                            JSONObject jSONObjectOptJSONObject2 = new JSONObject(sendMessageCheck.checkMsg).optJSONObject("status_msg");
                            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("msg_content")) != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("tips");
                                if (!TextUtils.isEmpty(message.getLocalExtValue("s:send_response_check_msg")) && jSONObjectOptJSONObject.has("tips")) {
                                    if (TextUtils.isEmpty(strOptString)) {
                                        return true;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "updateCheckMessage", "java/lang/Exception", ProfileManager.VERSION);
                            loge(O.C("Exception when updateCheckMsg ", Log.getStackTraceString(e)));
                        }
                    }
                    message.addLocalExt("s:send_response_check_msg", sendMessageCheck.checkMsg);
                    return true;
                }
                return z;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "updateCheckMessage", "java/lang/Exception", ProfileManager.VERSION);
                loge("check msg, updateCheck", e);
                return z;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final boolean j3(final String str, boolean z) {
        boolean z2 = true;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        final Conversation conversationI3 = getIMConversationDaoReadDelegate().i3(str);
        if (conversationI3 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteThread thread is null, threadId=");
            sb.append(str);
            logi(StringBuilderCache.release(sb));
            return true;
        }
        if (z) {
            DeleteConversationHandler deleteConversationHandler = new DeleteConversationHandler(this.imSdkContext, conversationI3.isStranger(), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startToSendRequest_deleteThreadConv_");
            sb2.append(conversationI3.getConversationId());
            deleteConversationHandler.logi(StringBuilderCache.release(sb2));
            deleteConversationHandler.l = true;
            deleteConversationHandler.H3(conversationI3, 0);
        }
        boolean zDeleteConversation = getIMConversationDaoDelegate().deleteConversation(str);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("deleteThread threadId=");
        sb3.append(str);
        sb3.append(", result=");
        sb3.append(zDeleteConversation);
        logi(StringBuilderCache.release(sb3));
        if (zDeleteConversation) {
            getConversationListModel().w3(conversationI3.getConversationId());
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14hQ
                @Override // java.lang.Runnable
                public final void run() {
                    CommandMessageHandler commandMessageHandler = this.a;
                    Conversation conversation = conversationI3;
                    String str2 = str;
                    commandMessageHandler.getConversationListModel().r3(conversation, true);
                    commandMessageHandler.getObserverUtils().onClearMessage(str2, true);
                }
            });
        } else if (!this.imSdkContext.isPigeon()) {
            if (getIMConversationDaoDelegate().getConversation(str) != null) {
                z2 = false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("deleteThread failed threadId=");
            sb4.append(str);
            sb4.append(", realResult=");
            sb4.append(z2);
            logi(StringBuilderCache.release(sb4));
            return z2;
        }
        return zDeleteConversation;
    }

    public final MemberVersionContinueCheck g3(long j, long j2, boolean z) {
        if (z && j >= 0) {
            if (isDebug() && !getSPUtils().a.getBoolean("is_member_version_continue", true)) {
                return MemberVersionContinueCheck.PULL;
            }
            if (j2 <= j) {
                return MemberVersionContinueCheck.IGNORE;
            }
            if (j2 == j + 1) {
                return MemberVersionContinueCheck.CONTINUE;
            }
            return MemberVersionContinueCheck.PULL;
        }
        return MemberVersionContinueCheck.PULL;
    }

    public final void D3(MessageBody messageBody, CommandMessage commandMessage, Exception exc) {
        int i;
        if (messageBody == null) {
            return;
        }
        try {
            int iIntValue = messageBody.message_type.intValue();
            if (iIntValue != MessageType.MESSAGE_TYPE_COMMAND.getValue() || commandMessage == null) {
                i = 0;
            } else {
                i = commandMessage.LIZ;
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "cmd_msg_execute_exception";
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iIntValue), "msg_type");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "sub_msg_type");
            teaEventMonitorBuilder.LIZ(Log.getStackTraceString(exc), "stack");
            teaEventMonitorBuilder.LJFF();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "mobCommandException", "java/lang/Exception", ProfileManager.VERSION);
            loge("Exception when mobCommandException " + e);
        }
    }

    public final void L3(CommandMessage commandMessage, MessageBody messageBody, boolean z) {
        Long l = messageBody.sub_conversation_short_id;
        Conversation conversationI3 = getIMConversationDaoReadDelegate().i3(messageBody.conversation_id);
        if (l != null && conversationI3 != null) {
            ConversationSubInfo conversationSubInfo = getIMConversationSubInfoDaoDelegate().get(l.longValue());
            if (conversationSubInfo == null || conversationSubInfo.getVersion() < commandMessage.LJIJ || z) {
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    GetConvSubInfoDelayTaskWrapper getConvSubInfoDelayTaskWrapper = getDelayTaskWrapperManager().b;
                    int i = commandMessage.LIZIZ;
                    getConvSubInfoDelayTaskWrapper.getClass();
                    GetConvSubInfoTaskParam.LIZJ.getClass();
                    GetConvSubInfoTaskParam.Builder builder = new GetConvSubInfoTaskParam.Builder();
                    builder.LIZ = i;
                    builder.LIZIZ = messageBody;
                    getConvSubInfoDelayTaskWrapper.g3(500L, builder.LIZ());
                    return;
                }
                getWaitChecker().k3(commandMessage.LIZIZ, messageBody);
                return;
            }
            return;
        }
        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
            getDelayTaskWrapperManager().a.j3(commandMessage.LIZIZ, messageBody.conversation_short_id.longValue(), IMEnum.ConversationType.BC_PARENT_CONVERSATION, messageBody.create_time.longValue(), messageBody.conversation_id);
            return;
        }
        getWaitChecker().h3(commandMessage.LIZIZ, messageBody.conversation_short_id.longValue(), IMEnum.ConversationType.BC_PARENT_CONVERSATION, messageBody.create_time.longValue(), messageBody.conversation_id);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0253 A[Catch: Exception -> 0x025e, TryCatch #0 {Exception -> 0x025e, blocks: (B:4:0x000b, B:5:0x001a, B:22:0x006f, B:24:0x00ae, B:25:0x00d5, B:39:0x0143, B:26:0x00eb, B:28:0x00ef, B:30:0x00f7, B:32:0x0109, B:34:0x010f, B:41:0x015f, B:43:0x0163, B:47:0x0174, B:49:0x01aa, B:51:0x01b0, B:52:0x01bc, B:54:0x01c2, B:55:0x01ce, B:57:0x01d8, B:59:0x01db, B:61:0x01ee, B:63:0x01f1, B:65:0x01f4, B:67:0x0215, B:69:0x021b, B:71:0x0221, B:73:0x0235, B:35:0x0114, B:36:0x012a, B:75:0x0253), top: B:81:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.CmdHandleResultType t3(final int r17, com.bytedance.im.core.model.CommandMessage r18, final com.bytedance.im.core.proto.MessageBody r19) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.t3(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.CmdHandleResultType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q3(final int i, CommandMessage commandMessage, final MessageBody messageBody) {
        if (messageBody == null) {
            logi("command message handle: msg is null, return");
            return;
        }
        if (z3(messageBody) && !getMessageUtils().t3(messageBody)) {
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        boolean zIsDebug = isDebug();
        final CommandMessage commandMessage2 = zIsDebug;
        if (zIsDebug) {
            boolean z = getSPUtils().a.getBoolean("is_handle_cmd_msg", true);
            commandMessage2 = z;
            if (z == 0) {
                logi("handle: command message ignored in debug!");
                return;
            }
        }
        try {
            commandMessage2 = commandMessage;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception when handle command message ");
            sb.append(messageBody);
            sb.append(" with exception: ");
            sb.append(e);
            loge(StringBuilderCache.release(sb));
            D3(messageBody, commandMessage2, e);
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_SPRING_TASK_CHANGE_COMMAND.getValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle[火龙果]:");
            sb2.append(messageBody.message_type);
            loge("pitaya", StringBuilderCache.release(sb2));
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_SPRING_PLAY_CHANGE_COMMAND.getValue()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handle[火龙果misc]:");
            sb3.append(messageBody.message_type);
            loge("pitaya", StringBuilderCache.release(sb3));
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_COMMAND.getValue()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("handle:");
            sb4.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb4));
            CmdHandleResultType cmdHandleResultTypeT3 = t3(i, commandMessage2, messageBody);
            if (cmdHandleResultTypeT3 == CmdHandleResultType.RESULT_TRUE) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("handle ");
                sb5.append(messageBody.message_type);
                sb5.append(" success !");
                logi(StringBuilderCache.release(sb5));
                s3(messageBody, true);
                r3(messageBody, commandMessage2, true, false, "");
                return;
            }
            if (cmdHandleResultTypeT3 == CmdHandleResultType.RESULT_FALSE) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("handle ");
                sb6.append(messageBody.message_type);
                sb6.append(" fail !!!");
                logi(StringBuilderCache.release(sb6));
                s3(messageBody, false);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("handle ");
                sb7.append(messageBody.message_type);
                sb7.append(" fail");
                r3(messageBody, commandMessage2, false, false, StringBuilderCache.release(sb7));
                return;
            }
            if (cmdHandleResultTypeT3 == CmdHandleResultType.RESULT_ASYNC) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("handle ");
                sb8.append(messageBody.message_type);
                sb8.append(" async, will record result after callback");
                logi(StringBuilderCache.release(sb8));
                s3(messageBody, true);
                return;
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("unknown type ");
            sb9.append(cmdHandleResultTypeT3.toString());
            sb9.append(" for msg ");
            sb9.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb9));
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_EXT.getValue()) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("handle:");
            sb10.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb10));
            DbType dbType = DbType.SINGLE;
            DbExePriority dbExePriority = DbExePriority.HIGH;
            boolean zBooleanValue = ((Boolean) l3("UPDATE_MESSAGE_EXT", new ITaskRunnable() { // from class: X.14i6
                /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(4:185|3|(1:9)|10)|(1:33)(23:183|16|19|(2:195|21)(1:22)|(0)(4:26|(3:181|28|(1:30)(1:35))(0)|169|170)|179|(2:37|(2:39|40)(1:41))|(5:43|171|44|(1:46)(1:47)|(1:49))(1:52)|187|53|(1:58)(1:57)|59|(1:63)|(3:(1:66)|67|(1:70))|71|(2:74|(1:78))|81|189|82|83|(15:191|85|(12:88|193|89|(1:93)|94|(1:98)|99|173|100|(2:102|203)(1:204)|103|86)|202|(1:110)|111|(1:113)|114|(6:121|(1:123)|124|(1:126)|127|(1:129))|130|175|131|(8:135|177|136|(4:139|(3:198|141|201)(1:200)|199|137)|197|(1:143)|144|(1:146))|147|(3:150|(1:152)(1:153)|154))(6:114|(8:117|119|121|(0)|124|(0)|127|(0))|130|175|131|(11:133|135|177|136|(1:137)|197|(0)|144|(0)|147|(3:150|(0)(0)|154))(0))|169|170)|34|179|(0)|(0)(0)|187|53|(12:55|58|59|(2:61|63)|(0)|71|(2:74|(2:76|78)(0))|81|189|82|83|(0)(0))(0)|169|170|(2:(0)|(1:186))) */
                /* JADX WARN: Can't wrap try/catch for region: R(17:0|2|185|3|(1:9)|10|(1:33)(23:183|16|19|(2:195|21)(1:22)|(0)(4:26|(3:181|28|(1:30)(1:35))(0)|169|170)|179|(2:37|(2:39|40)(1:41))|(5:43|171|44|(1:46)(1:47)|(1:49))(1:52)|187|53|(1:58)(1:57)|59|(1:63)|(3:(1:66)|67|(1:70))|71|(2:74|(1:78))|81|189|82|83|(15:191|85|(12:88|193|89|(1:93)|94|(1:98)|99|173|100|(2:102|203)(1:204)|103|86)|202|(1:110)|111|(1:113)|114|(6:121|(1:123)|124|(1:126)|127|(1:129))|130|175|131|(8:135|177|136|(4:139|(3:198|141|201)(1:200)|199|137)|197|(1:143)|144|(1:146))|147|(3:150|(1:152)(1:153)|154))(6:114|(8:117|119|121|(0)|124|(0)|127|(0))|130|175|131|(11:133|135|177|136|(1:137)|197|(0)|144|(0)|147|(3:150|(0)(0)|154))(0))|169|170)|34|179|(0)|(0)(0)|187|53|(12:55|58|59|(2:61|63)|(0)|71|(2:74|(2:76|78)(0))|81|189|82|83|(0)(0))(0)|169|170|(2:(0)|(1:186))) */
                /* JADX WARN: Can't wrap try/catch for region: R(23:183|16|19|(2:195|21)(1:22)|(0)(4:26|(3:181|28|(1:30)(1:35))(0)|169|170)|179|(2:37|(2:39|40)(1:41))|(5:43|171|44|(1:46)(1:47)|(1:49))(1:52)|187|53|(1:58)(1:57)|59|(1:63)|(3:(1:66)|67|(1:70))|71|(2:74|(1:78))|81|189|82|83|(15:191|85|(12:88|193|89|(1:93)|94|(1:98)|99|173|100|(2:102|203)(1:204)|103|86)|202|(1:110)|111|(1:113)|114|(6:121|(1:123)|124|(1:126)|127|(1:129))|130|175|131|(8:135|177|136|(4:139|(3:198|141|201)(1:200)|199|137)|197|(1:143)|144|(1:146))|147|(3:150|(1:152)(1:153)|154))(6:114|(8:117|119|121|(0)|124|(0)|127|(0))|130|175|131|(11:133|135|177|136|(1:137)|197|(0)|144|(0)|147|(3:150|(0)(0)|154))(0))|169|170) */
                /* JADX WARN: Code restructure failed: missing block: B:161:0x0439, code lost:
                
                    r5 = e;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:163:0x043b, code lost:
                
                    r5 = e;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x0120, code lost:
                
                    r5 = e;
                 */
                /* JADX WARN: Removed duplicated region for block: B:114:0x02bf A[Catch: Exception -> 0x0437, TryCatch #1 {Exception -> 0x0437, blocks: (B:100:0x027c, B:102:0x0297, B:111:0x02ad, B:113:0x02b3, B:110:0x02aa, B:114:0x02bf, B:117:0x02cd, B:119:0x02d3, B:121:0x02dd, B:123:0x02e7, B:124:0x02ee, B:126:0x0302, B:127:0x0305, B:129:0x030b, B:130:0x0317), top: B:173:0x027c }] */
                /* JADX WARN: Removed duplicated region for block: B:123:0x02e7 A[Catch: Exception -> 0x0437, TryCatch #1 {Exception -> 0x0437, blocks: (B:100:0x027c, B:102:0x0297, B:111:0x02ad, B:113:0x02b3, B:110:0x02aa, B:114:0x02bf, B:117:0x02cd, B:119:0x02d3, B:121:0x02dd, B:123:0x02e7, B:124:0x02ee, B:126:0x0302, B:127:0x0305, B:129:0x030b, B:130:0x0317), top: B:173:0x027c }] */
                /* JADX WARN: Removed duplicated region for block: B:126:0x0302 A[Catch: Exception -> 0x0437, TryCatch #1 {Exception -> 0x0437, blocks: (B:100:0x027c, B:102:0x0297, B:111:0x02ad, B:113:0x02b3, B:110:0x02aa, B:114:0x02bf, B:117:0x02cd, B:119:0x02d3, B:121:0x02dd, B:123:0x02e7, B:124:0x02ee, B:126:0x0302, B:127:0x0305, B:129:0x030b, B:130:0x0317), top: B:173:0x027c }] */
                /* JADX WARN: Removed duplicated region for block: B:129:0x030b A[Catch: Exception -> 0x0437, TryCatch #1 {Exception -> 0x0437, blocks: (B:100:0x027c, B:102:0x0297, B:111:0x02ad, B:113:0x02b3, B:110:0x02aa, B:114:0x02bf, B:117:0x02cd, B:119:0x02d3, B:121:0x02dd, B:123:0x02e7, B:124:0x02ee, B:126:0x0302, B:127:0x0305, B:129:0x030b, B:130:0x0317), top: B:173:0x027c }] */
                /* JADX WARN: Removed duplicated region for block: B:135:0x032f A[Catch: Exception -> 0x0435, TRY_LEAVE, TryCatch #2 {Exception -> 0x0435, blocks: (B:131:0x0321, B:133:0x0327, B:135:0x032f), top: B:175:0x0321 }] */
                /* JADX WARN: Removed duplicated region for block: B:139:0x036b A[Catch: Exception -> 0x0433, TryCatch #3 {Exception -> 0x0433, blocks: (B:147:0x03f5, B:150:0x040d, B:154:0x041e, B:136:0x0354, B:137:0x0365, B:139:0x036b, B:141:0x03d7, B:143:0x03e0, B:144:0x03e3, B:146:0x03e9), top: B:177:0x0354 }] */
                /* JADX WARN: Removed duplicated region for block: B:143:0x03e0 A[Catch: Exception -> 0x0433, TryCatch #3 {Exception -> 0x0433, blocks: (B:147:0x03f5, B:150:0x040d, B:154:0x041e, B:136:0x0354, B:137:0x0365, B:139:0x036b, B:141:0x03d7, B:143:0x03e0, B:144:0x03e3, B:146:0x03e9), top: B:177:0x0354 }] */
                /* JADX WARN: Removed duplicated region for block: B:146:0x03e9 A[Catch: Exception -> 0x0433, TryCatch #3 {Exception -> 0x0433, blocks: (B:147:0x03f5, B:150:0x040d, B:154:0x041e, B:136:0x0354, B:137:0x0365, B:139:0x036b, B:141:0x03d7, B:143:0x03e0, B:144:0x03e3, B:146:0x03e9), top: B:177:0x0354 }] */
                /* JADX WARN: Removed duplicated region for block: B:152:0x041b  */
                /* JADX WARN: Removed duplicated region for block: B:153:0x041d  */
                /* JADX WARN: Removed duplicated region for block: B:191:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00b0 A[Catch: Exception -> 0x043f, TRY_ENTER, TryCatch #5 {Exception -> 0x043f, blocks: (B:28:0x0096, B:37:0x00b0, B:39:0x00b6), top: B:181:0x0096 }] */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00cf A[Catch: Exception -> 0x0120, TRY_LEAVE, TryCatch #4 {Exception -> 0x0120, blocks: (B:40:0x00bc, B:41:0x00c5, B:43:0x00cf), top: B:179:0x00ae }] */
                /* JADX WARN: Removed duplicated region for block: B:52:0x0123  */
                /* JADX WARN: Removed duplicated region for block: B:58:0x0142  */
                /* JADX WARN: Removed duplicated region for block: B:65:0x015a  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x01aa A[Catch: Exception -> 0x01ae, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ae, blocks: (B:44:0x00e0, B:46:0x00f7, B:49:0x011c, B:55:0x0132, B:61:0x0149, B:66:0x015c, B:67:0x0168, B:70:0x017f, B:74:0x0190, B:76:0x01a2, B:78:0x01aa, B:47:0x0112), top: B:171:0x00e0 }] */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LJLJLLL() throws java.lang.NumberFormatException {
                    /*
                        Method dump skipped, instructions count: 1108
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20380314i6.LJLJLLL():java.lang.Object");
                }
            })).booleanValue();
            s3(messageBody, zBooleanValue);
            r3(messageBody, null, zBooleanValue, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_RESTORE_MESSAGE.getValue()) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("CommandMessageHandlerhandle:");
            sb11.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb11));
            boolean zW3 = w3(messageBody);
            s3(messageBody, true);
            if (!zW3) {
                r3(messageBody, null, true, true, "");
                return;
            }
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_CONVERSATION_DESTROY.getValue()) {
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("handle:");
            sb12.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb12));
            DbType dbType2 = DbType.SINGLE;
            DbExePriority dbExePriority2 = DbExePriority.HIGH;
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("DbTask run command ");
            sb13.append("CONVERSATION_DESTROY");
            logi(StringBuilderCache.release(sb13));
            boolean zBooleanValue2 = Boolean.valueOf(k3(messageBody)).booleanValue();
            s3(messageBody, zBooleanValue2);
            r3(messageBody, null, zBooleanValue2, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY.getValue()) {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("handle:");
            sb14.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb14));
            DbType dbType3 = DbType.SINGLE;
            DbExePriority dbExePriority3 = DbExePriority.HIGH;
            boolean zBooleanValue3 = ((Boolean) l3("UPDATE_MESSAGE_PROPERTY", new ITaskRunnable() { // from class: X.14fm
                /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LJLJLLL() {
                    /*
                        Method dump skipped, instructions count: 357
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20365914fm.LJLJLLL():java.lang.Object");
                }
            })).booleanValue();
            s3(messageBody, zBooleanValue3);
            r3(messageBody, null, zBooleanValue3, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_BLOCK_COMMAND.getValue()) {
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("handle:");
            sb15.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb15));
            executeReadBlock("BLOCK_COMMAND", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14hD
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final CommandMessage commandMessage3;
                    final CommandMessageHandler commandMessageHandler = this;
                    final MessageBody messageBody2 = messageBody;
                    CommandMessage commandMessage4 = commandMessage2;
                    final int i2 = i;
                    commandMessageHandler.getClass();
                    if (commandMessage4 != null) {
                        commandMessage3 = commandMessage4;
                    } else {
                        try {
                            commandMessage3 = (CommandMessage) GsonUtil.getGson().fromJson(messageBody2.content, CommandMessage.class);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleBlock", "java/lang/Exception", ProfileManager.VERSION);
                            commandMessageHandler.r3(messageBody2, commandMessage4, false, true, Log.getStackTraceString(e2));
                            commandMessageHandler.loge("handle block", e2);
                            return null;
                        }
                    }
                    if (ImGroupMemberVersionExp.LIZ(commandMessageHandler.imSdkContext)) {
                        IMSdkContext context = commandMessageHandler.imSdkContext;
                        Intrinsics.checkNotNullParameter(context, "context");
                        ABSettingsManager.LIZ.getClass();
                        if (ABSettingsManager.LIZ(context, "im_sdk_block_cmd_opt", true, true) && commandMessage3 != null && commandMessage3.LJJIIJ == 1 && commandMessage3.LJJI != null) {
                            DbType dbType4 = DbType.SINGLE;
                            DbExePriority dbExePriority4 = DbExePriority.HIGH;
                            CmdHandleResultType cmdHandleResultType = CmdHandleResultType.RESULT_FALSE;
                            CmdHandleResultType cmdHandleResultType2 = (CmdHandleResultType) commandMessageHandler.l3("handleBlockWithVersion", new ITaskRunnable() { // from class: X.14hC
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() throws NumberFormatException {
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    final CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                    MessageBody messageBody3 = messageBody2;
                                    CommandMessage commandMessage5 = commandMessage3;
                                    int i3 = i2;
                                    commandMessageHandler2.getClass();
                                    String str = messageBody3.conversation_id;
                                    final Conversation conversationI3 = commandMessageHandler2.getIMConversationDaoReadDelegate().i3(str);
                                    if (conversationI3 == null) {
                                        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.Group_Member;
                                        StringBuilder sb16 = StringBuilderCache.get();
                                        sb16.append("CommandMessageHandlerhandleBlockWithVersion conversation is null, conversationId=");
                                        sb16.append(str);
                                        commandMessageHandler2.logI(imsdkModuleTag, StringBuilderCache.release(sb16));
                                        return CmdHandleResultType.RESULT_TRUE;
                                    }
                                    long jLongValue = commandMessage5.LJJI.longValue();
                                    long jLIZLLL = ConversationExtUtilKt.LIZLLL(conversationI3, commandMessageHandler2.imSdkContext);
                                    if (commandMessage5.LJJII == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.Group_Member;
                                    StringBuilder sb17 = StringBuilderCache.get();
                                    sb17.append("CommandMessageHandlerhandleBlockWithVersion handle update member diff data start, conversationId=");
                                    sb17.append(str);
                                    sb17.append(", localVersion=");
                                    sb17.append(jLIZLLL);
                                    sb17.append(", serverVersion=");
                                    sb17.append(jLongValue);
                                    sb17.append(", useDiffData=");
                                    sb17.append(z2);
                                    commandMessageHandler2.logI(imsdkModuleTag2, StringBuilderCache.release(sb17));
                                    MemberVersionContinueCheck memberVersionContinueCheckG3 = commandMessageHandler2.g3(jLIZLLL, jLongValue, z2);
                                    if (memberVersionContinueCheckG3 == MemberVersionContinueCheck.CONTINUE) {
                                        final String conversationId = conversationI3.getConversationId();
                                        int conversationType = conversationI3.getConversationType();
                                        HashMap<Long, Member> first = commandMessageHandler2.getIMConversationMemberDaoDelegate().getMemberMap(conversationId).getFirst();
                                        ConversationExtUtilKt.LJIJJ(conversationI3, commandMessageHandler2.imSdkContext, commandMessage5.LJJI.longValue());
                                        List<ParticipantDiffInfo> list = commandMessage5.LJJ;
                                        if (!CollectionUtils.LIZ(list)) {
                                            commandMessageHandler2.getConvertUtils().getClass();
                                            List<? extends Member> listU3 = ConvertUtils.u3(conversationId, list, first);
                                            if (!commandMessageHandler2.getIMConversationMemberDaoDelegate().insertOrUpdateMember(conversationId, conversationType, listU3, first)) {
                                                commandMessageHandler2.loge("CommandMessageHandlerhandleUpdateMemberDiffData insert or update member failed");
                                                return CmdHandleResultType.RESULT_FALSE;
                                            }
                                            for (Member member : listU3) {
                                                if (member != null) {
                                                    first.put(Long.valueOf(member.getUid()), member);
                                                }
                                            }
                                        }
                                        int memberCount = conversationI3.getMemberCount();
                                        int i4 = commandMessage5.LJJIFFI;
                                        if (i4 > 0 && memberCount != i4) {
                                            z3 = true;
                                            conversationI3.setMemberCount(i4);
                                        } else {
                                            z3 = false;
                                        }
                                        List<Long> list2 = commandMessage5.LJJIIJZLJL;
                                        if (list2 != null && list2.contains(Long.valueOf(commandMessageHandler2.getUid()))) {
                                            z4 = true;
                                            Member member2 = first.get(Long.valueOf(commandMessageHandler2.getUid()));
                                            if (member2 != null) {
                                                conversationI3.setMember(member2);
                                            }
                                        } else {
                                            z4 = false;
                                        }
                                        if ((z3 || z4) && !commandMessageHandler2.getIMConversationDaoDelegate().LJJJJLI(conversationI3)) {
                                            commandMessageHandler2.loge("CommandMessageHandlerhandleUpdateMemberDiffData update conversation failed");
                                            return CmdHandleResultType.RESULT_FALSE;
                                        }
                                        ConversationExtUtilKt.LJIJ(conversationI3, commandMessageHandler2.imSdkContext, commandMessage5.LJJI.longValue());
                                        GroupMemberHelper groupMemberHelper = commandMessageHandler2.getGroupMemberHelper();
                                        Collection<Member> collectionValues = first.values();
                                        groupMemberHelper.getClass();
                                        final List listL3 = GroupMemberHelper.l3(collectionValues);
                                        commandMessageHandler2.getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14gC
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                CommandMessageHandler commandMessageHandler3 = commandMessageHandler2;
                                                String str2 = conversationId;
                                                List<Member> list3 = listL3;
                                                Conversation conversation = conversationI3;
                                                commandMessageHandler3.getConversationListModel().onLoadMember2(str2, list3);
                                                ConversationListModel conversationListModel = commandMessageHandler3.getConversationListModel();
                                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                                builder.withConversation(conversation);
                                                builder.withOldReason(7);
                                                builder.withNewReason(IMEnum.ConversationChangeReason.MEMBER_CHANGE);
                                                builder.from("handleUpdateMemberDiffData");
                                                conversationListModel.k1(builder.build());
                                            }
                                        });
                                        return CmdHandleResultType.RESULT_TRUE;
                                    }
                                    if (memberVersionContinueCheckG3 == MemberVersionContinueCheck.PULL) {
                                        StringBuilder sb18 = StringBuilderCache.get();
                                        sb18.append("MESSAGE_TYPE_BLOCK_COMMAND|");
                                        sb18.append(UUID.randomUUID());
                                        commandMessageHandler2.n3(conversationI3, messageBody3, StringBuilderCache.release(sb18), i3);
                                        return CmdHandleResultType.RESULT_ASYNC;
                                    }
                                    return CmdHandleResultType.RESULT_TRUE;
                                }
                            });
                            if (cmdHandleResultType2 == CmdHandleResultType.RESULT_TRUE) {
                                StringBuilder sb16 = StringBuilderCache.get();
                                sb16.append("handle ");
                                sb16.append(messageBody2.message_type);
                                sb16.append(" success !");
                                commandMessageHandler.logi(StringBuilderCache.release(sb16));
                                commandMessageHandler.s3(messageBody2, true);
                                commandMessageHandler.r3(messageBody2, null, true, false, "");
                                return null;
                            }
                            if (cmdHandleResultType2 == cmdHandleResultType) {
                                StringBuilder sb17 = StringBuilderCache.get();
                                sb17.append("handle ");
                                sb17.append(messageBody2.message_type);
                                sb17.append(" fail !!!");
                                commandMessageHandler.logi(StringBuilderCache.release(sb17));
                                commandMessageHandler.s3(messageBody2, false);
                                commandMessageHandler.r3(messageBody2, null, false, false, "");
                                return null;
                            }
                            if (cmdHandleResultType2 == CmdHandleResultType.RESULT_ASYNC) {
                                StringBuilder sb18 = StringBuilderCache.get();
                                sb18.append("handle ");
                                sb18.append(messageBody2.message_type);
                                sb18.append(" async, will record result after callback");
                                commandMessageHandler.logi(StringBuilderCache.release(sb18));
                                commandMessageHandler.s3(messageBody2, true);
                                return null;
                            }
                            StringBuilder sb19 = StringBuilderCache.get();
                            sb19.append("unknown type ");
                            sb19.append(cmdHandleResultType2.toString());
                            sb19.append(" for msg ");
                            sb19.append(messageBody2.message_type);
                            commandMessageHandler.logi(StringBuilderCache.release(sb19));
                            return null;
                        }
                    }
                    commandMessageHandler.logi("conversationInfoF handle block start");
                    IMConversationDaoReadDelegate iMConversationDaoReadDelegate = commandMessageHandler.getIMConversationDaoReadDelegate();
                    String str = messageBody2.conversation_id;
                    messageBody2.conversation_type.intValue();
                    Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
                    if (conversationK3 != null && conversationK3.getCoreInfo() != null) {
                        commandMessageHandler.logi("conversationInfoF addWaitConversation");
                        StringBuilder sb20 = StringBuilderCache.get();
                        sb20.append("MESSAGE_TYPE_BLOCK_COMMAND|");
                        sb20.append(UUID.randomUUID().toString());
                        final String strRelease = StringBuilderCache.release(sb20);
                        commandMessageHandler.getCmdMsgIntegrityManager().p3(strRelease);
                        IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.3
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String string;
                                CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                                StringBuilder sb21 = StringBuilderCache.get();
                                sb21.append(strRelease);
                                sb21.append("handleBlock get conversation info failed ");
                                sb21.append(iMError);
                                commandMessageHandler2.logw(StringBuilderCache.release(sb21));
                                if (iMError != null) {
                                    string = iMError.toString();
                                } else {
                                    string = "";
                                }
                                CommandMessageHandler.this.r3(messageBody2, commandMessage3, false, true, string);
                                CommandMessageHandler.this.getCmdMsgIntegrityManager().o3(strRelease, false);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                Conversation conversation2 = conversation;
                                if (conversation2 != null) {
                                    CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                                    StringBuilder sb21 = StringBuilderCache.get();
                                    sb21.append(strRelease);
                                    sb21.append(" handleBlock conversation ");
                                    sb21.append(conversation2.getConversationId());
                                    sb21.append(" call back success from ");
                                    commandMessageHandler2.logi(StringBuilderCache.release(sb21));
                                } else {
                                    CommandMessageHandler commandMessageHandler3 = CommandMessageHandler.this;
                                    StringBuilder sb22 = StringBuilderCache.get();
                                    sb22.append(strRelease);
                                    sb22.append(" handleBlock call back success from ");
                                    commandMessageHandler3.logi(StringBuilderCache.release(sb22));
                                }
                                CommandMessageHandler.this.r3(messageBody2, commandMessage3, true, true, "");
                                CommandMessageHandler.this.getCmdMsgIntegrityManager().o3(strRelease, true);
                            }
                        };
                        if (ImSdkWaitCheckerOptAB.LIZ(commandMessageHandler.imSdkContext)) {
                            commandMessageHandler.getDelayTaskWrapperManager().a.k3(conversationK3.getInboxType(), 500L, iRequestListener, messageBody2);
                            return null;
                        }
                        commandMessageHandler.getWaitChecker().j3(conversationK3.getInboxType(), messageBody2, iRequestListener);
                        return null;
                    }
                    commandMessageHandler.r3(messageBody2, commandMessage3, true, true, "");
                    return null;
                }
            });
            s3(messageBody, true);
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_MARK_COMMAND.getValue()) {
            boolean zCanSeeTopMsg = getIMClient().getBridge().canSeeTopMsg(messageBody.conversation_id);
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("handle:");
            sb16.append(messageBody.message_type);
            sb16.append(", hitExp: ");
            sb16.append(zCanSeeTopMsg);
            logd(StringBuilderCache.release(sb16));
            if (zCanSeeTopMsg) {
                v3(commandMessage2, messageBody);
                s3(messageBody, true);
                return;
            } else {
                boolean zBooleanValue4 = ((Boolean) executeReadBlock("MARK_COMMAND", DbType.MSG, DbExePriority.NORMAL, Boolean.FALSE, new ITaskRunnable() { // from class: X.14fZ
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() throws NumberFormatException {
                        boolean zBooleanValue5;
                        final Message messageLLLIIIIL;
                        long j;
                        final CommandMessageHandler commandMessageHandler = this.a;
                        MessageBody messageBody2 = messageBody;
                        commandMessageHandler.getClass();
                        try {
                            String str = messageBody2.conversation_id;
                            Map<String, String> map = messageBody2.ext;
                            HashMap map2 = null;
                            if (map != null && map.containsKey("s:server_message_id") && !TextUtils.isEmpty(map.get("s:server_message_id"))) {
                                try {
                                    j = Long.parseLong(map.get("s:server_message_id"));
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleMark", "java/lang/Exception", ProfileManager.VERSION);
                                    j = 0;
                                }
                                if (j != 0) {
                                    messageLLLIIIIL = commandMessageHandler.getIMMsgDaoDelegate().LJLI(j, str);
                                } else {
                                    messageLLLIIIIL = null;
                                }
                            } else {
                                String str2 = "";
                                if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(map.get("s:client_message_id"))) {
                                    str2 = map.get("s:client_message_id");
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    messageLLLIIIIL = commandMessageHandler.getIMMsgDaoDelegate().LJLI(messageBody2.server_message_id.longValue(), str);
                                } else {
                                    messageLLLIIIIL = commandMessageHandler.getIMMsgDaoDelegate().LLLIIIIL(str, str2);
                                }
                            }
                            if (messageLLLIIIIL != null) {
                                if (map != null) {
                                    map2 = new HashMap(map);
                                }
                                messageLLLIIIIL.setExt(map2);
                                ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14fg
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                        Message message = messageLLLIIIIL;
                                        if (ImSdkHighFreqSqlOpt2AB.LIZ(commandMessageHandler2.imSdkContext)) {
                                            DbUpdateMessageParam.Builder builderLIZIZ = DbUpdateMessageParam.LIZIZ();
                                            builderLIZIZ.LJI = true;
                                            return Boolean.valueOf(commandMessageHandler2.getIMMsgDaoDelegate().LJJIZ(message, builderLIZIZ.LIZ()));
                                        }
                                        return Boolean.valueOf(commandMessageHandler2.getIMMsgDaoDelegate().updateMessage(message));
                                    }
                                };
                                DbType dbType4 = DbType.SINGLE;
                                DbExePriority dbExePriority4 = DbExePriority.HIGH;
                                zBooleanValue5 = ((Boolean) commandMessageHandler.l3("handleMark.updateMsg", iTaskRunnable)).booleanValue();
                                if (zBooleanValue5) {
                                    commandMessageHandler.getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14et
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            commandMessageHandler.getObserverUtils().onUpdateMessage(Collections.singletonList(messageLLLIIIIL), -1);
                                        }
                                    });
                                }
                            } else {
                                zBooleanValue5 = true;
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleMark", "java/lang/Exception", ProfileManager.VERSION);
                            commandMessageHandler.loge("handle mark", e3);
                            zBooleanValue5 = false;
                        }
                        return Boolean.valueOf(zBooleanValue5);
                    }
                })).booleanValue();
                s3(messageBody, zBooleanValue4);
                r3(messageBody, null, zBooleanValue4, false, "");
                return;
            }
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_SEND_FAILED_RESP.getValue()) {
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("handle:");
            sb17.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb17));
            DbType dbType4 = DbType.SINGLE;
            DbExePriority dbExePriority4 = DbExePriority.HIGH;
            boolean zBooleanValue5 = ((Boolean) l3("SEND_FAILED_RESP", new ITaskRunnable() { // from class: X.14gb
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    boolean z2;
                    Map<String, String> map;
                    boolean zUpdateMessage;
                    final CommandMessageHandler commandMessageHandler = this.a;
                    MessageBody messageBody2 = messageBody;
                    commandMessageHandler.getClass();
                    boolean z3 = false;
                    try {
                        z2 = true;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleSendFailedResp", "java/lang/Exception", ProfileManager.VERSION);
                        commandMessageHandler.loge("handleSendFailedResp", e2);
                    }
                    if (!TextUtils.isEmpty(messageBody2.content) && (map = messageBody2.ext) != null) {
                        final String str = map.get("s:fail_ref_client_msg_id");
                        if (TextUtils.isEmpty(str)) {
                            commandMessageHandler.loge("handleSendFailedResp uuid invalid");
                        } else {
                            final Message messageLLLIIIIL = commandMessageHandler.getIMMsgDaoDelegate().LLLIIIIL(messageBody2.conversation_id, str);
                            if (messageLLLIIIIL == null) {
                                commandMessageHandler.loge("handleSendFailedResp no local msg, uuid:" + str);
                            } else {
                                messageLLLIIIIL.setMsgStatus(3);
                                commandMessageHandler.logi("check msg, handleSendFailedResp");
                                commandMessageHandler.G3(messageLLLIIIIL, messageBody2.content);
                                if (ImSdkHighFreqSqlOpt2AB.LIZ(commandMessageHandler.imSdkContext)) {
                                    DbUpdateMessageParam.Builder builderLIZIZ = DbUpdateMessageParam.LIZIZ();
                                    builderLIZIZ.LIZ = true;
                                    builderLIZIZ.LIZJ = true;
                                    zUpdateMessage = commandMessageHandler.getIMMsgDaoDelegate().LJJIZ(messageLLLIIIIL, builderLIZIZ.LIZ());
                                } else {
                                    zUpdateMessage = commandMessageHandler.getIMMsgDaoDelegate().updateMessage(messageLLLIIIIL, false, false);
                                }
                                if (zUpdateMessage) {
                                    commandMessageHandler.getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14gV
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String uuid;
                                            CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                            String str2 = str;
                                            Message message = messageLLLIIIIL;
                                            if (commandMessageHandler2.getTaskCheckerManager().l.LJI(str2)) {
                                                commandMessageHandler2.getObserverUtils().onSendMessageAsyncResp(message, true);
                                            }
                                            ObserverUtils observerUtils = commandMessageHandler2.getObserverUtils();
                                            observerUtils.getClass();
                                            observerUtils.onUpdateMessage(Collections.singletonList(message), -1);
                                            Conversation conversation = commandMessageHandler2.getConversationListModel().getConversation(message.getConversationId());
                                            if (conversation != null) {
                                                Message lastMessage = conversation.getLastMessage();
                                                if (lastMessage != null) {
                                                    uuid = lastMessage.getUuid();
                                                } else {
                                                    uuid = "";
                                                }
                                                boolean zEquals = TextUtils.equals(uuid, message.getUuid());
                                                if (!zEquals) {
                                                    message = lastMessage;
                                                }
                                                conversation.setLastMessage(message);
                                                ConversationExtUtilKt.LJIIZILJ(conversation, commandMessageHandler2.imSdkContext);
                                                if (zEquals) {
                                                    ConversationListModel conversationListModel = commandMessageHandler2.getConversationListModel();
                                                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                                    builder.withConversation(conversation);
                                                    UpdateConversationInfo updateConversationInfo = builder.LIZ;
                                                    updateConversationInfo.LIZJ = true;
                                                    updateConversationInfo.LIZIZ = true;
                                                    builder.withOldReason(2);
                                                    builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                                                    builder.from("handleSendFailedResp");
                                                    conversationListModel.k1(builder.build());
                                                }
                                            }
                                        }
                                    });
                                    z3 = zUpdateMessage;
                                } else {
                                    commandMessageHandler.loge("handleSendFailedResp update msg failed, uid:" + str);
                                    if (commandMessageHandler.getIMMsgDaoDelegate().LLLIIIIL(messageBody2.conversation_id, str) != null) {
                                        z2 = false;
                                    }
                                    commandMessageHandler.logi("handleSendFailedResp reprocess result " + z2);
                                    z3 = z2;
                                }
                                z2 = z3;
                            }
                        }
                    } else {
                        commandMessageHandler.loge("handleSendFailedResp content or ext invalid");
                    }
                    return Boolean.valueOf(z2);
                }
            })).booleanValue();
            s3(messageBody, zBooleanValue5);
            r3(messageBody, null, zBooleanValue5, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_VOIP_COMMAND.getValue()) {
            StringBuilder sb18 = StringBuilderCache.get();
            sb18.append("handle:");
            sb18.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb18));
            y3(i, messageBody);
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_TOGETHER_END_COMMAND.getValue()) {
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append("handle:");
            sb19.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb19));
            m3(i, messageBody);
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_ROLLBACK.getValue()) {
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append("handle:");
            sb20.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb20));
            p3(i, messageBody);
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_VOIP_UPDATE_COMMAND.getValue()) {
            StringBuilder sb21 = StringBuilderCache.get();
            sb21.append("handle:");
            sb21.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb21));
            executeReadBlock("NOTIFY_VOIP_UPDATE_COMMAND", DbType.MSG, DbExePriority.NORMAL, Boolean.FALSE, new ITaskRunnable() { // from class: X.14fp
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final CommandMessageHandler commandMessageHandler = this.a;
                    MessageBody messageBody2 = messageBody;
                    commandMessageHandler.getClass();
                    try {
                        Map<String, String> map = messageBody2.ext;
                        String str = "";
                        if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(map.get("s:client_message_id"))) {
                            str = map.get("s:client_message_id");
                        }
                        MissFeedShareCmdMessage missFeedShareCmdMessage = (MissFeedShareCmdMessage) GsonUtil.getGson().fromJson(messageBody2.content, MissFeedShareCmdMessage.class);
                        boolean z2 = true;
                        if (missFeedShareCmdMessage.LIZ() == 1) {
                            Message messageLJLI = commandMessageHandler.getIMMsgDaoDelegate().LJLI(missFeedShareCmdMessage.LIZIZ(), messageBody2.conversation_id);
                            if (messageLJLI != null) {
                                Map<String, List<LocalPropertyItem>> propertyItemListMap = messageLJLI.getPropertyItemListMap();
                                final Message messageY3 = commandMessageHandler.getConvertUtils().y3(messageLJLI, messageBody2, str);
                                messageY3.addExt("a:hint_type", "23");
                                messageY3.addLocalExt("miss_feed_share_roomid", String.valueOf(missFeedShareCmdMessage.LIZJ()));
                                DbType dbType5 = DbType.SINGLE;
                                DbExePriority dbExePriority5 = DbExePriority.HIGH;
                                StringBuilder sb22 = StringBuilderCache.get();
                                sb22.append("DbTask run command ");
                                sb22.append("missFeedShareCallCmd");
                                commandMessageHandler.logi(StringBuilderCache.release(sb22));
                                InterfaceC20383114iY iMMsgDaoDelegate = commandMessageHandler.getIMMsgDaoDelegate();
                                if (propertyItemListMap == messageY3.getPropertyItemListMap()) {
                                    z2 = false;
                                }
                                boolean zUpdateMessage = iMMsgDaoDelegate.updateMessage(messageY3, z2, false);
                                if (zUpdateMessage) {
                                    commandMessageHandler.I3(messageY3);
                                }
                                Boolean.valueOf(zUpdateMessage).booleanValue();
                                commandMessageHandler.l3("missFeedShareCallCmd.conv", new ITaskRunnable() { // from class: X.14l4
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                        Message message = messageY3;
                                        IMConversationDaoReadDelegate iMConversationDaoReadDelegate = commandMessageHandler2.getIMConversationDaoReadDelegate();
                                        String conversationId = message.getConversationId();
                                        message.getConversationType();
                                        Conversation conversationK3 = iMConversationDaoReadDelegate.k3(conversationId);
                                        Map<String, String> localExt = conversationK3.getLocalExt();
                                        HashMap map2 = new HashMap();
                                        IAspectWrapper.FilterMsgParam.Builder builder = new IAspectWrapper.FilterMsgParam.Builder();
                                        builder.LIZ = conversationK3;
                                        builder.LIZIZ = message;
                                        builder.LIZJ = map2;
                                        builder.LIZLLL = "CommandMessageHandler.msgFilter";
                                        commandMessageHandler2.getAspectWrapper().K0(new IAspectWrapper$FilterMsgParam$Builder$build$1(builder));
                                        localExt.putAll(map2);
                                        conversationK3.setLocalExt(new HashMap(localExt));
                                        if (commandMessageHandler2.getIMConversationDaoDelegate().updateConversationLocalExt(conversationK3)) {
                                            commandMessageHandler2.getConversationListModel().z3(conversationK3, "handleMissCallCmd");
                                            return null;
                                        }
                                        return null;
                                    }
                                });
                                return null;
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleMissFeedShareCallCmd", "java/lang/Throwable", ProfileManager.VERSION);
                        commandMessageHandler.loge("handleUpdateProperty", th);
                    }
                    return null;
                }
            });
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_UPDATE_MIN_INDEX.getValue()) {
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("handle:");
            sb22.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb22));
            C20364414fX c20364414fX = new C20364414fX(this, messageBody);
            DbType dbType5 = DbType.SINGLE;
            DbExePriority dbExePriority5 = DbExePriority.HIGH;
            boolean zBooleanValue6 = ((Boolean) l3("UpdateMinIndexCmd", c20364414fX)).booleanValue();
            s3(messageBody, zBooleanValue6);
            r3(messageBody, null, zBooleanValue6, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.getValue()) {
            StringBuilder sb23 = StringBuilderCache.get();
            sb23.append("handle:");
            sb23.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb23));
            boolean zBooleanValue7 = ((Boolean) executeReadBlock("RECALL_MSG_COMMAND", DbType.MSG, DbExePriority.NORMAL, Boolean.FALSE, new ITaskRunnable() { // from class: X.14hJ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    boolean zBooleanValue8;
                    final String str;
                    long jLongValue;
                    String safeString;
                    long j;
                    String safeString2;
                    final CommandMessageHandler commandMessageHandler = this.a;
                    MessageBody messageBody2 = messageBody;
                    commandMessageHandler.getClass();
                    try {
                        str = messageBody2.conversation_id;
                        jLongValue = messageBody2.server_message_id.longValue();
                        if (messageBody2.ext == null) {
                            safeString2 = "";
                            safeString = "";
                            j = 0;
                        } else {
                            safeString = commandMessageHandler.getCommonUtil().getSafeString(messageBody2.ext.get("s:target_client_message_id"));
                            j = commandMessageHandler.getCommonUtil().getLong(messageBody2.ext.get("s:target_server_message_id"), 0L);
                            safeString2 = commandMessageHandler.getCommonUtil().getSafeString(messageBody2.ext.get("s:client_message_id"));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleRecallMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        commandMessageHandler.loge("handleRecallMessage", th);
                        zBooleanValue8 = false;
                    }
                    if (!commandMessageHandler.getIMMsgDaoDelegate().B(str, safeString2) && !commandMessageHandler.getIMMsgDaoDelegate().Q(jLongValue, str)) {
                        final Message messageLLLIIIIL = commandMessageHandler.getIMMsgDaoDelegate().LLLIIIIL(str, safeString);
                        if (messageLLLIIIIL == null && TextUtils.isEmpty(safeString)) {
                            messageLLLIIIIL = commandMessageHandler.getIMMsgDaoDelegate().LJLI(j, str);
                        }
                        if (messageLLLIIIIL == null) {
                            commandMessageHandler.logi("handleRecallMessage local msg is null");
                            commandMessageHandler.F3(messageBody2, safeString2);
                        } else {
                            if (messageBody2.ext != null) {
                                HashMap map = new HashMap(messageBody2.ext);
                                map.remove("s:target_server_message_id");
                                map.remove("s:target_client_message_id");
                                messageLLLIIIIL.putExt(map);
                                DbType dbType6 = DbType.SINGLE;
                                DbExePriority dbExePriority6 = DbExePriority.NORMAL;
                                zBooleanValue8 = ((Boolean) commandMessageHandler.l3("RecallMessage", new ITaskRunnable() { // from class: X.14fh
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        boolean zUpdateMessage;
                                        CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                        Message message = messageLLLIIIIL;
                                        if (ImSdkHighFreqSqlOpt2AB.LIZ(commandMessageHandler2.imSdkContext)) {
                                            DbUpdateMessageParam.Builder builderLIZIZ = DbUpdateMessageParam.LIZIZ();
                                            builderLIZIZ.LJI = true;
                                            zUpdateMessage = commandMessageHandler2.getIMMsgDaoDelegate().LJJIZ(message, builderLIZIZ.LIZ());
                                        } else {
                                            zUpdateMessage = commandMessageHandler2.getIMMsgDaoDelegate().updateMessage(message);
                                        }
                                        return Boolean.valueOf(zUpdateMessage);
                                    }
                                })).booleanValue();
                                if (zBooleanValue8) {
                                    commandMessageHandler.I3(messageLLLIIIIL);
                                    commandMessageHandler.F3(messageBody2, safeString2);
                                }
                                commandMessageHandler.getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14hV
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                        commandMessageHandler2.getObserverUtils().onRecallMessage(messageLLLIIIIL);
                                    }
                                });
                                StringBuilder sb24 = StringBuilderCache.get();
                                sb24.append("ref_");
                                sb24.append(j);
                                final String strRelease = StringBuilderCache.release(sb24);
                                List<Pair> list = (List) commandMessageHandler.queryKvDBSync("handleRecallMessage", dbExePriority6, new ArrayList(0), new ITaskRunnable(str, strRelease) { // from class: X.14hn
                                    public final /* synthetic */ String b;

                                    {
                                        this.b = strRelease;
                                    }

                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        CommandMessageHandler commandMessageHandler2 = this.a;
                                        return commandMessageHandler2.getIMMsgKvDaoDelegate().L2(this.b);
                                    }
                                });
                                if (!list.isEmpty()) {
                                    final ArrayList arrayList = new ArrayList();
                                    for (Pair pair : list) {
                                        final String str2 = (String) pair.first;
                                        ReferenceInfo.Builder builderNewBuilder = ((ReferenceInfo) GsonUtil.getGson().fromJson((String) pair.second, ReferenceInfo.class)).newBuilder();
                                        builderNewBuilder.referenced_message_status(MessageStatus.RECALLED);
                                        ReferenceInfo referenceInfoBuild = builderNewBuilder.build();
                                        final String json = GsonUtil.getGson().toJson(referenceInfoBuild);
                                        final String str3 = strRelease;
                                        commandMessageHandler.writeKvDB("handleRecallMessage", DbExePriority.NORMAL, new ITaskRunnable(str, str2, str3, json) { // from class: X.14hl
                                            public final /* synthetic */ String b;
                                            public final /* synthetic */ String c;
                                            public final /* synthetic */ String d;

                                            {
                                                this.b = str2;
                                                this.c = str3;
                                                this.d = json;
                                            }

                                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                            public final Object LJLJLLL() {
                                                CommandMessageHandler commandMessageHandler2 = this.a;
                                                return Boolean.valueOf(commandMessageHandler2.getIMMsgKvDaoDelegate().Z2(this.b, this.c, this.d));
                                            }
                                        });
                                        Message messageLLLIIIIL2 = commandMessageHandler.getIMMsgDaoDelegate().LLLIIIIL(str, str2);
                                        if (messageLLLIIIIL2 != null) {
                                            messageLLLIIIIL2.setRefMsg(referenceInfoBuild);
                                            arrayList.add(messageLLLIIIIL2);
                                        }
                                        strRelease = str3;
                                    }
                                    if (!arrayList.isEmpty()) {
                                        commandMessageHandler.getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14ha
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                CommandMessageHandler commandMessageHandler2 = commandMessageHandler;
                                                commandMessageHandler2.getObserverUtils().onUpdateMessage(arrayList, -1);
                                            }
                                        });
                                    }
                                }
                                boolean zCanSeeTopMsg2 = commandMessageHandler.getIMClient().getBridge().canSeeTopMsg(messageBody2.conversation_id);
                                if (j > 0 && zCanSeeTopMsg2) {
                                    commandMessageHandler.getPullMarkMessageHandlerMultiInstanceExt().g3(j, messageBody2.conversation_id);
                                }
                            } else {
                                zBooleanValue8 = true;
                            }
                            StringBuilder sb25 = StringBuilderCache.get();
                            sb25.append("CommandMessageHandler MESSAGE_TYPE_RECALL_MSG_COMMAND process result ");
                            sb25.append(zBooleanValue8);
                            commandMessageHandler.logi(StringBuilderCache.release(sb25));
                            if (!zBooleanValue8) {
                                if (commandMessageHandler.getIMMsgDaoDelegate().LLLIIIIL(str, safeString) == null) {
                                    zBooleanValue8 = true;
                                } else {
                                    zBooleanValue8 = false;
                                }
                                StringBuilder sb26 = StringBuilderCache.get();
                                sb26.append("CommandMessageHandler MESSAGE_TYPE_RECALL_MSG_COMMAND reprocess result ");
                                sb26.append(zBooleanValue8);
                                commandMessageHandler.logi(StringBuilderCache.release(sb26));
                            }
                            return Boolean.valueOf(zBooleanValue8);
                        }
                    } else {
                        commandMessageHandler.logi("handleRecallMessage local cmd already exists");
                    }
                    zBooleanValue8 = true;
                    return Boolean.valueOf(zBooleanValue8);
                }
            })).booleanValue();
            s3(messageBody, zBooleanValue7);
            r3(messageBody, null, zBooleanValue7, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_VISIBLE_MESSAGE_COMMAND.getValue()) {
            StringBuilder sb24 = StringBuilderCache.get();
            sb24.append("CommandMessageHandlerhandle:");
            sb24.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb24));
            executeReadBlock("VISIBLE_MESSAGE_COMMAND", DbType.MSG, DbExePriority.NORMAL, Boolean.FALSE, new ITaskRunnable() { // from class: X.14f6
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final CommandMessageHandler commandMessageHandler = this.a;
                    MessageBody messageBody2 = messageBody;
                    commandMessageHandler.getClass();
                    StringBuilder sb25 = StringBuilderCache.get();
                    sb25.append("CommandMessageHandlerhandleMsgVisible msg = ");
                    sb25.append(messageBody2);
                    commandMessageHandler.logi(StringBuilderCache.release(sb25));
                    try {
                        JSONObject jSONObject = new JSONObject(messageBody2.content);
                        final long jOptLong = jSONObject.optLong("message_id");
                        String string = JSONObjectProtectorUtils.getString(jSONObject, "conversation_id");
                        jSONObject.optLong("conversation_index_v1");
                        jSONObject.optLong("conversation_index_v2");
                        jSONObject.optLong("conversation_type");
                        jSONObject.optInt("inbox_type");
                        if (jOptLong > 0 && !string.isEmpty()) {
                            Conversation conversation = commandMessageHandler.getConversationListModel().getConversation(string);
                            if (conversation == null) {
                                commandMessageHandler.logi("CommandMessageHandlerhandleMsgVisible,no local conversation");
                                new GetConversationInfoHandler(commandMessageHandler.imSdkContext, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.11
                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onFailure(IMError iMError) {
                                        CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                                        StringBuilder sb26 = StringBuilderCache.get();
                                        sb26.append("CommandMessageHandlerhandleMsgVisible GetConversationInfoHandler 失败 = ");
                                        sb26.append(iMError.toString());
                                        commandMessageHandler2.logi(StringBuilderCache.release(sb26));
                                    }

                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onSuccess(Conversation conversation2) {
                                        Conversation conversation3 = conversation2;
                                        CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                                        StringBuilder sb26 = StringBuilderCache.get();
                                        sb26.append("CommandMessageHandlerhandleMsgVisible GetConversationInfoHandler 成功 = ");
                                        sb26.append(conversation3.toString());
                                        commandMessageHandler2.logi(StringBuilderCache.release(sb26));
                                        CommandMessageHandler commandMessageHandler3 = CommandMessageHandler.this;
                                        long j = jOptLong;
                                        commandMessageHandler3.getClass();
                                        new GetMessageByIdHandler(commandMessageHandler3.imSdkContext, commandMessageHandler3.new AnonymousClass12(), true).F3(j, conversation3);
                                    }
                                }).G3(string, true);
                            } else {
                                commandMessageHandler.logi("CommandMessageHandlerhandleMsgVisible GetMessageByIdHandler");
                                new GetMessageByIdHandler(commandMessageHandler.imSdkContext, commandMessageHandler.new AnonymousClass12(), true).F3(jOptLong, conversation);
                            }
                        }
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.CommandMessageHandler", "handleMsgVisible", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        StringBuilder sb26 = StringBuilderCache.get();
                        sb26.append("CommandMessageHandlerhandleMsgVisible,Exception ");
                        sb26.append(e2);
                        commandMessageHandler.logi(StringBuilderCache.release(sb26));
                        return null;
                    }
                }
            });
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_IM_SYNC.getValue()) {
            StringBuilder sb25 = StringBuilderCache.get();
            sb25.append("handle:");
            sb25.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb25));
            u3(messageBody);
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_IM_SYNC_COMMAND.getValue()) {
            StringBuilder sb26 = StringBuilderCache.get();
            sb26.append("handle:");
            sb26.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb26));
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND.getValue()) {
            StringBuilder sb27 = StringBuilderCache.get();
            sb27.append("handle:");
            sb27.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb27));
            DbType dbType6 = DbType.SINGLE;
            DbExePriority dbExePriority6 = DbExePriority.HIGH;
            boolean zBooleanValue8 = ((Boolean) l3("NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND", new ITaskRunnable() { // from class: X.14hh
                /* JADX WARN: Removed duplicated region for block: B:34:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LJLJLLL() {
                    /*
                        Method dump skipped, instructions count: 306
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20377814hh.LJLJLLL():java.lang.Object");
                }
            })).booleanValue();
            s3(messageBody, zBooleanValue8);
            r3(messageBody, null, zBooleanValue8, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA.getValue()) {
            StringBuilder sb28 = StringBuilderCache.get();
            sb28.append("handle:");
            sb28.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb28));
            try {
                getObserverUtils().k3(getConvertUtils().y3(null, messageBody, ""), commandMessage2, i);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.CommandMessageHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb29 = StringBuilderCache.get();
                sb29.append("parse message exception ");
                sb29.append(Log.getStackTraceString(e2));
                loge(StringBuilderCache.release(sb29));
            }
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_BIZ_COMMAND.getValue()) {
            StringBuilder sb30 = StringBuilderCache.get();
            sb30.append("handle:");
            sb30.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb30));
            try {
                getObserverUtils().k3(getConvertUtils().y3(null, messageBody, ""), commandMessage2, i);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.i.co.in.lin.ha.CommandMessageHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb31 = StringBuilderCache.get();
                sb31.append("parse message exception ");
                sb31.append(Log.getStackTraceString(e3));
                loge(StringBuilderCache.release(sb31));
            }
            s3(messageBody, true);
            r3(messageBody, null, true, false, "");
            return;
        }
        if (messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS.getValue()) {
            StringBuilder sb32 = StringBuilderCache.get();
            sb32.append("handle:");
            sb32.append(messageBody.message_type);
            logi(StringBuilderCache.release(sb32));
            DbType dbType7 = DbType.SINGLE;
            DbExePriority dbExePriority7 = DbExePriority.HIGH;
            boolean zBooleanValue9 = ((Boolean) l3("MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS", new ITaskRunnable() { // from class: X.14fo
                /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:4:0x000a, B:5:0x0018, B:7:0x0025, B:8:0x002f, B:10:0x0037, B:12:0x0044, B:13:0x0051), top: B:18:0x000a }] */
                /* JADX WARN: Removed duplicated region for block: B:8:0x002f A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:4:0x000a, B:5:0x0018, B:7:0x0025, B:8:0x002f, B:10:0x0037, B:12:0x0044, B:13:0x0051), top: B:18:0x000a }] */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LJLJLLL() {
                    /*
                        r7 = this;
                        com.bytedance.im.core.internal.link.handler.CommandMessageHandler r5 = r7.a
                        com.bytedance.im.core.proto.MessageBody r0 = r2
                        com.bytedance.im.core.model.CommandMessage r1 = r3
                        java.lang.String r6 = "handleUpdateThreadSubscribeStatus threadId="
                        if (r1 != 0) goto L18
                        com.google.gson.Gson r2 = com.bytedance.im.core.internal.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> L5c
                        java.lang.String r1 = r0.content     // Catch: java.lang.Throwable -> L5c
                        java.lang.Class<com.bytedance.im.core.model.CommandMessage> r0 = com.bytedance.im.core.model.CommandMessage.class
                        java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L5c
                        com.bytedance.im.core.model.CommandMessage r1 = (com.bytedance.im.core.model.CommandMessage) r1     // Catch: java.lang.Throwable -> L5c
                    L18:
                        java.lang.String r4 = r1.LJJIIZ     // Catch: java.lang.Throwable -> L5c
                        com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate r0 = r5.getIMConversationDaoReadDelegate()     // Catch: java.lang.Throwable -> L5c
                        com.bytedance.im.core.model.Conversation r3 = r0.i3(r4)     // Catch: java.lang.Throwable -> L5c
                        r0 = 1
                        if (r3 != 0) goto L2f
                        java.lang.String r1 = " is null"
                        java.lang.String r1 = O.O.C(r6, r4, r1)     // Catch: java.lang.Throwable -> L5c
                        r5.logi(r1)     // Catch: java.lang.Throwable -> L5c
                        goto L6c
                    L2f:
                        int r2 = r3.getThreadSubscribeStatus()     // Catch: java.lang.Throwable -> L5c
                        int r1 = r1.LJJIJ     // Catch: java.lang.Throwable -> L5c
                        if (r2 == r1) goto L6c
                        r3.setThreadSubscribeStatus(r1)     // Catch: java.lang.Throwable -> L5c
                        X.14jt r0 = r5.getIMConversationDaoDelegate()     // Catch: java.lang.Throwable -> L5c
                        boolean r0 = r0.LJJJJJ(r1, r4)     // Catch: java.lang.Throwable -> L5c
                        if (r0 == 0) goto L51
                        com.bytedance.im.core.internal.link.handler.IMHandlerCenter r2 = r5.getIMHandlerCenter()     // Catch: java.lang.Throwable -> L5c
                        X.14fy r1 = new X.14fy     // Catch: java.lang.Throwable -> L5c
                        r1.<init>()     // Catch: java.lang.Throwable -> L5c
                        r2.postRunnable(r1)     // Catch: java.lang.Throwable -> L5c
                        goto L6c
                    L51:
                        X.14jt r0 = r5.getIMConversationDaoDelegate()     // Catch: java.lang.Throwable -> L5c
                        boolean r0 = r0.hasLocalConversation(r4)     // Catch: java.lang.Throwable -> L5c
                        r0 = r0 ^ 1
                        goto L6c
                    L5c:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.b.i.co.in.lin.ha.CommandMessageHandler"
                        java.lang.String r0 = "handleUpdateThreadSubscribeStatus"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        r5.loge(r0, r4)
                        r0 = 0
                    L6c:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20366114fo.LJLJLLL():java.lang.Object");
                }
            })).booleanValue();
            s3(messageBody, zBooleanValue9);
            r3(messageBody, null, zBooleanValue9, false, "");
            return;
        }
        return;
        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CommandMessageHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
        StringBuilder sb33 = StringBuilderCache.get();
        sb33.append("Exception when handle command message ");
        sb33.append(messageBody);
        sb33.append(" with exception: ");
        sb33.append(e);
        loge(StringBuilderCache.release(sb33));
        D3(messageBody, commandMessage2, e);
    }

    public final void n3(Conversation conversation, final MessageBody messageBody, final String str, int i) {
        BaseAggregationTask getConvMemberListManualTriggerTask;
        IRequestListener<String> iRequestListener = new IRequestListener<String>() { // from class: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.2
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String string;
                if (iMError != null) {
                    string = iMError.toString();
                } else {
                    string = "";
                }
                CommandMessageHandler.this.r3(messageBody, null, false, true, string);
                CommandMessageHandler.this.getCmdMsgIntegrityManager().o3(str, false);
                CommandMessageHandler commandMessageHandler = CommandMessageHandler.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" getMemberList get member list failed ");
                sb.append(iMError);
                commandMessageHandler.logw(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str2) {
                String str3 = str2;
                CommandMessageHandler.this.r3(messageBody, null, true, true, "");
                CommandMessageHandler.this.getCmdMsgIntegrityManager().o3(str, true);
                if (str3 != null) {
                    CommandMessageHandler commandMessageHandler = CommandMessageHandler.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" getMemberList conversationId=");
                    sb.append(str3);
                    sb.append(" callback success");
                    commandMessageHandler.logi(StringBuilderCache.release(sb));
                    return;
                }
                CommandMessageHandler commandMessageHandler2 = CommandMessageHandler.this;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" getMemberList callback success");
                commandMessageHandler2.logi(StringBuilderCache.release(sb2));
            }
        };
        getCmdMsgIntegrityManager().p3(str);
        if (i == 0) {
            getConvMemberListManualTriggerTask = new GetConvMemberListTask(conversation, iRequestListener);
        } else {
            getConvMemberListManualTriggerTask = new GetConvMemberListManualTriggerTask(conversation, iRequestListener);
        }
        getAggregationManager().g3(getConvMemberListManualTriggerTask);
    }

    public final void E3(Long l, int i, String str, MessageBody messageBody) {
        CmdReceivedVersionRangeManager cmdReceivedVersionRangeManager = getCmdReceivedVersionRangeManager();
        CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfoG3 = cmdReceivedVersionRangeManager.g3();
        getCmdReceivedVersionRangeManager().m3(l);
        getCmdPerformanceManager().h3(0, messageBody);
        CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfoG32 = cmdReceivedVersionRangeManager.g3();
        if (!checkCmdReceivedCompleteInfoG32.LIZ && checkCmdReceivedCompleteInfoG3.LIZ) {
            getIMPerfMonitor().p3(new CmdNotCompleteInfo(false, true, false, "", -1L, Long.valueOf(getSPUtils().l3(i)), -1L, l, str, checkCmdReceivedCompleteInfoG3, checkCmdReceivedCompleteInfoG32));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.CmdHandleResultType H3(final com.bytedance.im.core.model.CommandMessage r18, final com.bytedance.im.core.proto.MessageBody r19, boolean r20, int r21) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.H3(com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody, boolean, int):com.bytedance.im.core.internal.link.handler.CmdHandleResultType");
    }

    public final void r3(MessageBody messageBody, CommandMessage commandMessage, boolean z, boolean z2, String str) {
        getCmdMsgIntegrityManager().k3(messageBody, commandMessage, z, z2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean C3(java.lang.String r15, int r16, long r17, long r19, int r21, java.util.List<com.bytedance.im.core.proto.MuteReadBadgeCountInfo> r22, com.bytedance.im.core.proto.ConvUnreadUnion r23, com.bytedance.im.core.proto.ThreadReadBadgeCountInfo r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.CommandMessageHandler.C3(java.lang.String, int, long, long, int, java.util.List, com.bytedance.im.core.proto.ConvUnreadUnion, com.bytedance.im.core.proto.ThreadReadBadgeCountInfo, boolean):boolean");
    }
}
