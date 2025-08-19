package com.bytedance.im.core.internal.utils;

import X.C20365814fl;
import X.InterfaceC20383114iY;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.ClearConversationMessageV2Handler;
import com.bytedance.im.core.internal.link.handler.msg.DeleteMsgHandler;
import com.bytedance.im.core.internal.link.handler.sendmsg.P2PSendHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbQueryMessageParam;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.model.UserAction;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.SendMessageP2PRequestBody;
import com.bytedance.im.core.proto.SendType;
import com.bytedance.im.core.proto.SendUserActionResponseBody;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.utils.ClearMsgAction$run$1;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class MessageUtils extends MultiInstanceBaseObject implements IMessageUtils {
    public MessageUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public static long n3(Message message) {
        if (message == null) {
            return 0L;
        }
        return message.getIndex();
    }

    public static long o3(Message message) {
        if (message == null) {
            return 0L;
        }
        return message.getIndexInConversationV2();
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final boolean LLLLLLZ(Message message) {
        if (message.getSvrStatus() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final Message A(final String str) {
        return (Message) executeReadBlock("getMsgFromDb.uuid", DbType.MSG, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14iO
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                return messageUtils.getIMMsgDaoDelegate().T2(str);
            }
        });
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final boolean LLLLZI(Message message) {
        Map<String, String> localExt;
        String str;
        if (message == null || (localExt = message.getLocalExt()) == null || (str = localExt.get("s:send_response_check_code")) == null) {
            return false;
        }
        return ProfileManager.VERSION.equals(str);
    }

    public final Message l3(Message message) {
        if (message == null || getConversationListModel().isConversationForeground(message.getConversationId()) || message.isSelf()) {
            return null;
        }
        return message;
    }

    public static boolean u3(Message message) {
        if (message == null) {
            return false;
        }
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null && localExt.containsKey("s:send_response_check_code")) {
            return TextUtils.equals("0", localExt.get("s:send_response_check_code"));
        }
        return true;
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void LLIL(final Message message) {
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14lG
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                Message message2 = message;
                if (message2 == null) {
                    messageUtils.getClass();
                    return null;
                }
                if (!messageUtils.getIMAttachmentDaoDelegate().LJLJLJ(message2.getConversationId(), message2.getAttachments())) {
                    return null;
                }
                return message2;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14eo
            public final /* synthetic */ IRequestListener b = null;

            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener = this.b;
                if (obj != null) {
                    messageUtils.getObserverUtils().onUpdateMessage(Collections.singletonList(obj), -1);
                    if (iRequestListener != null) {
                        iRequestListener.onSuccess(obj);
                        return;
                    }
                    return;
                }
                if (iRequestListener != null) {
                    iRequestListener.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                } else {
                    messageUtils.getClass();
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateMessageAttachment", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    public final long j3(Message message) {
        if (message == null || !getIMClient().getBridge().needUpdateConvTime(message)) {
            return -1L;
        }
        Map<String, String> ext = message.getExt();
        if (ext != null && ext.containsKey("s:do_not_pop_conversation") && "true".equals(ext.get("s:do_not_pop_conversation"))) {
            return -1L;
        }
        return message.getCreatedAt();
    }

    public final boolean q3(MessageBody messageBody) {
        Map<String, String> map;
        if (!getCommandMessageHandler().z3(messageBody) && messageBody != null && (map = messageBody.ext) != null && !TextUtils.isEmpty(map.get("a:ser_msg_delay"))) {
            return true;
        }
        return false;
    }

    public final void v3(Conversation conversation) {
        if (conversation != null) {
            ConversationListModel conversationListModel = getConversationListModel();
            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
            builder.withConversation(conversation);
            builder.withOldReason(2);
            builder.LIZ.LIZJ = !getCommonUtil().h3();
            builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
            builder.from("updatedMessage");
            conversationListModel.k1(builder.build());
        }
    }

    public final boolean t3(MessageBody messageBody) {
        Integer num;
        if (messageBody == null || (num = messageBody.message_type) == null) {
            return false;
        }
        MessageType messageTypeFromValue = MessageType.fromValue(num.intValue());
        if (messageTypeFromValue != null) {
            switch (C20365814fl.LIZ[messageTypeFromValue.ordinal()]) {
                case 1:
                    return false;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                case 18:
                case 19:
                case 20:
                case 21:
                case MotionEventCompat.AXIS_GAS /* 22 */:
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                case 24:
                case MotionEventCompat.AXIS_TILT /* 25 */:
                case 26:
                    return true;
                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    IMSdkContext context = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    int i = !context.isPigeon() ? 1 : 0;
                    ABSettingsManager.LIZ.getClass();
                    if (ABSettingsManager.LIZIZ(context, "im_group_manager_see_history_msg_setting", i, true) != 1) {
                        return false;
                    }
                    return true;
            }
        }
        if (messageBody.message_type.intValue() >= MessageType.MESSAGE_TYPE_COMMAND.getValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void LLJJIII(Message message, IRequestListener<Message> iRequestListener) {
        getIMHandlerCenter().recallMsg(message, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void addMessage(Message message, IRequestListener<Message> iRequestListener) {
        h3(iRequestListener, message, null);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void LJJLIIIJJIZ(String str, ClearMsgAction$run$1 clearMsgAction$run$1) {
        new ClearConversationMessageV2Handler(this.imSdkContext, clearMsgAction$run$1).F3(str);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void modifyMsgProperty(ModifyMsgPropertyMsg modifyMsgPropertyMsg, IRequestListener<ModifyMsgPropertyMsg> iRequestListener) {
        getIMHandlerCenter().modifyMsgProperty(modifyMsgPropertyMsg, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void sendUserAction(UserAction userAction, IRequestListener<Boolean> iRequestListener) {
        getIMHandlerCenter().sendUserAction(userAction, null);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final Message LLIILZL(final String str, final String str2) {
        return (Message) executeReadBlock("getMsgFromDb", DbType.MSG, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14iM
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                return messageUtils.getIMMsgDaoDelegate().LLLII(str, str2);
            }
        });
    }

    public final void x3(final Message message, final IRequestListener<Message> iRequestListener) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.0Mjh
            /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() throws java.lang.NumberFormatException {
                /*
                    r8 = this;
                    com.bytedance.im.core.internal.utils.MessageUtils r6 = r8.a
                    com.bytedance.im.core.model.Message r4 = r2
                    com.bytedance.im.core.mi.IMSdkContext r0 = r6.imSdkContext
                    java.lang.String r2 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
                    com.bytedance.im.core.exp.ImCopyShareMergeABManager$ShareMergeRefactorConfig r0 = com.bytedance.im.core.exp.ImCopyShareMergeABManager.LIZ(r0)
                    boolean r0 = r0.LIZ()
                    r7 = 0
                    if (r0 == 0) goto L87
                    java.lang.String r0 = "<this>"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.util.Map r1 = r4.getLocalExt()
                    java.lang.String r0 = "a:share_merge_origin_msg_id"
                    java.lang.Object r0 = r1.get(r0)
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 == 0) goto L85
                    java.lang.Long r3 = kotlin.text.StringsKt.toLongOrNull(r0)
                L2d:
                    java.util.Map r1 = r4.getLocalExt()
                    java.lang.String r0 = "a:share_merge_origin_version"
                    java.lang.Object r0 = r1.get(r0)
                    java.lang.String r0 = (java.lang.String) r0
                    r5 = 0
                    if (r0 == 0) goto L83
                    int r1 = java.lang.Integer.parseInt(r0)
                L40:
                    if (r3 == 0) goto L60
                    com.bytedance.im.core.mi.IMSdkContext r0 = r6.imSdkContext
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
                    com.bytedance.im.core.exp.ImCopyShareMergeABManager$ShareMergeRefactorConfig r0 = com.bytedance.im.core.exp.ImCopyShareMergeABManager.LIZ(r0)
                    int r0 = r0.LIZJ()
                    if (r1 < r0) goto L60
                    X.0Mji r2 = r6.getIMCopyShareMergeListDaoDelegate()
                    long r0 = r3.longValue()
                    boolean r0 = r2.LJJJIL(r4, r0)
                L5d:
                    if (r0 == 0) goto L9c
                    return r4
                L60:
                    com.bytedance.im.core.mi.IMSdkContext r3 = r6.imSdkContext
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                    com.bytedance.im.core.ab_settings.ABSettingsManager r2 = com.bytedance.im.core.ab_settings.ABSettingsManager.LIZ     // Catch: java.lang.Exception -> L90
                    java.lang.String r1 = "im_share_merge_refactor_cover_valid"
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L90
                    r2.getClass()     // Catch: java.lang.Exception -> L90
                    java.lang.Object r0 = com.bytedance.im.core.ab_settings.ABSettingsManager.LIZLLL(r3, r1, r0, r5)     // Catch: java.lang.Exception -> L90
                    java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L90
                    boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L90
                    if (r0 == 0) goto L9c
                    X.0Mle r0 = r6.getIMShareMergeListDaoDelegate()
                    boolean r0 = r0.updateMsg(r4)
                    goto L5d
                L83:
                    r1 = 0
                    goto L40
                L85:
                    r3 = r7
                    goto L2d
                L87:
                    X.0Mle r0 = r6.getIMShareMergeListDaoDelegate()
                    boolean r0 = r0.updateMsg(r4)
                    goto L5d
                L90:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.i.co.exp1.ImCopyShareMergeABManager"
                    java.lang.String r0 = "isCoverValid"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L9c:
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C580940Mjh.LJLJLLL():java.lang.Object");
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14iW
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                Message message2 = (Message) obj;
                if (message2 != null) {
                    List list = (List) ((ConcurrentHashMap) messageUtils.getObserverUtils().l).get(MsgExtKt.getMergeShareCardConId(message2));
                    if (list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC20383014iX) it.next()).updateMessage(message2);
                        }
                    }
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(message2);
                        return;
                    }
                    return;
                }
                if (iRequestListener2 != null) {
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                } else {
                    messageUtils.getClass();
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateShareMergeMessage", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void A1(final Message message, final IRequestListener iRequestListener) {
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iI
            public final /* synthetic */ boolean c = true;

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                Message message2 = message;
                boolean z = this.c;
                if (messageUtils.getIMMsgDaoDelegate().updateMessage(message2)) {
                    if (messageUtils.getSearchUtils().j3() && z) {
                        messageUtils.getFTSSearchMsgBizDaoDelegate().insertOrUpdate(message2);
                    }
                    return message2;
                }
                return null;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ep
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                if (obj != null) {
                    messageUtils.getObserverUtils().onUpdateMessage(Collections.singletonList(obj), -1);
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(obj);
                        return;
                    }
                    return;
                }
                if (iRequestListener2 != null) {
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                } else {
                    messageUtils.getClass();
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateMessage", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    public final Message k3(String str, String str2) {
        InterfaceC20383114iY iMMsgDaoDelegate = getIMMsgDaoDelegate();
        DbQueryMessageParam.LJ.getClass();
        DbQueryMessageParam.Builder builder = new DbQueryMessageParam.Builder();
        builder.LIZ = true;
        builder.LIZIZ = true;
        builder.LIZJ = true;
        builder.LIZLLL = true;
        return iMMsgDaoDelegate.LLIIIJ(str, str2, new DbQueryMessageParam(builder.LIZ, builder.LIZIZ, builder.LIZJ, builder.LIZLLL));
    }

    public final List<Message> m3(String str, List<Message> list) {
        if (list == null || list.isEmpty() || getConversationListModel().isConversationForeground(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            if (!message.isSelf()) {
                arrayList.add(message);
            }
        }
        return arrayList;
    }

    public final boolean r3(MessageBody messageBody, long j) {
        if (messageBody != null && messageBody.status != null) {
            if (!this.imSdkContext.isPigeon() || messageBody.status.intValue() == 0) {
                if (this.imSdkContext.isPigeon()) {
                    return true;
                }
                Long l = messageBody.index_in_conversation;
                if (l != null && j < l.longValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean s3(Message message, String str) {
        Map<String, String> ext;
        String str2;
        String str3;
        if (message != null && (ext = message.getExt()) != null) {
            if (ext.containsKey("s:visible") && (str3 = ext.get("s:visible")) != null) {
                for (String str4 : str3.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if (str4.trim().equals(str)) {
                        return false;
                    }
                }
                return true;
            }
            if (ext.containsKey("s:invisible") && (str2 = ext.get("s:invisible")) != null) {
                for (String str5 : str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if (str5.trim().equals(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void updateMessage(final Message message, final IRequestListener<Message> iRequestListener) {
        final String stackTraceString;
        if (MsgExtKt.LIZIZ(message)) {
            x3(message, iRequestListener);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(message.toSimpleString());
        logi(StringBuilderCache.release(sb));
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        if (getDebugConfigUtils().isDebug()) {
            stackTraceString = Log.getStackTraceString(new Exception("updateMessageInner1 调用链"));
        } else {
            stackTraceString = null;
        }
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gZ
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                long orderIndex;
                MessageUtils messageUtils = this.a;
                Message message2 = message;
                boolean zUpdateMessage = messageUtils.getIMMsgDaoDelegate().updateMessage(message2);
                IMConversationDaoReadDelegate iMConversationDaoReadDelegate = messageUtils.getIMConversationDaoReadDelegate();
                String conversationId = message2.getConversationId();
                message2.getConversationType();
                Conversation conversationK3 = iMConversationDaoReadDelegate.k3(conversationId);
                boolean z = false;
                if (conversationK3 != null) {
                    Message lastMessage = conversationK3.getLastMessage();
                    if (!message2.isDeleted()) {
                        if (lastMessage != null) {
                            orderIndex = lastMessage.getOrderIndex();
                        } else {
                            orderIndex = Long.MIN_VALUE;
                        }
                        if (orderIndex == message2.getOrderIndex()) {
                            z = true;
                            conversationK3.setLastMessage(message2);
                            ConversationExtUtilKt.LJIIZILJ(conversationK3, messageUtils.imSdkContext);
                            conversationK3.setUnreadCount(messageUtils.getIMConversationDaoDelegate().computeUnreadCount(conversationK3));
                            if (messageUtils.getCommonUtil().h3()) {
                                messageUtils.getConversationListModel().m3(conversationK3, "addMessage", !ImSdkHighFreqSqlOpt2AB.LIZ(messageUtils.imSdkContext));
                            }
                            conversationK3.setUpdatedTime(Math.max(conversationK3.getUpdatedTime(), message2.getCreatedAt()));
                            conversationK3.setLastMessageIndex(Math.max(conversationK3.getLastMessageIndex(), message2.getIndex()));
                            if (ImSdkHighFreqSqlOpt2AB.LIZ(messageUtils.imSdkContext)) {
                                DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                                builder.LIZIZ();
                                builder.LJIILL = true;
                                builder.LJIILJJIL = true;
                                builder.LIZLLL = true;
                                messageUtils.getIMConversationDaoDelegate().LJJIJIL(conversationK3, builder.LIZ());
                            } else {
                                messageUtils.getIMConversationDaoDelegate().updateConversation(conversationK3);
                            }
                        }
                    }
                }
                if (!z) {
                    conversationK3 = null;
                }
                if (!zUpdateMessage) {
                    message2 = null;
                }
                return new Pair(message2, conversationK3);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14f2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                String str = stackTraceString;
                IRequestListener iRequestListener2 = iRequestListener;
                Pair pair = (Pair) obj;
                messageUtils.getClass();
                Object obj2 = pair.first;
                if (obj2 != null) {
                    messageUtils.imSdkContext.LJII().monitorMainThreadOp("MessageUtils_updateMessageInner1", str);
                    messageUtils.getObserverUtils().onUpdateMessage(Collections.singletonList(obj2), -1);
                    if (iRequestListener2 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        iRequestListener2.onSuccess(obj2);
                        IHostUtils iHostUtilsLJII = messageUtils.imSdkContext.LJII();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("listener=");
                        sb2.append(iRequestListener2);
                        sb2.append(" cost=");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        iHostUtilsLJII.monitorMainThreadOp("MessageUtils_updateMessageInner1", StringBuilderCache.release(sb2));
                    }
                } else if (iRequestListener2 != null) {
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                }
                messageUtils.v3((Conversation) pair.second);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateMessageInner1", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<com.bytedance.im.core.model.Message, com.bytedance.im.core.model.Conversation> g3(com.bytedance.im.core.model.Message r11, com.bytedance.im.core.model.UpdateMessageParam r12) {
        /*
            r10 = this;
            X.14iY r0 = r10.getIMMsgDaoDelegate()
            boolean r9 = r0.insertMessage(r11)
            if (r9 != 0) goto L3d
            java.lang.String r1 = r11.getConversationId()
            java.lang.String r0 = r11.getUuid()
            com.bytedance.im.core.model.Message r2 = r10.k3(r1, r0)
            if (r2 == 0) goto L3d
            if (r12 == 0) goto L3d
            X.14iY r1 = r10.getIMMsgDaoDelegate()
            com.bytedance.im.core.model.DbUpdateMessageParam r0 = com.bytedance.im.core.model.DbUpdateMessageParam.LIZ(r12)
            boolean r9 = r1.LJJIZ(r11, r0)
            if (r9 == 0) goto L3d
            java.util.Map r0 = r2.getExt()
            r11.setExt(r0)
            int r0 = r2.getSvrStatus()
            r11.setSvrStatus(r0)
            int r0 = r2.getDeleted()
            r11.setDeleted(r0)
        L3d:
            r8 = 0
            if (r9 == 0) goto Led
            com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate r1 = r10.getIMConversationDaoReadDelegate()
            java.lang.String r0 = r11.getConversationId()
            com.bytedance.im.core.model.Conversation r4 = r1.i3(r0)
            if (r4 == 0) goto Led
            com.bytedance.im.core.model.Message r1 = r4.getLastMessage()
            boolean r0 = r11.isDeleted()
            r5 = 1
            if (r0 != 0) goto L6f
            if (r1 == 0) goto Le9
            long r6 = r1.getOrderIndex()
        L5f:
            long r1 = r11.getOrderIndex()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L6f
            r4.setLastMessage(r11)
            com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext
            com.bytedance.im.core.internal.utils.ConversationExtUtilKt.LJIIZILJ(r4, r0)
        L6f:
            X.14jt r0 = r10.getIMConversationDaoDelegate()
            long r0 = r0.computeUnreadCount(r4)
            r4.setUnreadCount(r0)
            com.bytedance.im.core.internal.utils.CommonUtil r0 = r10.getCommonUtil()
            boolean r0 = r0.h3()
            if (r0 == 0) goto L95
            com.bytedance.im.core.model.ConversationListModel r2 = r10.getConversationListModel()
            com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext
            boolean r0 = com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB.LIZ(r0)
            r1 = r0 ^ 1
            java.lang.String r0 = "addMessage"
            r2.m3(r4, r0, r1)
        L95:
            long r2 = r4.getUpdatedTime()
            long r0 = r11.getCreatedAt()
            long r0 = java.lang.Math.max(r2, r0)
            r4.setUpdatedTime(r0)
            long r2 = r4.getLastMessageIndex()
            long r0 = r11.getIndex()
            long r0 = java.lang.Math.max(r2, r0)
            r4.setLastMessageIndex(r0)
            com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext
            boolean r0 = com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB.LIZ(r0)
            if (r0 == 0) goto Le0
            com.bytedance.im.core.model.DbUpdateConversationParam$Builder r0 = new com.bytedance.im.core.model.DbUpdateConversationParam$Builder
            r0.<init>()
            r0.LIZIZ()
            r0.LJIILL = r5
            r0.LJIILJJIL = r5
            r0.LIZLLL = r5
            com.bytedance.im.core.model.DbUpdateConversationParam r1 = r0.LIZ()
            X.14jt r0 = r10.getIMConversationDaoDelegate()
            boolean r0 = r0.LJJIJIL(r4, r1)
        Ld5:
            if (r0 == 0) goto Led
        Ld7:
            android.util.Pair r0 = new android.util.Pair
            if (r9 != 0) goto Ldc
            r11 = r8
        Ldc:
            r0.<init>(r11, r4)
            return r0
        Le0:
            X.14jt r0 = r10.getIMConversationDaoDelegate()
            boolean r0 = r0.updateConversation(r4)
            goto Ld5
        Le9:
            r6 = -9223372036854775808
            goto L5f
        Led:
            r4 = r8
            goto Ld7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.MessageUtils.g3(com.bytedance.im.core.model.Message, com.bytedance.im.core.model.UpdateMessageParam):android.util.Pair");
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void sendP2PMessage(Message message, long j) {
        P2PSendHandler p2PSendHandler = new P2PSendHandler(this.imSdkContext);
        if (message == null) {
            p2PSendHandler.k3(RequestItem.g3(p2PSendHandler.imSdkContext, -1015));
            return;
        }
        Conversation conversation = p2PSendHandler.getConversationListModel().getConversation(message.getConversationId());
        if (conversation == null) {
            p2PSendHandler.k3(RequestItem.g3(p2PSendHandler.imSdkContext, -1017));
            return;
        }
        List<Long> listSingletonList = Collections.singletonList(Long.valueOf(j));
        if (!p2PSendHandler.getCloudConfig().isP2PEnabled()) {
            p2PSendHandler.loge("P2PSendHandler sendP2P, isP2PEnabled=false");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long p2PMinInterval = p2PSendHandler.getCloudConfig().getP2PMinInterval();
        if (jCurrentTimeMillis - P2PSendHandler.d < p2PMinInterval) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("P2PSendHandler sendP2P, interval less than :");
            sb.append(p2PMinInterval);
            p2PSendHandler.loge(StringBuilderCache.release(sb));
            return;
        }
        P2PSendHandler.d = jCurrentTimeMillis;
        SendMessageP2PRequestBody.Builder builder = new SendMessageP2PRequestBody.Builder();
        builder.send_type(SendType.BY_CONVERSATION);
        builder.conversation_id(conversation.getConversationId());
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.message_type(Integer.valueOf(message.getMsgType()));
        builder.content(message.getContent());
        builder.client_message_id(message.getUuid());
        if (listSingletonList != null) {
            builder.visible_user(listSingletonList);
        }
        if (message.getExt() != null) {
            builder.ext(message.getExt());
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.send_message_p2p_body(builder.build());
        p2PSendHandler.B3(conversation.getInboxType(), builder2.build(), new Object[0]);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void I2(IRequestListener iRequestListener, Message message, Runnable runnable) {
        h3(iRequestListener, message, runnable);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void LLLLII(Message message, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam) {
        p2(message, false, iRequestListener, updateMessageParam);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void getMsgByServerId(long j, Conversation conversation, IRequestListener<Message> iRequestListener) {
        getIMHandlerCenter().getMsgByServerID(j, conversation, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void modifyMsgProperty(ModifyMsgPropertyMsg modifyMsgPropertyMsg, boolean z, IRequestListener<ModifyMsgPropertyMsg> iRequestListener) {
        getIMHandlerCenter().modifyMsgProperty(modifyMsgPropertyMsg, z, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void pullMsgByServerId(long j, Conversation conversation, IRequestListener<Message> iRequestListener) {
        getIMHandlerCenter().pullMsgByServerId(j, conversation, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void sendMessage(Message message, Map<String, String> map, IRequestListener<Message> iRequestListener) {
        getIMHandlerCenter().sendMessage(message, map, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void v2(Message message, boolean z, IRequestListener<Message> iRequestListener) {
        getIMHandlerCenter().deleteMsg(message, z, iRequestListener);
    }

    public static void w3(Message message, Message message2, UpdateMessageParam updateMessageParam) {
        if (updateMessageParam.LIZIZ) {
            message.setMessageStatus(message2.getMessageStatus());
        }
        if (updateMessageParam.LIZJ) {
            message.setContent(message2.getContent());
        }
        if (updateMessageParam.LIZLLL) {
            message.setLocalExtStr(message2.getLocalExtStr());
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void K1(final List<Long> list, String str, final IRequestListener<List<Message>> iRequestListener) {
        logi("MessageUtils getMessageByServerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMessageByServerId_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iU
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                return messageUtils.getIMMsgDaoDelegate().getMsgByServerIdList(list);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ef
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                messageUtils.getClass();
                if (iRequestListener2 != null) {
                    if (obj != null) {
                        iRequestListener2.onSuccess(obj);
                    } else {
                        iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -9999)));
                    }
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams(strRelease, DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void LLLIILIL(final Message message, final boolean z, final boolean z2) {
        if (MsgExtKt.LIZIZ(message)) {
            x3(message, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(message.toSimpleString());
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iH
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                Message message2 = message;
                boolean z3 = z2;
                if (messageUtils.getIMMsgDaoDelegate().m0(message2.getConversationId(), message2.getUuid(), message2.getLocalExt())) {
                    if (messageUtils.getSearchUtils().j3() && z3) {
                        messageUtils.getFTSSearchMsgBizDaoDelegate().insertOrUpdate(message2);
                    }
                    return message2;
                }
                return null;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14es
            public final /* synthetic */ IRequestListener c = null;

            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                boolean z3 = z;
                IRequestListener iRequestListener = this.c;
                messageUtils.getClass();
                if (obj != null) {
                    if (z3) {
                        messageUtils.getObserverUtils().onUpdateMessage(Collections.singletonList(obj), -1);
                    }
                    if (iRequestListener != null) {
                        iRequestListener.onSuccess(obj);
                        return;
                    }
                    return;
                }
                if (iRequestListener == null) {
                    return;
                }
                iRequestListener.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateLocalExt", DbType.MSG, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void X(final String str, final List<Long> list, final IRequestListener<List<Message>> iRequestListener) {
        logi("MessageUtils getMessageByServerId");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iV
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                return messageUtils.getIMMsgDaoDelegate().LLLILZJ(str, list);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14eg
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                messageUtils.getClass();
                if (iRequestListener2 != null) {
                    if (obj != null) {
                        iRequestListener2.onSuccess(obj);
                    } else {
                        iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -9999)));
                    }
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_getMessageByServerId", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void Y2(final String str, final String str2, final IRequestListener<Message> iRequestListener) {
        logi("MessageUtils getMessage");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iP
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                return messageUtils.getIMMsgDaoDelegate().LLLII(str, str2);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14eh
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                messageUtils.getClass();
                if (obj != null) {
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(obj);
                    }
                } else {
                    if (iRequestListener2 == null) {
                        return;
                    }
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_getMessage", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    public final boolean p3(Message message, Long l, Long l2) {
        if (l2.longValue() != getUid() && !message.isIndexLocal() && l.longValue() >= message.getIndex()) {
            MessageUtils messageUtils = getMessageUtils();
            String strValueOf = String.valueOf(l2);
            messageUtils.getClass();
            if (!s3(message, strValueOf)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void queryMessage(final String str, String str2, final IRequestListener<Message> iRequestListener) {
        logi("MessageUtils queryMessage");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iQ
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                return messageUtils.getIMMsgDaoDelegate().T2(str);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ed
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                messageUtils.getClass();
                if (obj != null) {
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(obj);
                    }
                } else {
                    if (iRequestListener2 == null) {
                        return;
                    }
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -9999)));
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_queryMessage", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void queryMessageByIndex(final String str, final Long l, final IRequestListener<Message> iRequestListener) {
        logi("MessageUtils queryMessage");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iL
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                return messageUtils.getIMMsgDaoDelegate().getTargetMsgByIndex(str, l.longValue());
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ee
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                messageUtils.getClass();
                if (obj != null) {
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(obj);
                    }
                } else {
                    if (iRequestListener2 == null) {
                        return;
                    }
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -9999)));
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_queryMessageByIndex", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void updateLocalExt(final Message message, final boolean z, final IRequestListener<Message> iRequestListener) {
        if (MsgExtKt.LIZIZ(message)) {
            x3(message, iRequestListener);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(message.toSimpleString());
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iJ
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                Message message2 = message;
                if (!messageUtils.getIMMsgDaoDelegate().m0(message2.getConversationId(), message2.getUuid(), message2.getLocalExt())) {
                    return null;
                }
                return message2;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14er
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                boolean z2 = z;
                IRequestListener iRequestListener2 = iRequestListener;
                messageUtils.getClass();
                if (obj != null) {
                    if (z2) {
                        messageUtils.getObserverUtils().onUpdateMessage(Collections.singletonList(obj), -1);
                    }
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(obj);
                        return;
                    }
                    return;
                }
                if (iRequestListener2 == null) {
                    return;
                }
                iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateLocalExt", DbType.MSG, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void updateMessageLocalExtOnly(final String str, final Map<String, String> map, final IRequestListener<Message> iRequestListener) {
        logi("MessageUtils  updateMessageLocalExtOnly");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iN
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                String str2 = str;
                if (messageUtils.getIMMsgDaoDelegate().updateMessageLocalExt(str2, map)) {
                    return messageUtils.getIMMsgDaoDelegate().T2(str2);
                }
                return null;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14eq
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                if (obj != null) {
                    messageUtils.getObserverUtils().onUpdateMessage(Collections.singletonList(obj), -1);
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(obj);
                        return;
                    }
                    return;
                }
                if (iRequestListener2 != null) {
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                } else {
                    messageUtils.getClass();
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateMessageLocalExtOnly", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void N1(final Message message, final IRequestListener<Message> iRequestListener, final UpdateMessageParam updateMessageParam) {
        if (getIMClient().getOptions().autoMergeAttachment) {
            getAttachmentUtils().h3(message);
        }
        if (message == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMessage ");
        sb.append(message.toSimpleString());
        logi(StringBuilderCache.release(sb));
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iS
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.g3(message, updateMessageParam);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14iT
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                this.a.i3((Pair) obj, iRequestListener, message);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_addMessage2", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    public final void h3(final IRequestListener iRequestListener, final Message message, final Runnable runnable) {
        if (getIMClient().getOptions().autoMergeAttachment) {
            getAttachmentUtils().h3(message);
        }
        if (message == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMessageInner ");
        sb.append(message.toSimpleString());
        logi(StringBuilderCache.release(sb));
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gY
            /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0095  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    r11 = this;
                    com.bytedance.im.core.internal.utils.MessageUtils r6 = r11.a
                    java.lang.Runnable r0 = r2
                    com.bytedance.im.core.model.Message r7 = r3
                    if (r0 == 0) goto Le
                    r6.getClass()
                    r0.run()
                Le:
                    X.14iY r0 = r6.getIMMsgDaoDelegate()
                    boolean r10 = r0.updateMessage(r7)
                    com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate r1 = r6.getIMConversationDaoReadDelegate()
                    java.lang.String r0 = r7.getConversationId()
                    r7.getConversationType()
                    com.bytedance.im.core.model.Conversation r5 = r1.k3(r0)
                    if (r5 == 0) goto Lae
                    com.bytedance.im.core.model.Message r1 = r5.getLastMessage()
                    boolean r0 = r7.isDeleted()
                    r4 = 1
                    if (r0 != 0) goto Lc2
                    if (r1 == 0) goto Lbe
                    long r8 = r1.getOrderIndex()
                L38:
                    long r1 = r7.getOrderIndex()
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    if (r0 >= 0) goto Lc2
                    r0 = r7
                L41:
                    r5.setLastMessage(r0)
                    com.bytedance.im.core.mi.IMSdkContext r0 = r6.imSdkContext
                    com.bytedance.im.core.internal.utils.ConversationExtUtilKt.LJIIZILJ(r5, r0)
                    X.14jt r0 = r6.getIMConversationDaoDelegate()
                    long r0 = r0.computeUnreadCount(r5)
                    r5.setUnreadCount(r0)
                    com.bytedance.im.core.internal.utils.CommonUtil r0 = r6.getCommonUtil()
                    boolean r0 = r0.h3()
                    if (r0 == 0) goto L6f
                    com.bytedance.im.core.model.ConversationListModel r2 = r6.getConversationListModel()
                    com.bytedance.im.core.mi.IMSdkContext r0 = r6.imSdkContext
                    boolean r0 = com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB.LIZ(r0)
                    r1 = r0 ^ 1
                    java.lang.String r0 = "addMessage"
                    r2.m3(r5, r0, r1)
                L6f:
                    long r2 = r5.getUpdatedTime()
                    long r0 = r7.getCreatedAt()
                    long r0 = java.lang.Math.max(r2, r0)
                    r5.setUpdatedTime(r0)
                    long r2 = r5.getLastMessageIndex()
                    long r0 = r7.getIndex()
                    long r0 = java.lang.Math.max(r2, r0)
                    r5.setLastMessageIndex(r0)
                    com.bytedance.im.core.mi.IMSdkContext r0 = r6.imSdkContext
                    boolean r0 = com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB.LIZ(r0)
                    if (r0 == 0) goto Lb6
                    com.bytedance.im.core.model.DbUpdateConversationParam$Builder r0 = new com.bytedance.im.core.model.DbUpdateConversationParam$Builder
                    r0.<init>()
                    r0.LIZIZ()
                    r0.LJIILL = r4
                    r0.LJIILJJIL = r4
                    r0.LIZLLL = r4
                    com.bytedance.im.core.model.DbUpdateConversationParam r1 = r0.LIZ()
                    X.14jt r0 = r6.getIMConversationDaoDelegate()
                    r0.LJJIJIL(r5, r1)
                Lae:
                    if (r10 == 0) goto Lc8
                    android.util.Pair r0 = new android.util.Pair
                    r0.<init>(r5, r7)
                    return r0
                Lb6:
                    X.14jt r0 = r6.getIMConversationDaoDelegate()
                    r0.updateConversation(r5)
                    goto Lae
                Lbe:
                    r8 = -9223372036854775808
                    goto L38
                Lc2:
                    com.bytedance.im.core.model.Message r0 = r5.getLastMessage()
                    goto L41
                Lc8:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20370714gY.LJLJLLL():java.lang.Object");
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ga
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                Message message2 = message;
                Pair pair = (Pair) obj;
                messageUtils.getClass();
                int i = -3001;
                if (pair != null) {
                    if (pair.first != null) {
                        ConversationListModel conversationListModel = messageUtils.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation((Conversation) pair.first);
                        builder.withOldReason(2);
                        builder.LIZ.LIZJ = !messageUtils.getCommonUtil().h3();
                        builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                        builder.from("addMessage");
                        conversationListModel.k1(builder.build());
                    }
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(message2);
                    }
                } else {
                    message2.setMsgStatus(3);
                    if (iRequestListener2 != null) {
                        iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                    }
                }
                ObserverUtils observerUtils = messageUtils.getObserverUtils();
                if (pair != null) {
                    i = IMEnum.StatusCode.OK;
                }
                observerUtils.getClass();
                if (message2 != null && !TextUtils.isEmpty(message2.getConversationId())) {
                    observerUtils.j3(message2.getConversationId(), new ObserverUtils.AnonymousClass16(observerUtils, i, message2));
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_addMessageInner", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i3(Pair<Message, Conversation> pair, IRequestListener<Message> iRequestListener, Message message) {
        Object obj;
        int i = -3001;
        if (pair != null) {
            if (pair.second != null) {
                ConversationListModel conversationListModel = getConversationListModel();
                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                builder.withConversation((Conversation) pair.second);
                builder.withOldReason(2);
                builder.LIZ.LIZJ = !getCommonUtil().h3();
                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                builder.from("addMessage");
                conversationListModel.k1(builder.build());
            }
            if (iRequestListener != 0 && (obj = pair.first) != null) {
                iRequestListener.onSuccess(obj);
            }
        } else {
            message.setMsgStatus(3);
            if (iRequestListener != 0) {
                iRequestListener.onFailure(IMError.LIZ(RequestItem.g3(this.imSdkContext, -3001)));
            }
        }
        ObserverUtils observerUtils = getObserverUtils();
        if (pair != null) {
            i = IMEnum.StatusCode.OK;
        }
        observerUtils.getClass();
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            observerUtils.j3(message.getConversationId(), new ObserverUtils.AnonymousClass16(observerUtils, i, message));
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void r2(final IRequestListener iRequestListener, final List list, final boolean z) {
        if (list.size() <= 0) {
            if (iRequestListener != null) {
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZJ = "messageList is null";
                iRequestListener.onFailure(iMError);
                return;
            }
            return;
        }
        String conversationId = ((Message) list.get(0)).getConversationId();
        if (TextUtils.isEmpty(conversationId)) {
            if (iRequestListener != null) {
                IMError iMError2 = IMError.LIZIZ().LIZ;
                iMError2.LIZJ = "cannot find conversationID";
                iRequestListener.onFailure(iMError2);
                return;
            }
            return;
        }
        final Conversation conversation = getConversationListModel().getConversation(conversationId);
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14hH
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z2;
                boolean z3;
                MessageUtils messageUtils = this.a;
                Conversation conversation2 = conversation;
                List<Message> list2 = list;
                boolean z4 = z;
                messageUtils.getClass();
                String conversationId2 = ((Message) list2.get(0)).getConversationId();
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (true) {
                    z2 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Message message = (Message) it.next();
                    arrayList.add(message.getUuid());
                    if (ImSupportThreadSettings.LIZ(messageUtils.imSdkContext) && message.isThreadRoot()) {
                        messageUtils.getCommandMessageHandler().j3(message.getThreadId(), true);
                    }
                }
                boolean zLLLZLL = messageUtils.getIMMsgDaoDelegate().LLLZLL(conversationId2, arrayList);
                if (zLLLZLL && conversation2 != null) {
                    if (!z4) {
                        boolean zIsStranger = conversation2.isStranger();
                        int conversationType = conversation2.getConversationType();
                        int inboxType = conversation2.getInboxType();
                        for (Message message2 : list2) {
                            new DeleteMsgHandler(messageUtils.imSdkContext, zIsStranger, null).F3(inboxType, message2.getConversationShortId(), conversationType, message2.getMsgId(), conversationId2);
                        }
                    }
                    if (conversation2.isStranger() && messageUtils.getIMMsgDaoDelegate().getLastShowMsg(conversationId2) == null) {
                        messageUtils.logi("stranger conversation message is empty, delete conversation");
                        messageUtils.getIMConversationDaoDelegate().deleteConversation(conversationId2);
                        conversation2.setLastMessage(null);
                        if (messageUtils.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
                            conversation2.setLastHintMessage(null);
                        }
                        return new Pair(Boolean.TRUE, conversation2);
                    }
                    if (conversation2.getLastMessage() != null && list2.contains(conversation2.getLastMessage())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!messageUtils.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() || !conversation2.isLastHintMessageUpdated() || conversation2.getLastHintMessage() == null || !list2.contains(conversation2.getLastHintMessage())) {
                        z2 = false;
                    }
                    if (z3 || z2) {
                        long orderTimestamp = conversation2.getOrderTimestamp();
                        if (z3) {
                            boolean zIsEnableMessageNotFloatAndNotHint = messageUtils.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint();
                            boolean zF2 = messageUtils.getAspectWrapper().f2(conversation2.getLastMessage(), "MessageUtils.realBatchDelete");
                            if (zIsEnableMessageNotFloatAndNotHint && zF2) {
                                long orderTimestamp2 = conversation2.getOrderTimestamp();
                                long lastMessageCreateTime = conversation2.getLastMessageCreateTime();
                                if (orderTimestamp2 < lastMessageCreateTime) {
                                    conversation2.setOrderTimestamp(lastMessageCreateTime);
                                    ConversationExtUtilKt.LJIJI(conversation2, messageUtils.imSdkContext, lastMessageCreateTime);
                                    orderTimestamp = conversation2.getOrderTimestamp();
                                }
                            }
                        }
                        IMConversationDaoReadDelegate iMConversationDaoReadDelegate = messageUtils.getIMConversationDaoReadDelegate();
                        conversation2.getConversationType();
                        Conversation conversation3 = iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(conversationId2);
                        if (conversation3 != null) {
                            conversation3.setOrderTimestamp(orderTimestamp);
                            if (z2) {
                                if (conversation3.isLastHintMessageUpdated() && TextUtils.equals(conversation2.getLastHintMessageUuid(), conversation3.getLastHintMessageUuid())) {
                                    conversation3.setLastHintMessage(messageUtils.getIMMsgDaoDelegate().getLastHintMessage(conversationId2));
                                }
                                messageUtils.getIMConversationDaoDelegate().updateConversationLastHintMsgUuid(conversation3.getConversationId(), conversation3.getLastHintMessageUuid());
                            }
                        }
                        return new Pair(Boolean.TRUE, conversation3);
                    }
                }
                return new Pair(Boolean.valueOf(zLLLZLL), null);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14g2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                Pair pair = (Pair) obj;
                messageUtils.getClass();
                if (pair != null) {
                    boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
                    Conversation conversation2 = (Conversation) pair.second;
                    if (zBooleanValue) {
                        if (conversation2 != null) {
                            if (conversation2.isStranger() && conversation2.getLastMessage() == null) {
                                messageUtils.getConversationListModel().r3(conversation2, false);
                            } else {
                                ConversationListModel conversationListModel = messageUtils.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withConversation(conversation2);
                                builder.LIZ.LIZJ = true;
                                builder.withOldReason(2);
                                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_DELETE);
                                builder.from("batchDeleteMessage");
                                conversationListModel.k1(builder.build());
                            }
                        }
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    if (iRequestListener2 == null) {
                        return;
                    }
                    IMError iMError3 = IMError.LIZIZ().LIZ;
                    iMError3.LIZJ = "op failure";
                    iRequestListener2.onFailure(iMError3);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_batchDeleteMessage", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            getObserverUtils().onDelMessage((Message) it.next());
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void sendCommonUserAction(UserActionType userActionType, String str, Map<String, String> map, IRequestListener<SendUserActionResponseBody> iRequestListener) {
        getIMHandlerCenter().sendCommonUserAction(userActionType, str, map, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void LLLLZLLLI(Message message, boolean z, ActionType actionType, IRequestListener<Long> iRequestListener) {
        if (!getIMClient().getBridge().canSeeTopMsg(message.getConversationId())) {
            logi("not hit exp");
        } else {
            getIMHandlerCenter().markMessage(message.getConversationId(), message.getConversationShortId(), message.getConversationType(), message.getMsgId(), z, actionType, System.currentTimeMillis(), iRequestListener);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void d1(final Message message, final Runnable runnable, final IRequestListener<Message> iRequestListener, final UpdateMessageParam updateMessageParam) {
        if (getIMClient().getOptions().autoMergeAttachment) {
            getAttachmentUtils().h3(message);
        }
        if (message == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMessage ");
        sb.append(message.toSimpleString());
        logi(StringBuilderCache.release(sb));
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iK
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MessageUtils messageUtils = this.a;
                Runnable runnable2 = runnable;
                Message message2 = message;
                UpdateMessageParam updateMessageParam2 = updateMessageParam;
                if (runnable2 != null) {
                    messageUtils.getClass();
                    runnable2.run();
                }
                return messageUtils.g3(message2, updateMessageParam2);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14iR
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                this.a.i3((Pair) obj, iRequestListener, message);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_addMessage2", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.utils.IMessageUtils
    public final void p2(final Message message, final boolean z, final IRequestListener<Message> iRequestListener, final UpdateMessageParam updateMessageParam) {
        final String stackTraceString;
        if (MsgExtKt.LIZIZ(message)) {
            x3(message, iRequestListener);
            return;
        }
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        if (getDebugConfigUtils().isDebug()) {
            stackTraceString = Log.getStackTraceString(new Exception("updateMessageInner2 调用链"));
        } else {
            stackTraceString = null;
        }
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iG
            /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    r13 = this;
                    com.bytedance.im.core.internal.utils.MessageUtils r2 = r13.a
                    com.bytedance.im.core.model.Message r5 = r2
                    boolean r3 = r3
                    com.bytedance.im.core.model.UpdateMessageParam r6 = r4
                    r2.getClass()
                    java.lang.String r1 = r5.getConversationId()
                    java.lang.String r0 = r5.getUuid()
                    com.bytedance.im.core.model.Message r12 = r2.k3(r1, r0)
                    r11 = 0
                    if (r12 == 0) goto Ld6
                    boolean r0 = r6.LJI
                    if (r0 == 0) goto Ld6
                    long r9 = r12.getVersion()
                    long r7 = r5.getVersion()
                    int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                    if (r0 <= 0) goto Ld6
                    java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MessageUtils.updateMessageInner: "
                    r4.append(r0)
                    java.lang.String r0 = r5.getUuid()
                    r4.append(r0)
                    java.lang.String r0 = " ignore, version="
                    r4.append(r0)
                    long r0 = r5.getVersion()
                    r4.append(r0)
                    java.lang.String r0 = ", dbVersion="
                    r4.append(r0)
                    long r0 = r12.getVersion()
                    r4.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
                    r2.loge(r0)
                    r8 = 0
                L5a:
                    r7 = 0
                    if (r8 == 0) goto Ld4
                    if (r12 == 0) goto L74
                    java.util.Map r0 = r12.getExt()
                    r5.setExt(r0)
                    int r0 = r12.getSvrStatus()
                    r5.setSvrStatus(r0)
                    int r0 = r12.getDeleted()
                    r5.setDeleted(r0)
                L74:
                    if (r3 == 0) goto L87
                    com.bytedance.im.core.search.SearchUtils r0 = r2.getSearchUtils()
                    boolean r0 = r0.j3()
                    if (r0 == 0) goto L87
                    X.14n8 r0 = r2.getFTSSearchMsgBizDaoDelegate()
                    r0.insertOrUpdate(r5)
                L87:
                    com.bytedance.im.core.model.ConversationListModel r1 = r2.getConversationListModel()
                    java.lang.String r0 = r5.getConversationId()
                    com.bytedance.im.core.model.Conversation r4 = r1.getConversation(r0)
                    if (r4 == 0) goto Ld4
                    com.bytedance.im.core.model.Message r2 = r4.getLastMessage()
                    if (r2 == 0) goto Ld2
                    java.lang.String r1 = r5.getUuid()
                    java.lang.String r0 = r2.getUuid()
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto Ld2
                    r3 = 1
                    com.bytedance.im.core.internal.utils.MessageUtils.w3(r2, r5, r6)
                Lad:
                    com.bytedance.im.core.model.Message r2 = r4.getLastHintMessage()
                    if (r2 == 0) goto Lc5
                    java.lang.String r1 = r5.getUuid()
                    java.lang.String r0 = r2.getUuid()
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto Lc5
                    r11 = 1
                    com.bytedance.im.core.internal.utils.MessageUtils.w3(r2, r5, r6)
                Lc5:
                    if (r3 != 0) goto Lc9
                    if (r11 == 0) goto Ld4
                Lc9:
                    android.util.Pair r0 = new android.util.Pair
                    if (r8 != 0) goto Lce
                    r5 = r7
                Lce:
                    r0.<init>(r5, r4)
                    return r0
                Ld2:
                    r3 = 0
                    goto Lad
                Ld4:
                    r4 = r7
                    goto Lc9
                Ld6:
                    X.14iY r1 = r2.getIMMsgDaoDelegate()
                    com.bytedance.im.core.model.DbUpdateMessageParam r0 = com.bytedance.im.core.model.DbUpdateMessageParam.LIZ(r6)
                    boolean r8 = r1.LJJIZ(r5, r0)
                    goto L5a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20381314iG.LJLJLLL():java.lang.Object");
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14f3
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageUtils messageUtils = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                String str = stackTraceString;
                UpdateMessageParam updateMessageParam2 = updateMessageParam;
                Pair pair = (Pair) obj;
                messageUtils.getClass();
                Object obj2 = pair.first;
                if (obj2 != null) {
                    messageUtils.imSdkContext.LJII().monitorMainThreadOp("MessageUtils_updateMessage2", str);
                    if (updateMessageParam2.LJII) {
                        messageUtils.getObserverUtils().onUpdateMessage(Collections.singletonList(obj2), -1);
                    }
                    if (iRequestListener2 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        iRequestListener2.onSuccess(obj2);
                        IHostUtils iHostUtilsLJII = messageUtils.imSdkContext.LJII();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("listener=");
                        sb.append(iRequestListener2);
                        sb.append(" cost=");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        iHostUtilsLJII.monitorMainThreadOp("MessageUtils_updateMessage2", StringBuilderCache.release(sb));
                    }
                } else if (iRequestListener2 != null) {
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(messageUtils.imSdkContext, -3001)));
                }
                messageUtils.v3((Conversation) pair.second);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageUtils_updateMessage2", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }
}
