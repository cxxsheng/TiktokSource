package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20423614p5;
import X.InterfaceC20423914p8;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.customer_box.handler.CSBBoxNotifyHandler;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.exp.ImSdkGetConvMemberListLimitSettings;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.ext.SendMsgWithoutSaveHandler;
import com.bytedance.im.core.ext.SimpleMessageModel;
import com.bytedance.im.core.internal.link.handler.GetSubConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.link.handler.bean.FixHasMoreParams;
import com.bytedance.im.core.internal.link.handler.business.GetBlockListHandler;
import com.bytedance.im.core.internal.link.handler.business.GetBlockStateHandler;
import com.bytedance.im.core.internal.link.handler.business.SendOfflineHandler;
import com.bytedance.im.core.internal.link.handler.business.SendOnlineHandler;
import com.bytedance.im.core.internal.link.handler.business.SetBlockStateHandler;
import com.bytedance.im.core.internal.link.handler.business.UserInfoHandler;
import com.bytedance.im.core.internal.link.handler.conversation.BatchDeleteConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler;
import com.bytedance.im.core.internal.link.handler.conversation.CreateConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.DissolveConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationParticipantsMinIndexHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationParticipantsReadIndexHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetFavoriteConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetGroupConversationListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetGroupSettingInfoHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetTopConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.LeaveConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler;
import com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler.AnonymousClass2;
import com.bytedance.im.core.internal.link.handler.conversation.SetConversationCoreHandler;
import com.bytedance.im.core.internal.link.handler.conversation.SetConversationSettingHandler;
import com.bytedance.im.core.internal.link.handler.conversation.SilentConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.UpdateGroupHandler;
import com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationBoxSettingExtHandler;
import com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationCoreExtHandler;
import com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationSettingExtHandler;
import com.bytedance.im.core.internal.link.handler.conversation.UpsertStrangerBoxSettingExtHandler;
import com.bytedance.im.core.internal.link.handler.conversation.bot.ConversationAddBotHandler;
import com.bytedance.im.core.internal.link.handler.conversation.bot.ConversationRemoveBotHandler;
import com.bytedance.im.core.internal.link.handler.conversation.bot.ConversationUpdateAiDoubleUpdatePermissionHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.AddMemberHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.BatchGetConversationMemberListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.BatchUpdateMemberHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.GetConvMemberListResult;
import com.bytedance.im.core.internal.link.handler.conversation.member.GetConversationMemberListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.RemoveMemberHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.SilentMemberHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.UpdateMemberHandler;
import com.bytedance.im.core.internal.link.handler.msg.CheckConversationStartIndexHandler;
import com.bytedance.im.core.internal.link.handler.msg.DeleteMsgHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetMessageByIdHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetMessageListByIdHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetSpecifiedMsgListHandler;
import com.bytedance.im.core.internal.link.handler.msg.LoadHistoryMsgHandler;
import com.bytedance.im.core.internal.link.handler.msg.LoadNewerMsgHandler;
import com.bytedance.im.core.internal.link.handler.msg.MarkMessageHandler;
import com.bytedance.im.core.internal.link.handler.msg.ModifyMessageHandler;
import com.bytedance.im.core.internal.link.handler.msg.ModifyMsgPropertyHander;
import com.bytedance.im.core.internal.link.handler.msg.PullMarkMessageHandler;
import com.bytedance.im.core.internal.link.handler.msg.RecallMsgHandler;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandler;
import com.bytedance.im.core.internal.link.handler.notify.NewP2PMsgNotifyHandler;
import com.bytedance.im.core.internal.link.handler.notify.StrangerNewMsgNotifyHandler;
import com.bytedance.im.core.internal.link.handler.sendmsg.SendActionHandler;
import com.bytedance.im.core.internal.link.handler.sendmsg.SendActionMsgHandler;
import com.bytedance.im.core.internal.link.handler.sendmsg.SendMsgHandler;
import com.bytedance.im.core.internal.link.handler.sendmsg.SendUserActionHandler;
import com.bytedance.im.core.internal.mi.RetryMessageCenter;
import com.bytedance.im.core.internal.mi.RetryMessageCenter$mHandler$2$1;
import com.bytedance.im.core.internal.queue.IMRequestQueueManager;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.ConversationStartIndexUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.ModelConvertUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.BlockListInfo;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.CreateConversationBean;
import com.bytedance.im.core.model.CreateConversationMemberBean;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.model.GroupMemberHelper;
import com.bytedance.im.core.model.GroupMemberHelper$wrapListener$1;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.MarkMessageListModel;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.model.SilentMemberInfo;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.UserAction;
import com.bytedance.im.core.model.UserInfo;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.BatchUpdateConversationParticipantRequestBody;
import com.bytedance.im.core.proto.BatchUpdateConversationParticipantResponseBody;
import com.bytedance.im.core.proto.BlockConversationRequestBody;
import com.bytedance.im.core.proto.BlockMembersRequestBody;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.CheckInBlockListRequestBody;
import com.bytedance.im.core.proto.ClientACKRequestBody;
import com.bytedance.im.core.proto.ConversationAddBotsRequestBody;
import com.bytedance.im.core.proto.ConversationMessageListType;
import com.bytedance.im.core.proto.ConversationRemoveBotsRequestBody;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.im.core.proto.ConversationUpdateBotRequestBody;
import com.bytedance.im.core.proto.ConversationsPerUserByFavoriteV2RequestBody;
import com.bytedance.im.core.proto.ConversationsPerUserByTopV2RequestBody;
import com.bytedance.im.core.proto.CreateSubConversationRequestBody;
import com.bytedance.im.core.proto.GetBlockListRequestBody;
import com.bytedance.im.core.proto.GetConversationMemberListRequestBody;
import com.bytedance.im.core.proto.GetConversationParticipantsMinIndexV3RequestBody;
import com.bytedance.im.core.proto.GetConversationParticipantsReadIndexV3RequestBody;
import com.bytedance.im.core.proto.GetConversationSpecifiedMessageListRequestBody;
import com.bytedance.im.core.proto.GetGroupManagerInfoRequestBody;
import com.bytedance.im.core.proto.GetMessagesByIdListRequestBody;
import com.bytedance.im.core.proto.GetSubConversationListRequestBody;
import com.bytedance.im.core.proto.GetSubConversationListRequestParam;
import com.bytedance.im.core.proto.GetUserConversationListRequestBody;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MarkMessageRequestBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.MessagesInConversationRequestBody;
import com.bytedance.im.core.proto.ModifyMessageExtRequestBody;
import com.bytedance.im.core.proto.NetworkType;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.ParticipantMinIndex;
import com.bytedance.im.core.proto.ParticipantReadIndex;
import com.bytedance.im.core.proto.ParticipantWithProperty;
import com.bytedance.im.core.proto.ProfileGetInfoRequestBody;
import com.bytedance.im.core.proto.PullMarkMessageRequestBody;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.proto.ReferencedMessageInfo;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.SendMessageRequestBody;
import com.bytedance.im.core.proto.SendMessageStatus;
import com.bytedance.im.core.proto.SendUserActionRequestBody;
import com.bytedance.im.core.proto.SendUserActionResponseBody;
import com.bytedance.im.core.proto.SetBlocklistRequestBody;
import com.bytedance.im.core.proto.SetConversationCoreInfoRequestBody;
import com.bytedance.im.core.proto.SetConversationSettingInfoRequestBody;
import com.bytedance.im.core.proto.SortType;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.im.core.proto.SyncScene;
import com.bytedance.im.core.proto.ThreadSubscribeStatus;
import com.bytedance.im.core.proto.UnReadCountReportRequestBody;
import com.bytedance.im.core.proto.UpdateGroupRequestBody;
import com.bytedance.im.core.proto.UpdateThreadSubscribeStatusRequestBody;
import com.bytedance.im.core.proto.UpsertConversationSettingExtInfoRequestBody;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.stranger.handler.StrangerMarkReadHandler;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class IMHandlerCenter extends MultiInstanceBaseObject implements IHandle, IIMHandlerCenter {
    public IImHandler mHandler;
    public boolean mIsWsOnline;

    @Override // com.bytedance.im.core.utils.IHandle
    public void handleMsg(Message message) {
    }

    public void notifyOnline() {
        this.mIsWsOnline = true;
    }

    public boolean isWsOnline() {
        return this.mIsWsOnline;
    }

    public void notifyOffline() {
        this.mIsWsOnline = false;
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void sendOffline() {
        new SendOfflineHandler(this.imSdkContext).getIMHandlerCenter().notifyOffline();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void retryInitIM() {
        int[] iArrC1 = getCommonUtil().c1();
        if (iArrC1 == null) {
            return;
        }
        for (int i : iArrC1) {
            if (useOldMixChain()) {
                new IMInitHandler(this.imSdkContext, i).H3(true);
            } else {
                new IMInitHandlerV2(this.imSdkContext, i).M3(true, IMEnum.LoginSdkSource.INTERNAL);
            }
        }
    }

    public static /* synthetic */ Object lambda$handleResponse$1(Runnable runnable) {
        runnable.run();
        return null;
    }

    public static /* synthetic */ Object lambda$handleResponse$2(Runnable runnable) {
        runnable.run();
        return null;
    }

    public void deleteMsg(com.bytedance.im.core.model.Message message) {
        deleteMsg(message, false, null);
    }

    public void postRunnable(Runnable runnable) {
        this.mHandler.post(runnable);
    }

    public void deleteConversation(String str) {
        deleteConversation(str, false, null);
    }

    public void markConversationTotalThreadImportantRead(final String str) {
        getConversationListModel().LLJJL(str, false, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.IMHandlerCenter.2
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                if (conversation2 != null && conversation2.isStranger()) {
                    new StrangerMarkReadHandler(IMHandlerCenter.this.imSdkContext).F3(str);
                    return;
                }
                final MarkConversationReadHandler markConversationReadHandler = new MarkConversationReadHandler(IMHandlerCenter.this.imSdkContext);
                final String str2 = str;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                if (ThreadUtils.LIZIZ()) {
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14is
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            return markConversationReadHandler.J3(str2);
                        }
                    };
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ih
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            MarkConversationReadHandler markConversationReadHandler2 = markConversationReadHandler;
                            Conversation conversation3 = (Conversation) obj;
                            if (conversation3 == null) {
                                markConversationReadHandler2.getClass();
                            } else {
                                markConversationReadHandler2.getIMConversationDaoReadDelegate().l3(markConversationReadHandler2.d, markConversationReadHandler2.new AnonymousClass2(conversation3));
                            }
                        }
                    };
                    DbTaskParams dbTaskParams = new DbTaskParams("markConversationTotalThreadImportantRead", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                    dbTaskParams.LJFF = iTaskCallback;
                    markConversationReadHandler.executeDB(dbTaskParams);
                    return;
                }
                final Conversation conversationJ3 = markConversationReadHandler.J3(str2);
                markConversationReadHandler.getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14ig
                    @Override // java.lang.Runnable
                    public final void run() {
                        MarkConversationReadHandler markConversationReadHandler2 = markConversationReadHandler;
                        Conversation conversation3 = conversationJ3;
                        if (conversation3 == null) {
                            markConversationReadHandler2.getClass();
                        } else {
                            markConversationReadHandler2.getIMConversationDaoReadDelegate().l3(markConversationReadHandler2.d, markConversationReadHandler2.new AnonymousClass2(conversation3));
                        }
                    }
                });
            }
        });
    }

    public void recallMsg(com.bytedance.im.core.model.Message message) {
        new RecallMsgHandler(this.imSdkContext).G3(message);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void runInMainThread(Runnable runnable) {
        if (ThreadUtils.LIZIZ()) {
            runnable.run();
        } else {
            postRunnable(runnable);
        }
    }

    public void tryFixConversationHasNoMoreIfNeeded(String str) {
        new CheckConversationStartIndexHandler(this.imSdkContext).F3(str);
    }

    public long loadMember(String str) {
        return new LoadMemberHandler(this.imSdkContext).G3(str);
    }

    public void markConversationRead(final String str) {
        getConversationListModel().LLJJL(str, false, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.IMHandlerCenter.1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                if (conversation2 != null && conversation2.isStranger()) {
                    new StrangerMarkReadHandler(IMHandlerCenter.this.imSdkContext).F3(str);
                } else {
                    new MarkConversationReadHandler(IMHandlerCenter.this.imSdkContext).I3(str, true);
                }
            }
        });
    }

    public IMHandlerCenter(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.mHandler = getHostUtils().getHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this, true);
        IMRequestQueueManager iMRequestQueueManager = getIMRequestQueueManager();
        IImHandler iImHandler = this.mHandler;
        Iterator it = ((ArrayList) iMRequestQueueManager.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC20423914p8) it.next()).LIZ().H1(iImHandler);
        }
    }

    public long leaveConversation(String str) {
        return new LeaveConversationHandler(this.imSdkContext).G3(str, true);
    }

    public void fetchAllOpenConversations(int i) {
        GetOpenConversationListHandler getOpenConversationListHandler = new GetOpenConversationListHandler(this.imSdkContext, i);
        getOpenConversationListHandler.logi("GetOpenConversationListHandler", "pullAllOpenConversations");
        if (SPUtils.R3(getOpenConversationListHandler.h, getOpenConversationListHandler.imSdkContext).t(getOpenConversationListHandler.g) == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("never init inbox ");
            sb.append(getOpenConversationListHandler.g);
            sb.append(" no need pull open convs");
            getOpenConversationListHandler.loge("GetOpenConversationListHandler", StringBuilderCache.release(sb));
            return;
        }
        getOpenConversationListHandler.e = 0;
        getOpenConversationListHandler.d = 0L;
        getOpenConversationListHandler.F3(0L);
    }

    public void initImThread(int i) {
        IMThreadInitHandler iMThreadInitHandler = new IMThreadInitHandler(this.imSdkContext, i);
        if (ImSupportThreadSettings.LIZ(iMThreadInitHandler.imSdkContext)) {
            iMThreadInitHandler.logi("IMThreadInitHandler", "init");
            if (!iMThreadInitHandler.e) {
                synchronized (IMThreadInitHandler.class) {
                    if (!iMThreadInitHandler.e) {
                        iMThreadInitHandler.e = true;
                        iMThreadInitHandler.I3();
                        return;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init is initializing, return, inboxType=");
            sb.append(iMThreadInitHandler.d);
            iMThreadInitHandler.logi("IMThreadInitHandler", StringBuilderCache.release(sb));
        }
    }

    public void loadNewerMessage(final String str) {
        final LoadNewerMsgHandler loadNewerMsgHandler = new LoadNewerMsgHandler(this.imSdkContext);
        final Conversation conversation = loadNewerMsgHandler.getConversationListModel().getConversation(str);
        if (conversation != null && !conversation.isLocal()) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14fQ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    LoadNewerMsgHandler loadNewerMsgHandler2 = loadNewerMsgHandler;
                    String str2 = str;
                    Conversation conversation2 = conversation;
                    long lastMsgIndex = loadNewerMsgHandler2.getIMMsgDaoDelegate().getLastMsgIndex(str2);
                    if (lastMsgIndex <= 0) {
                        return Long.valueOf(conversation2.getMinIndex());
                    }
                    return Long.valueOf(lastMsgIndex);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14fH
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    LoadNewerMsgHandler loadNewerMsgHandler2 = loadNewerMsgHandler;
                    String str2 = str;
                    Conversation conversation2 = conversation;
                    Long l = (Long) obj;
                    loadNewerMsgHandler2.getClass();
                    if (l.longValue() == -1) {
                        loadNewerMsgHandler2.getObserverUtils().o3(str2, null);
                        return;
                    }
                    long jLongValue = l.longValue();
                    loadNewerMsgHandler2.d = conversation2.getInboxType();
                    MessagesInConversationRequestBody.Builder builder = new MessagesInConversationRequestBody.Builder();
                    builder.conversation_id(conversation2.getConversationId());
                    builder.conversation_short_id(Long.valueOf(conversation2.getConversationShortId()));
                    builder.conversation_type(Integer.valueOf(conversation2.getConversationType()));
                    builder.direction(MessageDirection.NEWER);
                    builder.anchor_index(Long.valueOf(jLongValue));
                    MessagesInConversationRequestBody messagesInConversationRequestBodyBuild = builder.build();
                    RequestBody.Builder builder2 = new RequestBody.Builder();
                    builder2.messages_in_conversation_body(messagesInConversationRequestBodyBuild);
                    loadNewerMsgHandler2.B3(loadNewerMsgHandler2.d, builder2.build(), conversation2.getConversationId());
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("LoadNewerMsgHandler_pull", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            dbTaskParams.LJI = loadNewerMsgHandler.getExecutorFactory().LLLLLLLLL();
            loadNewerMsgHandler.executeDB(dbTaskParams);
            return;
        }
        loadNewerMsgHandler.getObserverUtils().o3(str, null);
    }

    public void sendOnline(IMEnum.LoginSdkSource loginSdkSource) {
        SendOnlineHandler sendOnlineHandler = new SendOnlineHandler(this.imSdkContext);
        int[] iArrC1 = sendOnlineHandler.getCommonUtil().c1();
        if (iArrC1 != null) {
            for (int i : iArrC1) {
                if (i == 2) {
                    sendOnlineHandler.getIMClient().getBusinessDepend().LIZ("initHandler", "send");
                }
                sendOnlineHandler.getIMHandlerCenter().initIM(i, loginSdkSource);
                sendOnlineHandler.getIMHandlerCenter().initImThread(i);
            }
            sendOnlineHandler.getIMHandlerCenter().notifyOnline();
        }
    }

    public void clientAckHandler(Response response) {
        NewMessageNotify newMessageNotify;
        MessageBody messageBody;
        ClientAckHandler clientAckHandler = new ClientAckHandler(this.imSdkContext);
        NetworkType networkTypeFromValue = NetworkType.UNKNOWN;
        if (clientAckHandler.getContext() != null) {
            networkTypeFromValue = NetworkType.fromValue(clientAckHandler.getHostUtils().getNetWorkType(clientAckHandler.getContext()));
        }
        ClientACKRequestBody.Builder builder = new ClientACKRequestBody.Builder();
        builder.cmd(response.cmd);
        builder.network_type(networkTypeFromValue);
        builder.start_time_stamp(response.start_time_stamp);
        builder.logid(response.log_id);
        builder.client_time_stamp(Long.valueOf(System.currentTimeMillis()));
        if (response.cmd.intValue() == IMCMD.NEW_MSG_NOTIFY.getValue() && (newMessageNotify = response.body.has_new_message_notify) != null && (messageBody = newMessageNotify.message) != null) {
            builder.server_message_id(Long.valueOf(messageBody.server_message_id.longValue()));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.client_ack_body(builder.build());
        clientAckHandler.B3(response.inbox_type.intValue(), builder2.build(), new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.14kZ] */
    public void handleResponse(final RequestItem requestItem) {
        Executor executorLLIIIZ;
        if (requestItem != null && requestItem.g != null) {
            if (requestItem.e == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("item:");
                sb.append(Log.getStackTraceString(new Exception("response is null")));
                logi(StringBuilderCache.release(sb));
            }
            TraceStruct traceStruct = requestItem.f;
            if (traceStruct != null) {
                traceStruct.LIZ(ReceiveMsgTraceConstants.LJIIJ, SystemClock.elapsedRealtimeNanos());
            }
            final IMBaseHandler iMBaseHandler = requestItem.g;
            final InterfaceC20423614p5 interfaceC20423614p5 = requestItem.A;
            if (interfaceC20423614p5 != null) {
                interfaceC20423614p5.R(SystemClock.uptimeMillis());
            }
            iMBaseHandler.h3(requestItem);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HandleResponse_");
            sb2.append(IMCMD.fromValue(iMBaseHandler.a));
            sb2.append("(");
            sb2.append(iMBaseHandler.a);
            sb2.append(")");
            final String strRelease = StringBuilderCache.release(sb2);
            final long j = requestItem.a;
            final ?? r4 = new Runnable() { // from class: X.14kZ
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$handleResponse$0(strRelease, j, interfaceC20423614p5, iMBaseHandler, requestItem);
                }
            };
            IMHandlerDBConfig iMHandlerDBConfigT3 = iMBaseHandler.t3();
            if (iMBaseHandler.u3() != null) {
                executorLLIIIZ = iMBaseHandler.u3().getExecutor(this.imSdkContext);
            } else {
                executorLLIIIZ = getExecutorFactory().LLIIIZ();
            }
            if (iMHandlerDBConfigT3 != null) {
                DbTaskParams dbTaskParams = new DbTaskParams(strRelease, iMHandlerDBConfigT3.LIZJ, iMHandlerDBConfigT3.LIZ, iMHandlerDBConfigT3.LIZIZ, new ITaskRunnable() { // from class: X.14kc
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return IMHandlerCenter.lambda$handleResponse$1(r4);
                    }
                });
                dbTaskParams.LJI = executorLLIIIZ;
                executeDB(dbTaskParams);
                return;
            }
            execute(strRelease, new ITaskRunnable() { // from class: X.14kd
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return IMHandlerCenter.lambda$handleResponse$2(r4);
                }
            }, null, executorLLIIIZ);
            return;
        }
        loge("handleResponse request invalid");
    }

    public void deleteConversation(String str, IRequestListener<String> iRequestListener) {
        deleteConversation(str, false, iRequestListener);
    }

    public void postRunnableDelay(Runnable runnable, long j) {
        this.mHandler.postDelayed(runnable, j);
    }

    public void batchDeleteConversation(List<String> list, IRequestListener<List<String>> iRequestListener) {
        new BatchDeleteConversationHandler(this.imSdkContext, iRequestListener).G3(list);
    }

    public void getConversationInfoByConversation(Conversation conversation, IRequestListener<Conversation> iRequestListener) {
        new GetConversationInfoHandler(this.imSdkContext, iRequestListener).F3(conversation);
    }

    public void getConversationInfoByConversationId(String str, IRequestListener<Conversation> iRequestListener) {
        new GetConversationInfoHandler(this.imSdkContext, iRequestListener).G3(str, false);
    }

    public long leaveConversation(String str, boolean z) {
        return new LeaveConversationHandler(this.imSdkContext).G3(str, z);
    }

    public void loadMember(String str, IRequestListener<List<Member>> iRequestListener) {
        new LoadMemberHandler(this.imSdkContext, iRequestListener).G3(str);
    }

    public void markConversationRead(final String str, final long j) {
        getConversationListModel().LLJJL(str, false, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.IMHandlerCenter.3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                if (conversation2 != null && conversation2.isStranger()) {
                    new StrangerMarkReadHandler(IMHandlerCenter.this.imSdkContext).F3(str);
                    return;
                }
                final MarkConversationReadHandler markConversationReadHandler = new MarkConversationReadHandler(IMHandlerCenter.this.imSdkContext);
                final String str2 = str;
                final long j2 = j;
                ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14it
                    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x00f4  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LJLJLLL() {
                        /*
                            r13 = this;
                            com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler r10 = r1
                            java.lang.String r9 = r2
                            long r5 = r3
                            X.14jt r0 = r10.getIMConversationDaoDelegate()
                            r2 = 0
                            com.bytedance.im.core.model.Conversation r8 = r0.getConversation(r9, r2)
                            r7 = 0
                            if (r8 == 0) goto L10b
                            long r3 = r8.getReadIndex()
                            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                            if (r0 <= 0) goto L10b
                            r10.K3(r8)
                            r8.setReadIndex(r5)
                            int r0 = r8.getBadgeCount()
                            if (r0 <= 0) goto L51
                            com.bytedance.im.core.internal.utils.SPUtils r0 = r10.getSPUtils()
                            boolean r0 = r0.isEverUseRecentLink()
                            if (r0 != 0) goto L3c
                            com.bytedance.im.core.client.IMClient r0 = r10.getIMClient()
                            com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()
                            boolean r0 = r0.useNewUnreadCount
                            if (r0 == 0) goto L51
                        L3c:
                            int r0 = r8.getBadgeCount()
                            r8.setReadBadgeCount(r0)
                            long r0 = r8.getLastMessageIndex()
                            r8.setReadIndex(r0)
                            long r0 = r8.getMaxIndexV2()
                            r8.setReadIndexV2(r0)
                        L51:
                            X.14jt r0 = r10.getIMConversationDaoDelegate()
                            long r3 = r0.computeUnreadCount(r8)
                            com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext
                            boolean r0 = r0.isPigeon()
                            if (r0 != 0) goto Lc1
                            com.bytedance.im.core.client.IMClient r0 = r10.getIMClient()
                            com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()
                            boolean r0 = r0.reportUnreadCountByInbox
                            if (r0 == 0) goto Lc4
                            r0 = 1
                            int[] r11 = new int[r0]
                            int r0 = r8.getInboxType()
                            r11[r2] = r0
                            java.util.ArrayList r2 = new java.util.ArrayList
                            r2.<init>()
                            com.bytedance.im.core.model.ConversationListModel r1 = r10.getConversationListModel()
                            monitor-enter(r1)
                            java.util.List r11 = r1.k3(r11)     // Catch: java.lang.Throwable -> Lbe
                            r0 = r11
                            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lbe
                            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lbe
                            if (r0 <= 0) goto L90
                            r1.y3(r11)     // Catch: java.lang.Throwable -> Lbe
                        L90:
                            monitor-exit(r1)
                            java.util.ArrayList r11 = (java.util.ArrayList) r11
                            java.util.Iterator r1 = r11.iterator()
                        L97:
                            boolean r0 = r1.hasNext()
                            if (r0 == 0) goto Lab
                            java.lang.Object r0 = r1.next()
                            com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
                            java.lang.String r0 = r0.getConversationId()
                            r2.add(r0)
                            goto L97
                        Lab:
                            boolean r0 = r11.isEmpty()
                            if (r0 != 0) goto Lc1
                            com.bytedance.im.core.model.UnReadCountHelper r0 = r10.getUnReadCountHelper()
                            long r1 = r0.i3(r2)
                            long r11 = r8.getUnreadCount()
                            goto Ld1
                        Lbe:
                            r0 = move-exception
                            monitor-exit(r1)
                            throw r0
                        Lc1:
                            r1 = -1
                            goto Ld3
                        Lc4:
                            com.bytedance.im.core.model.UnReadCountHelper r0 = r10.getUnReadCountHelper()
                            int r0 = r0.getTotalUnreadCount(r8)
                            long r1 = (long) r0
                            long r11 = r8.getUnreadCount()
                        Ld1:
                            long r11 = r11 - r3
                            long r1 = r1 - r11
                        Ld3:
                            r11 = 0
                            int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                            if (r0 >= 0) goto Ldb
                            r3 = 0
                        Ldb:
                            r8.setUnreadCount(r3)
                            if (r0 > 0) goto Lff
                            X.14ip r0 = r10.getIMMentionDaoDelegate()
                            r0.deleteAll(r9)
                            r8.setUnreadSelfMentionedMessages(r7)
                        Lea:
                            X.14jt r0 = r10.getIMConversationDaoDelegate()
                            boolean r0 = r0.updateConversationRead(r8)
                            if (r0 == 0) goto L10b
                            X.14iY r0 = r10.getIMMsgDaoDelegate()
                            r0.markLocalMsgRead(r9, r5)
                            r10.G3(r1, r8)
                            return r8
                        Lff:
                            X.14ip r0 = r10.getIMMentionDaoDelegate()
                            java.util.List r0 = r0.getUnreadSelfMentionedMsg(r9, r5)
                            r8.setUnreadSelfMentionedMessages(r0)
                            goto Lea
                        L10b:
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C20385214it.LJLJLLL():java.lang.Object");
                    }
                };
                ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14iq
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        MarkConversationReadHandler markConversationReadHandler2 = markConversationReadHandler;
                        String str3 = str2;
                        Conversation conversation3 = (Conversation) obj;
                        if (conversation3 != null) {
                            Conversation conversation4 = markConversationReadHandler2.getConversationListModel().getConversation(str3);
                            if (conversation4 != null) {
                                conversation4.setUnreadCount(conversation3.getUnreadCount());
                                conversation4.setReadIndex(conversation3.getReadIndex());
                                conversation4.setReadIndexV2(conversation3.getReadIndexV2());
                                conversation4.setReadBadgeCount(conversation3.getReadBadgeCount());
                                if (conversation4.getReadBadgeCount() > 0) {
                                    conversation4.getLocalExt().put("s:read_badge_count_update", ProfileManager.VERSION);
                                }
                                conversation4.setUnreadSelfMentionedMessages(conversation3.getUnreadSelfMentionedMessages());
                                ConversationListModel conversationListModel = markConversationReadHandler2.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withConversation(conversation4);
                                builder.withOldReason(3);
                                builder.from("MarkConversationReadHandler_onCallback");
                                conversationListModel.k1(builder.build());
                                return;
                            }
                            return;
                        }
                        markConversationReadHandler2.getClass();
                    }
                };
                DbTaskParams dbTaskParams = new DbTaskParams("MarkConversationReadHandler_mark", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                dbTaskParams.LJFF = iTaskCallback;
                markConversationReadHandler.executeDB(dbTaskParams);
            }
        });
    }

    public void postRunnable(long j, Runnable runnable) {
        this.mHandler.post(runnable);
    }

    public void sendMessage(com.bytedance.im.core.model.Message message, Map<String, String> map) {
        new SendMsgHandler(this.imSdkContext).J3(message, map);
    }

    public long updateDesc(String str, String str2) {
        return new SetConversationCoreHandler(this.imSdkContext).F3(str, str2, null);
    }

    public long updateIcon(String str, String str2) {
        return new SetConversationCoreHandler(this.imSdkContext).G3(str, str2, null);
    }

    public long updateNotice(String str, String str2) {
        return new SetConversationCoreHandler(this.imSdkContext).I3(str, str2, null);
    }

    public long upsertCoreExt(String str, Map<String, String> map) {
        return new UpsertConversationCoreExtHandler(this.imSdkContext).upsertCoreExt(str, map);
    }

    public long upsertSettingExt(String str, Map<String, String> map) {
        return new UpsertConversationSettingExtHandler(this.imSdkContext).upsertSettingExt(str, map);
    }

    public long createGroupConversation(int i, List<Long> list) {
        return new CreateConversationHandler(this.imSdkContext).G3(null, i, list, null);
    }

    public long createSingleConversation(int i, long j) {
        return new CreateConversationHandler(this.imSdkContext).H3(i, j);
    }

    public void modifyMsgProperty(ModifyMsgPropertyMsg modifyMsgPropertyMsg, IRequestListener<ModifyMsgPropertyMsg> iRequestListener) {
        new ModifyMsgPropertyHander(this.imSdkContext, iRequestListener).G3(modifyMsgPropertyMsg);
    }

    public void recallMsg(com.bytedance.im.core.model.Message message, IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        new RecallMsgHandler(this.imSdkContext, iRequestListener).G3(message);
    }

    public long removeMember(String str, List<Long> list) {
        return new RemoveMemberHandler(this.imSdkContext).F3(str, list, null);
    }

    public void getMessageByUser(int i, GetUserMsgParams getUserMsgParams) {
        if (useOldMixChain()) {
            new GetMsgByUserHandler(this.imSdkContext, i).G3(getUserMsgParams.getReason());
        } else if (getRecentLinkRangeManager().k3()) {
            new GetUserMsgColdUpOptHandler(this.imSdkContext, i).X3(getUserMsgParams);
        } else {
            new GetUserMsgHandlerV2(this.imSdkContext, i).X3(getUserMsgParams);
        }
    }

    public void getRecentAndCmdMessage(int i, int i2) {
        if (!checkLinkMode("pullRecentAndCmdMessage", 1, i, i2)) {
            return;
        }
        if (useOldMixChain()) {
            new GetMsgByUserHandler(this.imSdkContext, i).G3(i2);
        } else {
            new GetUserMsgHandlerV2(this.imSdkContext, i).X3(new GetUserMsgParams.Builder(i2).build());
        }
    }

    public void initIM(int i, IMEnum.LoginSdkSource loginSdkSource) {
        startTrace(ImsdkModuleTag.SESSION_LIST, "startInitIM");
        if (useOldMixChain()) {
            new IMInitHandler(this.imSdkContext, i).H3(false);
        } else {
            new IMInitHandlerV2(this.imSdkContext, i).M3(false, loginSdkSource);
        }
    }

    public long updateName(String str, String str2) {
        return new SetConversationCoreHandler(this.imSdkContext).H3(str, str2, null);
    }

    public long addMember(String str, List<Long> list) {
        return new AddMemberHandler(this.imSdkContext).F3(str, list, null);
    }

    public long changeMute(String str, boolean z) {
        SetConversationSettingHandler setConversationSettingHandler = new SetConversationSettingHandler(this.imSdkContext);
        Conversation conversationI3 = setConversationSettingHandler.getIMConversationDaoReadDelegate().i3(str);
        if (conversationI3 == null) {
            return -1L;
        }
        SetConversationSettingInfoRequestBody.Builder builder = new SetConversationSettingInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversationI3.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversationI3.getConversationType()));
        builder.set_mute(Boolean.valueOf(z));
        SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.set_conversation_setting_info_body(setConversationSettingInfoRequestBodyBuild);
        return setConversationSettingHandler.B3(conversationI3.getInboxType(), builder2.build(), str, Boolean.FALSE, "s:mute");
    }

    public long changeStickTop(String str, boolean z) {
        SetConversationSettingHandler setConversationSettingHandler = new SetConversationSettingHandler(this.imSdkContext);
        Conversation conversationI3 = setConversationSettingHandler.getIMConversationDaoReadDelegate().i3(str);
        if (conversationI3 == null) {
            return -1L;
        }
        SetConversationSettingInfoRequestBody.Builder builder = new SetConversationSettingInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversationI3.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversationI3.getConversationType()));
        builder.set_stick_on_top(Boolean.valueOf(z));
        SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.set_conversation_setting_info_body(setConversationSettingInfoRequestBodyBuild);
        RequestBody requestBodyBuild = builder2.build();
        int inboxType = conversationI3.getInboxType();
        Object[] objArr = new Object[3];
        boolean z2 = false;
        objArr[0] = str;
        if (setConversationSettingHandler.getIMClient().getOptions().updateTimeWhenStickTop && z) {
            z2 = true;
        }
        objArr[1] = Boolean.valueOf(z2);
        objArr[2] = "s:stick_on_top";
        return setConversationSettingHandler.B3(inboxType, requestBodyBuild, objArr);
    }

    public void createConversation(CreateConversationBean createConversationBean, IRequestListener<Conversation> iRequestListener) {
        List<Long> list;
        CreateConversationHandler createConversationHandler = new CreateConversationHandler(this.imSdkContext, iRequestListener);
        if (createConversationBean != null && createConversationBean.conversationType > 0 && (list = createConversationBean.ids) != null && !list.isEmpty()) {
            for (int i : createConversationHandler.getOptions().supportInboxType) {
                if (i == createConversationBean.inbox) {
                    createConversationHandler.F3(createConversationBean);
                    return;
                }
            }
            createConversationHandler.k3(RequestItem.g3(createConversationHandler.imSdkContext, -1015));
            return;
        }
        createConversationHandler.k3(RequestItem.g3(createConversationHandler.imSdkContext, -1015));
    }

    public void getConversationMinIndex(String str, IRequestListener<List<ParticipantMinIndex>> iRequestListener) {
        GetConversationParticipantsMinIndexHandler getConversationParticipantsMinIndexHandler = new GetConversationParticipantsMinIndexHandler(this.imSdkContext, iRequestListener);
        Conversation conversation = getConversationParticipantsMinIndexHandler.getConversationListModel().getConversation(str);
        if (conversation != null && !conversation.isLocal()) {
            GetConversationParticipantsMinIndexV3RequestBody.Builder builder = new GetConversationParticipantsMinIndexV3RequestBody.Builder();
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.conversation_id(conversation.getConversationId());
            GetConversationParticipantsMinIndexV3RequestBody getConversationParticipantsMinIndexV3RequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.participants_min_index_body(getConversationParticipantsMinIndexV3RequestBodyBuild);
            getConversationParticipantsMinIndexHandler.B3(conversation.getInboxType(), builder2.build(), conversation);
            return;
        }
        getConversationParticipantsMinIndexHandler.k3(RequestItem.g3(getConversationParticipantsMinIndexHandler.imSdkContext, -1017));
    }

    public void getConversationReadIndex(String str, IRequestListener<List<ParticipantReadIndex>> iRequestListener) {
        GetConversationParticipantsReadIndexHandler getConversationParticipantsReadIndexHandler = new GetConversationParticipantsReadIndexHandler(this.imSdkContext, iRequestListener);
        Conversation conversation = getConversationParticipantsReadIndexHandler.getConversationListModel().getConversation(str);
        if (conversation != null && !conversation.isLocal()) {
            GetConversationParticipantsReadIndexV3RequestBody.Builder builder = new GetConversationParticipantsReadIndexV3RequestBody.Builder();
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.conversation_id(conversation.getConversationId());
            GetConversationParticipantsReadIndexV3RequestBody getConversationParticipantsReadIndexV3RequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.participants_read_index_body(getConversationParticipantsReadIndexV3RequestBodyBuild);
            getConversationParticipantsReadIndexHandler.B3(conversation.getInboxType(), builder2.build(), conversation);
            return;
        }
        getConversationParticipantsReadIndexHandler.k3(RequestItem.g3(getConversationParticipantsReadIndexHandler.imSdkContext, -1017));
    }

    public void getConversationSubInfoList(final int i, Map<Long, MessageBody> map) {
        GetSubConversationInfoListHandler getSubConversationInfoListHandler = new GetSubConversationInfoListHandler(this.imSdkContext);
        if (map != null && !map.isEmpty()) {
            final HashMap map2 = new HashMap();
            for (Long l : map.keySet()) {
                MessageBody messageBody = map.get(l);
                if (messageBody != null) {
                    map2.put(l, messageBody);
                    if (map2.size() == 30) {
                        final GetSubConversationInfoListHandler getSubConversationInfoListHandler2 = new GetSubConversationInfoListHandler(getSubConversationInfoListHandler.imSdkContext);
                        final HashMap map3 = new HashMap(map2);
                        if (!map3.isEmpty()) {
                            getSubConversationInfoListHandler2.getExecutorFactory().LLIIIZ().execute(new Runnable() { // from class: X.14sA
                                @Override // java.lang.Runnable
                                public final void run() {
                                    GetSubConversationInfoListHandler getSubConversationInfoListHandler3 = getSubConversationInfoListHandler2;
                                    int i2 = i;
                                    Map map4 = map3;
                                    getSubConversationInfoListHandler3.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    for (MessageBody messageBody2 : map4.values()) {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(messageBody2.sub_conversation_short_id);
                                        GetSubConversationListRequestParam.Builder builder = new GetSubConversationListRequestParam.Builder();
                                        builder.con_id(messageBody2.conversation_id);
                                        builder.con_short_id(messageBody2.conversation_short_id);
                                        builder.sub_con_short_ids(arrayList2);
                                        arrayList.add(builder.build());
                                    }
                                    RequestBody.Builder builder2 = new RequestBody.Builder();
                                    GetSubConversationListRequestBody.Builder builder3 = new GetSubConversationListRequestBody.Builder();
                                    builder3.sub_conv_list_req_params(arrayList);
                                    builder3.include_participants(Boolean.TRUE);
                                    builder2.get_sub_conversation_list_body(builder3.build());
                                    getSubConversationInfoListHandler3.B3(i2, builder2.build(), map4);
                                }
                            });
                        }
                        map2.clear();
                    }
                }
            }
            final GetSubConversationInfoListHandler getSubConversationInfoListHandler3 = new GetSubConversationInfoListHandler(getSubConversationInfoListHandler.imSdkContext);
            if (!map2.isEmpty()) {
                getSubConversationInfoListHandler3.getExecutorFactory().LLIIIZ().execute(new Runnable() { // from class: X.14sA
                    @Override // java.lang.Runnable
                    public final void run() {
                        GetSubConversationInfoListHandler getSubConversationInfoListHandler32 = getSubConversationInfoListHandler3;
                        int i2 = i;
                        Map map4 = map2;
                        getSubConversationInfoListHandler32.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (MessageBody messageBody2 : map4.values()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(messageBody2.sub_conversation_short_id);
                            GetSubConversationListRequestParam.Builder builder = new GetSubConversationListRequestParam.Builder();
                            builder.con_id(messageBody2.conversation_id);
                            builder.con_short_id(messageBody2.conversation_short_id);
                            builder.sub_con_short_ids(arrayList2);
                            arrayList.add(builder.build());
                        }
                        RequestBody.Builder builder2 = new RequestBody.Builder();
                        GetSubConversationListRequestBody.Builder builder3 = new GetSubConversationListRequestBody.Builder();
                        builder3.sub_conv_list_req_params(arrayList);
                        builder3.include_participants(Boolean.TRUE);
                        builder2.get_sub_conversation_list_body(builder3.build());
                        getSubConversationInfoListHandler32.B3(i2, builder2.build(), map4);
                    }
                });
            }
        }
    }

    public void getMessageByLinkMode(int i, int i2) {
        if (this.imSdkContext.LJIIZILJ().b) {
            loge("IMHandlerCenter getMessageByLinkMode migrating now");
            return;
        }
        int iI3 = this.imSdkContext.LJIIZILJ().i3();
        if (iI3 == 0) {
            getMessageByUser(i, new GetUserMsgParams.Builder(i2).build());
            return;
        }
        if (iI3 == 1) {
            getRecentAndCmdMessage(i, i2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMHandlerCenter getMessageByLinkMode invalid mode:");
        sb.append(iI3);
        loge(StringBuilderCache.release(sb));
    }

    public long leaveConversation(String str, IRequestListener<String> iRequestListener) {
        return new LeaveConversationHandler(this.imSdkContext, iRequestListener).G3(str, true);
    }

    public void loadHistoryMessage(final String str, final int i) {
        Executor executorLLLLLLLLL;
        final LoadHistoryMsgHandler loadHistoryMsgHandler = new LoadHistoryMsgHandler(this.imSdkContext);
        final Conversation conversation = loadHistoryMsgHandler.getConversationListModel().getConversation(str);
        if (conversation != null && !conversation.isLocal()) {
            if (loadHistoryMsgHandler.getIMClient().getOptions().loadHistoryMsgUseSendExecutor) {
                executorLLLLLLLLL = loadHistoryMsgHandler.getExecutorFactory().h0();
            } else {
                executorLLLLLLLLL = loadHistoryMsgHandler.getExecutorFactory().LLLLLLLLL();
            }
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14fU
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    LoadHistoryMsgHandler loadHistoryMsgHandler2 = loadHistoryMsgHandler;
                    String str2 = str;
                    Conversation conversation2 = conversation;
                    long legalOldestIndex = loadHistoryMsgHandler2.getIMMsgDaoDelegate().getLegalOldestIndex(str2);
                    if (legalOldestIndex <= 0) {
                        return Long.valueOf(conversation2.getLastMessageIndex());
                    }
                    return Long.valueOf(legalOldestIndex);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14fT
                public final /* synthetic */ FixHasMoreParams e = null;

                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    LoadHistoryMsgHandler loadHistoryMsgHandler2 = loadHistoryMsgHandler;
                    Conversation conversation2 = conversation;
                    String str2 = str;
                    int i2 = i;
                    FixHasMoreParams fixHasMoreParams = this.e;
                    Long l = (Long) obj;
                    loadHistoryMsgHandler2.getClass();
                    if (l.longValue() != -1 && !((ConversationStartIndexUtils) loadHistoryMsgHandler2.getInstance(ConversationStartIndexUtils.class)).h3(l.longValue(), conversation2)) {
                        loadHistoryMsgHandler2.F3(conversation2, l.longValue(), i2, fixHasMoreParams);
                    } else {
                        loadHistoryMsgHandler2.getObserverUtils().p3(str2, null);
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("LoadHistoryMsgHandler_pull", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            dbTaskParams.LJI = executorLLLLLLLLL;
            loadHistoryMsgHandler.executeDB(dbTaskParams);
            return;
        }
        loadHistoryMsgHandler.getObserverUtils().p3(str, null);
    }

    public void sendActionMessage(com.bytedance.im.core.model.Message message, IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        SendActionMsgHandler sendActionMsgHandler = new SendActionMsgHandler(this.imSdkContext, iRequestListener);
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            Conversation conversation = sendActionMsgHandler.getConversationListModel().getConversation(message.getConversationId());
            if (conversation == null) {
                sendActionMsgHandler.k3(RequestItem.g3(sendActionMsgHandler.imSdkContext, -1017));
                return;
            }
            if (sendActionMsgHandler.getOptions().autoMergeAttachment) {
                sendActionMsgHandler.getAttachmentUtils().h3(message);
            }
            message.setMsgStatus(1);
            SendMessageRequestBody.Builder builder = new SendMessageRequestBody.Builder();
            List<Long> mentionIds = message.getMentionIds();
            if (mentionIds != null) {
                builder.mentioned_users(mentionIds);
            }
            builder.conversation_id(message.getConversationId());
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.content(message.getContent());
            builder.ext(message.getExt());
            builder.message_type(Integer.valueOf(message.getMsgType()));
            builder.ticket(conversation.getTicket());
            builder.client_message_id(message.getUuid());
            SendMessageRequestBody sendMessageRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.send_message_body(sendMessageRequestBodyBuild);
            sendActionMsgHandler.B3(conversation.getInboxType(), builder2.build(), message);
            return;
        }
        sendActionMsgHandler.k3(RequestItem.g3(sendActionMsgHandler.imSdkContext, -1015));
    }

    public void sendUserAction(UserAction userAction, IRequestListener<Boolean> iRequestListener) {
        SendActionHandler sendActionHandler = new SendActionHandler(this.imSdkContext, iRequestListener);
        if (userAction != null && (!TextUtils.isEmpty(userAction.LIZJ))) {
            Conversation conversation = sendActionHandler.getConversationListModel().getConversation(userAction.LIZJ);
            if (conversation == null) {
                sendActionHandler.k3(RequestItem.g3(sendActionHandler.imSdkContext, -1017));
                return;
            }
            try {
                String json = GsonUtil.getGson().toJson(userAction);
                SendMessageRequestBody.Builder builder = new SendMessageRequestBody.Builder();
                builder.conversation_id(conversation.getConversationId());
                builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
                builder.content(json);
                builder.message_type(Integer.valueOf(MessageType.MESSAGE_TYPE_USER_ACTION.getValue()));
                builder.ticket(conversation.getTicket());
                SendMessageRequestBody sendMessageRequestBodyBuild = builder.build();
                RequestBody.Builder builder2 = new RequestBody.Builder();
                builder2.send_message_body(sendMessageRequestBodyBuild);
                sendActionHandler.B3(conversation.getInboxType(), builder2.build(), new Object[0]);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.sen18.sen58", "sen", "java/lang/Exception", ProfileManager.VERSION);
                sendActionHandler.k3(RequestItem.g3(sendActionHandler.imSdkContext, -1015));
                return;
            }
        }
        sendActionHandler.k3(RequestItem.g3(sendActionHandler.imSdkContext, -1015));
    }

    public void batchGetConversationReadIndex(List<com.bytedance.im.core.model.Message> list, String str, IRequestListener<List<MessageReadStatusModel>> iRequestListener) {
        getBatchGetMultiConversationParticipantsReadIndexHelper().g3(str, list, iRequestListener);
    }

    public void batchUpsertBoxSettingExt(List<Long> list, String str, IRequestListener<ArrayList<Conversation>> iRequestListener) {
        new BatchUpsertConversationSettingExtHandler(this.imSdkContext, iRequestListener).F3(str, list);
    }

    public void changeMute(String str, boolean z, IRequestListener<Conversation> iRequestListener) {
        new SetConversationSettingHandler(this.imSdkContext, iRequestListener).F3(str, z);
    }

    public void changeStickTop(String str, boolean z, IRequestListener<Conversation> iRequestListener) {
        new SetConversationSettingHandler(this.imSdkContext, iRequestListener).G3(str, z);
    }

    public void createSingleConversation(int i, long j, IRequestListener<Conversation> iRequestListener) {
        new CreateConversationHandler(this.imSdkContext, iRequestListener).H3(i, j);
    }

    public void modifyMsgProperty(ModifyMsgPropertyMsg modifyMsgPropertyMsg, boolean z, IRequestListener<ModifyMsgPropertyMsg> iRequestListener) {
        new ModifyMsgPropertyHander(this.imSdkContext, z, iRequestListener).G3(modifyMsgPropertyMsg);
    }

    public void pullMsgByServerId(long j, Conversation conversation, IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        new GetMessageByIdHandler(this.imSdkContext, iRequestListener, false).F3(j, conversation);
    }

    public long setMemberRole(String str, long j, int i) {
        return new UpdateMemberHandler(this.imSdkContext).G3(i, str, j, null);
    }

    public long changeMemberAlias(String str, long j, String str2) {
        return new UpdateMemberHandler(this.imSdkContext).F3(j, str, str2, null);
    }

    public void deleteConversation(String str, boolean z, IRequestListener<String> iRequestListener) {
        getDeleteConversationHandlerMultiInstanceExt().g3(str, z, iRequestListener);
    }

    public void getConversationMemberList(Conversation conversation, SyncScene syncScene, IRequestListener<GetConvMemberListResult> iRequestListener) {
        GetConversationMemberListHandler getConversationMemberListHandler = new GetConversationMemberListHandler(this.imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(syncScene, "syncScene");
        getConversationMemberListHandler.N3(conversation, syncScene, ConversationExtUtilKt.LIZLLL(conversation, getConversationMemberListHandler.imSdkContext), -1L, false);
    }

    public long leaveConversation(String str, IRequestListener<String> iRequestListener, boolean z) {
        return new LeaveConversationHandler(this.imSdkContext, iRequestListener).G3(str, z);
    }

    public void sendMessage(com.bytedance.im.core.model.Message message, Map<String, String> map, IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        new SendMsgHandler(this.imSdkContext, iRequestListener).J3(message, map);
    }

    public void updateDesc(String str, String str2, IRequestListener<Conversation> iRequestListener) {
        new SetConversationCoreHandler(this.imSdkContext, iRequestListener).F3(str, str2, null);
    }

    public void updateIcon(String str, String str2, IRequestListener<Conversation> iRequestListener) {
        new SetConversationCoreHandler(this.imSdkContext, iRequestListener).G3(str, str2, null);
    }

    public long updateName(String str, String str2, IRequestListener<Conversation> iRequestListener) {
        return new SetConversationCoreHandler(this.imSdkContext, iRequestListener).H3(str, str2, null);
    }

    public void updateNotice(String str, String str2, IRequestListener<Conversation> iRequestListener) {
        new SetConversationCoreHandler(this.imSdkContext, iRequestListener).I3(str, str2, null);
    }

    public void upsertCoreExt(String str, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        new UpsertConversationCoreExtHandler(this.imSdkContext, iRequestListener).upsertCoreExt(str, map);
    }

    public void upsertSettingExt(String str, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        new UpsertConversationSettingExtHandler(this.imSdkContext, iRequestListener).upsertSettingExt(str, map);
    }

    public static RequestItem fitHandler(IMSdkContext iMSdkContext, IMCMD imcmd, RequestItem requestItem) {
        if (imcmd == IMCMD.NEW_MSG_NOTIFY) {
            requestItem.g = new NewMsgNotifyHandler(iMSdkContext);
            return requestItem;
        }
        if (imcmd == IMCMD.STRANGER_NEW_MSG_NOTIFY) {
            requestItem.g = new StrangerNewMsgNotifyHandler(iMSdkContext);
            return requestItem;
        }
        if (imcmd == IMCMD.NEW_P2P_MSG_NOTIFY) {
            requestItem.g = new NewP2PMsgNotifyHandler(iMSdkContext);
            return requestItem;
        }
        if (imcmd == IMCMD.NEW_CSB_MSG_NOTIFY) {
            requestItem.g = new CSBBoxNotifyHandler(iMSdkContext);
            return requestItem;
        }
        return null;
    }

    public void createConsultConversation(int i, List<Long> list, IRequestListener<Conversation> iRequestListener) {
        CreateConversationHandler createConversationHandler = new CreateConversationHandler(this.imSdkContext, iRequestListener);
        if (list != null && !list.isEmpty()) {
            if (!list.contains(Long.valueOf(createConversationHandler.getUid()))) {
                list.add(0, Long.valueOf(createConversationHandler.getUid()));
            }
            CreateConversationBean createConversationBean = new CreateConversationBean();
            createConversationBean.inbox = i;
            createConversationBean.conversationType = IMEnum.ConversationType.CONSULT_CHAT;
            createConversationBean.ids = list;
            createConversationHandler.F3(createConversationBean);
        }
    }

    public void deleteMsg(final com.bytedance.im.core.model.Message message, final boolean z, final IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            getConversationListModel().LLJJL(message.getConversationId(), false, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.IMHandlerCenter.4
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    boolean z2;
                    Conversation conversation2 = conversation;
                    if (conversation2 != null && conversation2.isStranger()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    final DeleteMsgHandler deleteMsgHandler = new DeleteMsgHandler(IMHandlerCenter.this.imSdkContext, z2, iRequestListener);
                    final com.bytedance.im.core.model.Message message2 = message;
                    boolean z3 = z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isLocal:");
                    sb.append(z3);
                    sb.append(", stranger:");
                    sb.append(deleteMsgHandler.d);
                    deleteMsgHandler.logi(StringBuilderCache.release(sb));
                    if (message2 == null) {
                        deleteMsgHandler.k3(RequestItem.g3(deleteMsgHandler.imSdkContext, -1015));
                        return;
                    }
                    deleteMsgHandler.e = message2;
                    final String uuid = message2.getUuid();
                    final String conversationId = message2.getConversationId();
                    if (!TextUtils.isEmpty(uuid) && !TextUtils.isEmpty(conversationId)) {
                        Conversation conversation3 = deleteMsgHandler.getConversationListModel().getConversation(conversationId);
                        if (conversation3 != null && message2.getMsgId() > 0 && !z3) {
                            deleteMsgHandler.F3(conversation3.getInboxType(), message2.getConversationShortId(), message2.getConversationType(), message2.getMsgId(), conversationId);
                        }
                        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14hI
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                boolean z4;
                                DeleteMsgHandler deleteMsgHandler2 = deleteMsgHandler;
                                String str = uuid;
                                String str2 = conversationId;
                                com.bytedance.im.core.model.Message message3 = message2;
                                boolean zT1 = deleteMsgHandler2.getIMMsgDaoDelegate().t1(str2, str);
                                boolean z5 = true;
                                if (ImSupportThreadSettings.LIZ(deleteMsgHandler2.imSdkContext) && zT1 && message3 != null && message3.isThreadRoot()) {
                                    deleteMsgHandler2.getCommandMessageHandler().j3(message3.getThreadId(), true);
                                }
                                Conversation conversation4 = deleteMsgHandler2.getConversationListModel().getConversation(str2);
                                if (deleteMsgHandler2.d && deleteMsgHandler2.getIMMsgDaoDelegate().getLastShowMsg(str2) == null) {
                                    deleteMsgHandler2.logi("stranger conversation message is empty, delete conversation");
                                    deleteMsgHandler2.getIMConversationDaoDelegate().deleteConversation(str2);
                                    if (conversation4 != null) {
                                        conversation4.setLastMessage(null);
                                        if (deleteMsgHandler2.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
                                            conversation4.setLastHintMessage(null);
                                        }
                                    }
                                    return new Pair(Boolean.valueOf(zT1), conversation4);
                                }
                                if (conversation4 == null) {
                                    return new Pair(Boolean.valueOf(zT1), null);
                                }
                                if (conversation4.getLastMessage() != null && str.equals(conversation4.getLastMessage().getUuid())) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                boolean zIsBeenMentionedAnyway = message3.isBeenMentionedAnyway();
                                if (!deleteMsgHandler2.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() || !conversation4.isLastHintMessageUpdated() || conversation4.getLastHintMessage() == null || !TextUtils.equals(str, conversation4.getLastHintMessageUuid())) {
                                    z5 = false;
                                }
                                if (zT1 && (z4 || zIsBeenMentionedAnyway || z5)) {
                                    long orderTimestamp = conversation4.getOrderTimestamp();
                                    if (z4) {
                                        boolean zIsEnableMessageNotFloatAndNotHint = deleteMsgHandler2.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint();
                                        boolean zF2 = deleteMsgHandler2.getAspectWrapper().f2(conversation4.getLastMessage(), "DeleteMsgHandler.tryUpdateConversationOrderTimestampAndLastHintMsgUuid");
                                        if (zIsEnableMessageNotFloatAndNotHint && zF2) {
                                            long orderTimestamp2 = conversation4.getOrderTimestamp();
                                            long lastMessageCreateTime = conversation4.getLastMessageCreateTime();
                                            if (orderTimestamp2 < lastMessageCreateTime) {
                                                conversation4.setOrderTimestamp(lastMessageCreateTime);
                                                ConversationExtUtilKt.LJIJI(conversation4, deleteMsgHandler2.imSdkContext, lastMessageCreateTime);
                                                orderTimestamp = conversation4.getOrderTimestamp();
                                            }
                                        }
                                    }
                                    Conversation conversationI3 = deleteMsgHandler2.getIMConversationDaoReadDelegate().i3(str2);
                                    if (conversationI3 != null) {
                                        conversationI3.setOrderTimestamp(orderTimestamp);
                                        if (z5) {
                                            if (conversationI3.isLastHintMessageUpdated() && TextUtils.equals(conversation4.getLastHintMessageUuid(), conversationI3.getLastHintMessageUuid())) {
                                                conversationI3.setLastHintMessage(deleteMsgHandler2.getIMMsgDaoDelegate().getLastHintMessage(str2));
                                            }
                                            deleteMsgHandler2.getIMConversationDaoDelegate().updateConversationLastHintMsgUuid(conversationI3.getConversationId(), conversationI3.getLastHintMessageUuid());
                                        }
                                    }
                                    return new Pair(Boolean.TRUE, conversationI3);
                                }
                                return new Pair(Boolean.valueOf(zT1), null);
                            }
                        };
                        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14fx
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj) {
                                DeleteMsgHandler deleteMsgHandler2 = deleteMsgHandler;
                                com.bytedance.im.core.model.Message message3 = message2;
                                Pair pair = (Pair) obj;
                                deleteMsgHandler2.getClass();
                                if (pair != null) {
                                    boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
                                    Conversation conversation4 = (Conversation) pair.second;
                                    if (zBooleanValue) {
                                        if (conversation4 != null) {
                                            if (conversation4.isStranger() && conversation4.getLastMessage() == null) {
                                                deleteMsgHandler2.getConversationListModel().r3(conversation4, false);
                                            } else {
                                                ConversationListModel conversationListModel = deleteMsgHandler2.getConversationListModel();
                                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                                builder.withConversation(conversation4);
                                                builder.LIZ.LIZJ = true;
                                                builder.withOldReason(2);
                                                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                                                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_DELETE);
                                                builder.from("DeleteMsgHandler");
                                                conversationListModel.k1(builder.build());
                                            }
                                        }
                                        deleteMsgHandler2.n3(message3);
                                        return;
                                    }
                                    deleteMsgHandler2.k3(RequestItem.g3(deleteMsgHandler2.imSdkContext, -3001));
                                }
                            }
                        };
                        Executor executorLLLLZLLIL = deleteMsgHandler.getExecutorFactory().LLLLZLLIL();
                        DbTaskParams dbTaskParams = new DbTaskParams("DeleteMsgHandler_delete", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                        dbTaskParams.LJFF = iTaskCallback;
                        dbTaskParams.LJI = executorLLLLZLLIL;
                        deleteMsgHandler.executeDB(dbTaskParams);
                        deleteMsgHandler.getObserverUtils().onDelMessage(message2);
                        return;
                    }
                    deleteMsgHandler.k3(RequestItem.g3(deleteMsgHandler.imSdkContext, -1015));
                }
            });
        } else if (iRequestListener != null) {
            iRequestListener.onFailure(IMError.LIZ(RequestItem.g3(this.imSdkContext, -1015)));
        }
    }

    public void getFavoriteConversationInfoList(int i, long j, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        GetFavoriteConversationInfoListHandler getFavoriteConversationInfoListHandler = new GetFavoriteConversationInfoListHandler(this.imSdkContext, iPageRequestListener);
        ConversationsPerUserByFavoriteV2RequestBody.Builder builder = new ConversationsPerUserByFavoriteV2RequestBody.Builder();
        builder.cursor(Long.valueOf(j));
        ConversationsPerUserByFavoriteV2RequestBody conversationsPerUserByFavoriteV2RequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_info_list_by_favorite_v2_body(conversationsPerUserByFavoriteV2RequestBodyBuild);
        getFavoriteConversationInfoListHandler.B3(i, builder2.build(), new Object[0]);
    }

    public void getTopConversationInfoList(int i, long j, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        GetTopConversationInfoListHandler getTopConversationInfoListHandler = new GetTopConversationInfoListHandler(this.imSdkContext, iPageRequestListener);
        ConversationsPerUserByTopV2RequestBody.Builder builder = new ConversationsPerUserByTopV2RequestBody.Builder();
        builder.cursor(Long.valueOf(j));
        ConversationsPerUserByTopV2RequestBody conversationsPerUserByTopV2RequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_info_list_by_top_v2_body(conversationsPerUserByTopV2RequestBodyBuild);
        getTopConversationInfoListHandler.B3(i, builder2.build(), new Object[0]);
    }

    public void getUserInfo(int i, long j, IRequestListener<UserInfo> iRequestListener) {
        UserInfoHandler userInfoHandler = new UserInfoHandler(this.imSdkContext, iRequestListener);
        ProfileGetInfoRequestBody.Builder builder = new ProfileGetInfoRequestBody.Builder();
        builder.userid(Long.valueOf(j));
        ProfileGetInfoRequestBody profileGetInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.profile_get_info(profileGetInfoRequestBodyBuild);
        userInfoHandler.B3(i, builder2.build(), new Object[0]);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void loadHistoryMessage(String str, long j, int i) {
        long j2 = j;
        LoadHistoryMsgHandler loadHistoryMsgHandler = new LoadHistoryMsgHandler(this.imSdkContext);
        Conversation conversation = loadHistoryMsgHandler.getConversationListModel().getConversation(str);
        if (j2 <= 10000000) {
            j2 = 0;
        }
        if (conversation != null && !((ConversationStartIndexUtils) loadHistoryMsgHandler.getInstance(ConversationStartIndexUtils.class)).h3(j2, conversation) && !conversation.isLocal()) {
            loadHistoryMsgHandler.F3(conversation, j2, i, null);
        } else {
            loadHistoryMsgHandler.getObserverUtils().p3(str, null);
        }
    }

    public void queryBlockState(int i, long j, IRequestListener<Boolean> iRequestListener) {
        GetBlockStateHandler getBlockStateHandler = new GetBlockStateHandler(this.imSdkContext, iRequestListener);
        if (!getBlockStateHandler.getIMClient().isLogin()) {
            getBlockStateHandler.logi(", should login first");
            return;
        }
        CheckInBlockListRequestBody.Builder builder = new CheckInBlockListRequestBody.Builder();
        builder.user_to_check(Long.valueOf(j));
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.check_in_blocklist_body(builder.build());
        getBlockStateHandler.B3(i, builder2.build(), new Object[0]);
    }

    public void changeFavorite(String str, boolean z, IRequestListener<Conversation> iRequestListener) {
        SetConversationSettingHandler setConversationSettingHandler = new SetConversationSettingHandler(this.imSdkContext, iRequestListener);
        Conversation conversationI3 = setConversationSettingHandler.getIMConversationDaoReadDelegate().i3(str);
        if (conversationI3 != null) {
            SetConversationSettingInfoRequestBody.Builder builder = new SetConversationSettingInfoRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(conversationI3.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversationI3.getConversationType()));
            builder.set_favorite(Boolean.valueOf(z));
            SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.set_conversation_setting_info_body(setConversationSettingInfoRequestBodyBuild);
            setConversationSettingHandler.B3(conversationI3.getInboxType(), builder2.build(), str, Boolean.FALSE, "s:favorite");
        }
    }

    public void getMsgByServerID(final long j, final Conversation conversation, IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        final GetMessageByIdHandler getMessageByIdHandler = new GetMessageByIdHandler(this.imSdkContext, iRequestListener, false);
        com.bytedance.im.core.model.Message message = getMessageByIdHandler.d.get(Long.valueOf(j));
        if (message != null) {
            getMessageByIdHandler.n3(message);
            return;
        }
        if (conversation == null) {
            return;
        }
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14f8
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                GetMessageByIdHandler getMessageByIdHandler2 = getMessageByIdHandler;
                Conversation conversation2 = conversation;
                return getMessageByIdHandler2.getIMMsgDaoDelegate().LJJZZI(j, conversation2.getConversationId());
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14f7
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                GetMessageByIdHandler getMessageByIdHandler2 = getMessageByIdHandler;
                long j2 = j;
                Conversation conversation2 = conversation;
                if (obj != null) {
                    getMessageByIdHandler2.n3(obj);
                } else {
                    getMessageByIdHandler2.F3(j2, conversation2);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("GetMessageByIdHandler_get", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = getMessageByIdHandler.getExecutorFactory().LLIIIZ();
        getMessageByIdHandler.executeDB(dbTaskParams);
    }

    public void upsertBoxSettingExt(String str, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        UpsertConversationBoxSettingExtHandler upsertConversationBoxSettingExtHandler = new UpsertConversationBoxSettingExtHandler(this.imSdkContext, iRequestListener);
        if (map != null) {
            Conversation conversation = upsertConversationBoxSettingExtHandler.getConversationListModel().getConversation(str);
            UpsertConversationSettingExtInfoRequestBody.Builder builder = new UpsertConversationSettingExtInfoRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.ext(map);
            UpsertConversationSettingExtInfoRequestBody upsertConversationSettingExtInfoRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.upsert_conversation_setting_ext_info_body(upsertConversationSettingExtInfoRequestBodyBuild);
            upsertConversationBoxSettingExtHandler.B3(conversation.getInboxType(), builder2.build(), str);
        }
    }

    public void upsertStrangerBoxSettingExt(String str, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        UpsertStrangerBoxSettingExtHandler upsertStrangerBoxSettingExtHandler = new UpsertStrangerBoxSettingExtHandler(this.imSdkContext, iRequestListener);
        if (map != null) {
            Conversation conversation = upsertStrangerBoxSettingExtHandler.getConversationListModel().getConversation(str);
            UpsertConversationSettingExtInfoRequestBody.Builder builder = new UpsertConversationSettingExtInfoRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.ext(map);
            UpsertConversationSettingExtInfoRequestBody upsertConversationSettingExtInfoRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.upsert_conversation_setting_ext_info_body(upsertConversationSettingExtInfoRequestBodyBuild);
            upsertStrangerBoxSettingExtHandler.B3(conversation.getInboxType(), builder2.build(), str);
        }
    }

    public void batchGetConversationMemberList(int i, List<Conversation> convList, IRequestListener<List<GetConvMemberListResult>> iRequestListener) {
        BatchGetConversationMemberListHandler batchGetConversationMemberListHandler = new BatchGetConversationMemberListHandler(this.imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(convList, "convList");
        ArrayList arrayList = new ArrayList();
        for (Conversation conversation : convList) {
            if (conversation != null && conversation.getConversationId() != null) {
                batchGetConversationMemberListHandler.g.put(conversation.getConversationId(), conversation);
                GetConversationMemberListRequestBody.Builder builder = new GetConversationMemberListRequestBody.Builder();
                builder.conversation_id(conversation.getConversationId());
                builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
                builder.sync_scene(SyncScene.Default);
                builder.local_member_version(Long.valueOf(ConversationExtUtilKt.LIZLLL(conversation, batchGetConversationMemberListHandler.imSdkContext)));
                builder.limit(Long.valueOf(ImSdkGetConvMemberListLimitSettings.LIZ(batchGetConversationMemberListHandler.imSdkContext)));
                GetConversationMemberListRequestBody getConversationMemberListRequestBodyBuild = builder.build();
                Intrinsics.checkNotNull(getConversationMemberListRequestBodyBuild);
                arrayList.add(getConversationMemberListRequestBodyBuild);
            }
        }
        batchGetConversationMemberListHandler.N3(i, arrayList);
    }

    public void pullMsgListByServerId(List<Long> msgIdList, Conversation conversation, IRequestListener<List<com.bytedance.im.core.model.Message>> iRequestListener) {
        GetMessageListByIdHandler getMessageListByIdHandler = new GetMessageListByIdHandler(this.imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(msgIdList, "msgIdList");
        if (msgIdList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetMessageListByIdHandler get: msgIdList is empty, conversationId=");
            sb.append(conversation.getConversationId());
            getMessageListByIdHandler.loge(StringBuilderCache.release(sb));
            return;
        }
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        getMessageListByIdHandler.d = conversationId;
        getMessageListByIdHandler.e = conversation.getMinIndex();
        getMessageListByIdHandler.f = conversation.getInboxType();
        GetMessagesByIdListRequestBody.Builder builder = new GetMessagesByIdListRequestBody.Builder();
        builder.conversation_id(getMessageListByIdHandler.d);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.server_message_id_list(msgIdList);
        GetMessagesByIdListRequestBody getMessagesByIdListRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_messages_by_server_id_list_body(getMessagesByIdListRequestBodyBuild);
        getMessageListByIdHandler.B3(getMessageListByIdHandler.f, builder2.build(), new Object[0]);
    }

    public void updateThreadSubscribeStatus(Conversation conversation, ThreadSubscribeStatus subscribeStatus, IRequestListener<Conversation> iRequestListener) {
        String conversationId;
        UpdateThreadSubscribeStatusHandler updateThreadSubscribeStatusHandler = new UpdateThreadSubscribeStatusHandler(this.imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(subscribeStatus, "subscribeStatus");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (conversationId == null) {
            updateThreadSubscribeStatusHandler.loge("UpdateThreadSubscribeStatusHandler", "updateSubscribeStatus: thread is null");
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "thread is null";
            updateThreadSubscribeStatusHandler.l3(iMError);
            return;
        }
        if (!conversation.isThreadChat()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSubscribeStatus: conversation is not thread, conversationId=");
            sb.append(conversation.getConversationId());
            updateThreadSubscribeStatusHandler.loge("UpdateThreadSubscribeStatusHandler", StringBuilderCache.release(sb));
            IMError iMError2 = IMError.LIZIZ().LIZ;
            iMError2.LIZJ = "conversation is not thread";
            updateThreadSubscribeStatusHandler.l3(iMError2);
            return;
        }
        if (conversation.getThreadSubscribeStatus() == subscribeStatus.getValue()) {
            updateThreadSubscribeStatusHandler.logi("UpdateThreadSubscribeStatusHandler", "updateSubscribeStatus: subscribe status not update");
            updateThreadSubscribeStatusHandler.n3(conversation);
            return;
        }
        updateThreadSubscribeStatusHandler.d = conversation;
        int inboxType = conversation.getInboxType();
        String conversationId2 = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        long conversationShortId = conversation.getConversationShortId();
        UpdateThreadSubscribeStatusRequestBody.Builder builder = new UpdateThreadSubscribeStatusRequestBody.Builder();
        builder.thread_id(conversationId2);
        builder.thread_short_id(Long.valueOf(conversationShortId));
        builder.status(subscribeStatus);
        UpdateThreadSubscribeStatusRequestBody updateThreadSubscribeStatusRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.update_thread_subscribe_status(updateThreadSubscribeStatusRequestBodyBuild);
        updateThreadSubscribeStatusHandler.B3(inboxType, builder2.build(), new Object[0]);
    }

    public void sendMessageWithoutSave(com.bytedance.im.core.model.Message message, int i, IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        long jLongValue;
        SendMsgWithoutSaveHandler sendMsgWithoutSaveHandler = new SendMsgWithoutSaveHandler(this.imSdkContext, iRequestListener);
        if (message == null) {
            sendMsgWithoutSaveHandler.k3(RequestItem.g3(sendMsgWithoutSaveHandler.imSdkContext, -1015));
            return;
        }
        message.setMsgStatus(1);
        String id = message.getConversationId();
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) conversationId, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
            sendMsgWithoutSaveHandler.getIMClient().getBusinessDepend().LIZ("send_msg_no_save_conv_type", "send");
        }
        SimpleMessageModel.Companion companion = SimpleMessageModel.d;
        Intrinsics.checkNotNull(id);
        companion.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, Conversation> map = SimpleMessageModel.e;
        Conversation conversation = (Conversation) ((ConcurrentHashMap) map).get(id);
        if (conversation == null) {
            conversation = new Conversation(sendMsgWithoutSaveHandler.getModuleDepend());
            conversation.setInboxType(i);
            conversation.setConversationId(id);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(id);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            conversation.setConversationShortId(jLongValue);
            conversation.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
            ((ConcurrentHashMap) map).put(id, conversation);
        }
        SendMessageRequestBody.Builder builder = new SendMessageRequestBody.Builder();
        List<Long> mentionIds = message.getMentionIds();
        if (mentionIds != null) {
            builder.mentioned_users(mentionIds);
        }
        ReferenceInfo referenceInfo = message.getReferenceInfo();
        if (referenceInfo != null && referenceInfo.referenced_message_id.longValue() > 0) {
            ReferencedMessageInfo.Builder builder2 = new ReferencedMessageInfo.Builder();
            builder2.referenced_message_id(referenceInfo.referenced_message_id);
            builder2.hint(referenceInfo.hint);
            builder.ref_msg_info(builder2.build());
        }
        Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
        if (propertyItemListMap != null && !propertyItemListMap.isEmpty()) {
            builder.properties(ModelConvertUtils.LIZ(propertyItemListMap));
        }
        HashMap map2 = new HashMap();
        map2.put("s:send_ignore_ticket", String.valueOf(sendMsgWithoutSaveHandler.getIMClient().getOptions().sendIgnoreTicket));
        map2.put("s:im_creator_chat_opt_exp", String.valueOf(sendMsgWithoutSaveHandler.getIMClient().getOptions().creatorChatOptExpVal));
        map2.put("s:reverse_creator_im_ex", "0");
        map2.put("s:im_chat_priv_opt_exp", String.valueOf(sendMsgWithoutSaveHandler.getIMClient().getOptions().privacySettingOptExpVal));
        if (sendMsgWithoutSaveHandler.getIMClient().getOptions().sendIgnoreTicket) {
            builder.conversation_id(message.getConversationId());
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.content(message.getContent());
            builder.ext(message.getExt());
            builder.message_type(Integer.valueOf(message.getMsgType()));
            builder.client_message_id(message.getUuid());
            builder.client_ext(map2);
            if (conversation.getConversationShortId() > 0) {
                builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            }
            if (!TextUtils.isEmpty(conversation.getTicket())) {
                builder.ticket(conversation.getTicket());
            }
        } else {
            builder.conversation_id(message.getConversationId());
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.content(message.getContent());
            builder.ext(message.getExt());
            builder.message_type(Integer.valueOf(message.getMsgType()));
            builder.ticket(conversation.getTicket());
            builder.client_message_id(message.getUuid());
            builder.client_ext(map2);
        }
        SendMessageRequestBody sendMessageRequestBodyBuild = builder.build();
        RequestBody.Builder builder3 = new RequestBody.Builder();
        builder3.send_message_body(sendMessageRequestBodyBuild);
        sendMsgWithoutSaveHandler.B3(conversation.getInboxType(), builder3.build(), message, Boolean.TRUE);
    }

    public void addMember(String str, List<Long> list, Map<String, String> map, IRequestListener<List<Member>> iRequestListener) {
        new AddMemberHandler(this.imSdkContext, iRequestListener).F3(str, list, map);
    }

    public void removeMember(String str, List<Long> list, Map<String, String> map, IRequestListener<List<Member>> iRequestListener) {
        new RemoveMemberHandler(this.imSdkContext, iRequestListener).F3(str, list, map);
    }

    public void setBlockState(int i, boolean z, List<Long> list, IRequestListener<List<Long>> iRequestListener) {
        new SetBlockStateHandler(this.imSdkContext, true, iRequestListener).F3(i, list, z);
    }

    public void setBlockStateCallBackSuccList(int i, boolean z, List<Long> list, IRequestListener<List<Long>> iRequestListener) {
        new SetBlockStateHandler(this.imSdkContext, false, iRequestListener).F3(i, list, z);
    }

    public long updateName(String str, String str2, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        return new SetConversationCoreHandler(this.imSdkContext, iRequestListener).H3(str, str2, map);
    }

    public void getBlockListByConType(int i, long j, int i2, IRequestListener<Boolean> iRequestListener) {
        new GetBlockStateHandler(this.imSdkContext, iRequestListener).F3(i, j, "", 0L, i2, false);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void updateGroup(long j, int i, String str, IRequestListener<Object> iRequestListener) {
        new UpdateGroupHandler(this.imSdkContext, iRequestListener).F3(i, j, str);
    }

    public void updateDesc(String str, String str2, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        new SetConversationCoreHandler(this.imSdkContext, iRequestListener).F3(str, str2, map);
    }

    public void updateIcon(String str, String str2, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        new SetConversationCoreHandler(this.imSdkContext, iRequestListener).G3(str, str2, map);
    }

    public void updateNotice(String str, String str2, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        new SetConversationCoreHandler(this.imSdkContext, iRequestListener).I3(str, str2, map);
    }

    private boolean checkLinkMode(String str, int i, int i2, int i3) {
        boolean z = this.imSdkContext.LJIIZILJ().b;
        int iI3 = this.imSdkContext.LJIIZILJ().i3();
        if (i3 != 9) {
            if (z || i != iI3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMHandlerCenter ");
                sb.append(str);
                sb.append(" illegal state, inbox:");
                sb.append(i2);
                sb.append(", reason:");
                sb.append(i3);
                sb.append(", isMigrating:");
                sb.append(z);
                sb.append(", linkMode:");
                sb.append(iI3);
                loge(StringBuilderCache.release(sb));
                return false;
            }
            return true;
        }
        return true;
    }

    public void getBlockList(int i, long j, int i2, IRequestListener<BlockListInfo> iRequestListener) {
        GetBlockListHandler getBlockListHandler = new GetBlockListHandler(this.imSdkContext, iRequestListener);
        if (!getBlockListHandler.getIMClient().isLogin()) {
            getBlockListHandler.logi(", should login first");
            return;
        }
        if (i2 <= 0) {
            i2 = 50;
        }
        GetBlockListRequestBody.Builder builder = new GetBlockListRequestBody.Builder();
        builder.cursor(Long.valueOf(j));
        builder.limit(Integer.valueOf(i2));
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_blocklist_body(builder.build());
        getBlockListHandler.B3(i, builder2.build(), new Object[0]);
    }

    public void getConversationInfoList(int i, Map<String, MessageBody> map, boolean z, IRequestListener<List<SaveConvResult>> iRequestListener) {
        IMSdkContext iMSdkContext = this.imSdkContext;
        if (map != null && !map.isEmpty()) {
            while (true) {
                HashMap map2 = null;
                for (String str : map.keySet()) {
                    MessageBody messageBody = map.get(str);
                    if (messageBody != null) {
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.put(str, messageBody);
                        if (map2.size() == 30) {
                            break;
                        }
                    }
                }
                new GetConversationInfoListHandler(iMSdkContext, z, iRequestListener).F3(i, map2);
                return;
                new GetConversationInfoListHandler(iMSdkContext, z, iRequestListener).F3(i, map2);
            }
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void getGroupManageSettingInfo(long j, List<Integer> list, IRequestListener<GroupManageSettingsInfo> iRequestListener, boolean z) {
        DbType dbType;
        final GetGroupSettingInfoHandler getGroupSettingInfoHandler = new GetGroupSettingInfoHandler(this.imSdkContext, iRequestListener);
        getGroupSettingInfoHandler.d = j;
        getGroupSettingInfoHandler.e = z;
        if (z) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gR
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    GetGroupSettingInfoHandler getGroupSettingInfoHandler2 = getGroupSettingInfoHandler;
                    InterfaceC20369714gO iMConversationKvDaoDelegate = getGroupSettingInfoHandler2.getIMConversationKvDaoDelegate();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(getGroupSettingInfoHandler2.d);
                    return GsonProtectorUtils.fromJson(GsonUtil.getGson(), iMConversationKvDaoDelegate.get(StringBuilderCache.release(sb), "a:s_group_setting"), GroupManageSettingsInfo.class);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ke
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    GetGroupSettingInfoHandler getGroupSettingInfoHandler2 = getGroupSettingInfoHandler;
                    if (obj != null) {
                        getGroupSettingInfoHandler2.n3(obj);
                    } else {
                        getGroupSettingInfoHandler2.getClass();
                    }
                }
            };
            if (getGroupSettingInfoHandler.enableKVSplit()) {
                dbType = DbType.SPLIT_KV;
            } else {
                dbType = DbType.CONV;
            }
            DbTaskParams dbTaskParams = new DbTaskParams("GetGroupSettingInfoHandler_getLocalData", dbType, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            getGroupSettingInfoHandler.executeDB(dbTaskParams);
        }
        GetGroupManagerInfoRequestBody.Builder builder = new GetGroupManagerInfoRequestBody.Builder();
        builder.conversation_short_id(Long.valueOf(j));
        builder.types(list);
        GetGroupManagerInfoRequestBody getGroupManagerInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_group_manager_info(getGroupManagerInfoRequestBodyBuild);
        getGroupSettingInfoHandler.C3(builder2.build(), new Object[0]);
    }

    public void sendCommonUserAction(UserActionType userActionType, String str, Map<String, String> map, IRequestListener<SendUserActionResponseBody> iRequestListener) {
        SendUserActionHandler sendUserActionHandler = new SendUserActionHandler(this.imSdkContext, iRequestListener);
        if (str.isEmpty()) {
            sendUserActionHandler.k3(RequestItem.g3(sendUserActionHandler.imSdkContext, -1015));
            return;
        }
        Conversation conversation = sendUserActionHandler.getConversationListModel().getConversation(str);
        if (conversation == null) {
            sendUserActionHandler.k3(RequestItem.g3(sendUserActionHandler.imSdkContext, -1017));
            return;
        }
        SendUserActionRequestBody.Builder builder = new SendUserActionRequestBody.Builder();
        builder.conversation_id(conversation.getConversationId());
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.action_type(userActionType);
        if (map != null) {
            builder.extra(map);
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.send_user_action_body(builder.build());
        sendUserActionHandler.B3(conversation.getInboxType(), builder2.build(), new Object[0]);
    }

    public void setConversationSilent(String str, boolean z, SpeakPermissionMode speakPermissionMode, IRequestListener<Boolean> iRequestListener) {
        BlockStatus blockStatus;
        SilentConversationHandler silentConversationHandler = new SilentConversationHandler(this.imSdkContext, iRequestListener);
        Conversation conversation = silentConversationHandler.getConversationListModel().getConversation(str);
        BlockConversationRequestBody.Builder builder = new BlockConversationRequestBody.Builder();
        builder.block_normal_only(Boolean.TRUE);
        if (z) {
            blockStatus = BlockStatus.BLOCK;
        } else {
            blockStatus = BlockStatus.UNBLOCK;
        }
        builder.block_status(blockStatus);
        builder.speak_permission_mode(speakPermissionMode);
        builder.conv_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_id(str);
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        BlockConversationRequestBody blockConversationRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.block_conversation_body(blockConversationRequestBodyBuild);
        silentConversationHandler.B3(conversation.getInboxType(), builder2.build(), str);
    }

    public void setGroupQuestion(String str, String str2, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        SetConversationCoreHandler setConversationCoreHandler = new SetConversationCoreHandler(this.imSdkContext, iRequestListener);
        if (map == null) {
            map = new HashMap<>();
        }
        Conversation conversation = setConversationCoreHandler.getConversationListModel().getConversation(str);
        if (conversation != null) {
            SetConversationCoreInfoRequestBody.Builder builder = new SetConversationCoreInfoRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.ext(map);
            builder.is_audit_question_set(Boolean.TRUE);
            builder.audit_question(str2);
            SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.set_conversation_core_info_body(setConversationCoreInfoRequestBodyBuild);
            setConversationCoreHandler.B3(conversation.getInboxType(), builder2.build(), str, "a:group_audit_question");
        }
    }

    public void createSubConversation(CreateConversationBean createConversationBean, long j, String str, IRequestListener<ConversationSubInfo> iRequestListener) {
        CreateSubConversationHandler createSubConversationHandler = new CreateSubConversationHandler(this.imSdkContext, iRequestListener);
        int i = createConversationBean.inbox;
        Map<String, String> map = createConversationBean.map;
        List<CreateConversationMemberBean> list = createConversationBean.memberBeanList;
        CreateSubConversationRequestBody.Builder builder = new CreateSubConversationRequestBody.Builder();
        builder.con_id(str);
        builder.con_short_id(Long.valueOf(j));
        if (map != null) {
            builder.extra(map);
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (CreateConversationMemberBean createConversationMemberBean : list) {
                if (createConversationMemberBean.LIZ > 0) {
                    ParticipantWithProperty.Builder builder2 = new ParticipantWithProperty.Builder();
                    builder2.user_id(Long.valueOf(createConversationMemberBean.LIZ));
                    if (!TextUtils.isEmpty(createConversationMemberBean.LIZIZ)) {
                        builder2.biz_role(createConversationMemberBean.LIZIZ);
                    }
                    if (!TextUtils.isEmpty(createConversationMemberBean.LIZJ)) {
                        builder2.group_symbol(createConversationMemberBean.LIZJ);
                    }
                    arrayList.add(builder2.build());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            builder.participants_obj(arrayList);
        }
        RequestBody.Builder builder3 = new RequestBody.Builder();
        builder3.create_sub_conversation_body(builder.build());
        createSubConversationHandler.B3(i, builder3.build(), new Object[0]);
    }

    public void reportUnreadCount(int i, long j, boolean z, long j2) {
        Long l;
        Long l2;
        UnreadCountReportHandler unreadCountReportHandler = new UnreadCountReportHandler(this.imSdkContext);
        if (!unreadCountReportHandler.imSdkContext.isPigeon()) {
            long uid = unreadCountReportHandler.getUid();
            if (UnreadCountReportHandler.d == null) {
                UnreadCountReportHandler.e = unreadCountReportHandler.getUid();
                UnReadCountReportRequestBody unReadCountReportRequestBodyDecode = null;
                byte[] bytes = unreadCountReportHandler.getSPUtils().a.getBytes("unread_count_response", null);
                if (bytes != null) {
                    try {
                        unReadCountReportRequestBodyDecode = UnReadCountReportRequestBody.ADAPTER.decode(bytes);
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.unr7", "glocunr", "java/io/IOException", ProfileManager.VERSION);
                    }
                }
                UnreadCountReportHandler.d = unReadCountReportRequestBodyDecode;
            }
            UnReadCountReportRequestBody unReadCountReportRequestBody = UnreadCountReportHandler.d;
            if (unReadCountReportRequestBody != null && UnreadCountReportHandler.e == uid && (l = unReadCountReportRequestBody.total_unread_count) != null && l.longValue() == j && (l2 = UnreadCountReportHandler.d.total_display_unread_count) != null && l2.longValue() == j2) {
                unreadCountReportHandler.logi("unread not change, don't request");
                return;
            }
            UnReadCountReportRequestBody.Builder builder = new UnReadCountReportRequestBody.Builder();
            if (j != -1) {
                builder.total_unread_count(Long.valueOf(j));
            }
            builder.need_check(Boolean.valueOf(z));
            if (j2 != -1) {
                builder.total_display_unread_count(Long.valueOf(j2));
            }
            UnReadCountReportRequestBody unReadCountReportRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.unread_count_report_body(unReadCountReportRequestBodyBuild);
            RequestBody requestBodyBuild = builder2.build();
            UnreadCountReportHandler.d = unReadCountReportRequestBodyBuild;
            UnreadCountReportHandler.e = uid;
            unreadCountReportHandler.getSPUtils().a.putBytes("unread_count_response", UnReadCountReportRequestBody.ADAPTER.encode(unReadCountReportRequestBodyBuild));
            if (unreadCountReportHandler.getOptions().debuggable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report unread ");
                sb.append(unReadCountReportRequestBodyBuild);
                unreadCountReportHandler.logi(StringBuilderCache.release(sb));
            }
            unreadCountReportHandler.B3(i, requestBodyBuild, new Object[0]);
        }
    }

    public void changeMemberAlias(String str, long j, String str2, Map<String, String> map, IRequestListener<Member> iRequestListener) {
        new UpdateMemberHandler(this.imSdkContext, iRequestListener).F3(j, str, str2, map);
    }

    public void createGroupConversation(int i, List<Long> list, String str, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        new CreateConversationHandler(this.imSdkContext, iRequestListener).G3(str, i, list, map);
    }

    public void dissolveConversation(String str, boolean z, boolean z2, boolean z3, IRequestListener<String> iRequestListener) {
        new DissolveConversationHandler(this.imSdkContext, iRequestListener).F3(str, z, z2, z3);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void updateGroup(long j, int i, String str, GroupManageSettingsInfo groupManageSettingsInfo, IRequestListener<Object> iRequestListener) {
        UpdateGroupHandler updateGroupHandler = new UpdateGroupHandler(this.imSdkContext, iRequestListener);
        updateGroupHandler.F3(i, j, str);
        updateGroupHandler.g = groupManageSettingsInfo;
    }

    public void getJoinedGroupList(int i, long j, long j2, SortType sortType, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        new GetGroupConversationListHandler(this.imSdkContext, iPageRequestListener, i).F3(j, j2, sortType, null, GroupRole.OWNER);
    }

    public void getOwnedGroupList(int i, long j, long j2, SortType sortType, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        new GetGroupConversationListHandler(this.imSdkContext, iPageRequestListener, i).F3(j, j2, sortType, GroupRole.OWNER, null);
    }

    public void addMember(String str, long j, List<Long> list, Map<String, String> map, IRequestListener<List<Member>> iRequestListener) {
        AddMemberHandler addMemberHandler = new AddMemberHandler(this.imSdkContext, iRequestListener);
        addMemberHandler.d = j;
        int i = IMEnum.ConversationType.GROUP_CHAT;
        addMemberHandler.d = j;
        addMemberHandler.G3(str, j, list, i, 0, map);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void getConversationInfoByConvIdAndShortId(int i, String str, long j, int i2, IRequestListener<Conversation> iRequestListener) {
        GetConversationInfoHandler getConversationInfoHandler = new GetConversationInfoHandler(this.imSdkContext, iRequestListener);
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (getConversationInfoHandler) {
            getConversationInfoHandler.d = i;
            getConversationInfoHandler.e = str;
            getConversationInfoHandler.f = j;
            getConversationInfoHandler.g = i2;
            getConversationInfoHandler.i = true;
            getConversationInfoHandler.j = jCurrentTimeMillis;
            getConversationInfoHandler.h = 0;
            getConversationInfoHandler.J3(null, null);
        }
    }

    public void modifyMessageContent(final String str, final String str2, final String str3, final Map<String, String> map, IRequestListener<com.bytedance.im.core.model.Message> iRequestListener) {
        final ModifyMessageHandler modifyMessageHandler = new ModifyMessageHandler(this.imSdkContext, iRequestListener);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14qK
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ModifyMessageHandler modifyMessageHandler2 = modifyMessageHandler;
                String str4 = str2;
                String str5 = str3;
                String str6 = str;
                Map<String, String> map2 = map;
                modifyMessageHandler2.getClass();
                if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
                    com.bytedance.im.core.model.Message messageLLLII = modifyMessageHandler2.getIMMsgDaoDelegate().LLLII(str6, str4);
                    if (messageLLLII != null) {
                        Conversation conversation = modifyMessageHandler2.getIMConversationDaoDelegate().getConversation(messageLLLII.getConversationId());
                        if (str5 != null && messageLLLII.getContent() != null && !str5.equals(messageLLLII.getContent()) && conversation != null) {
                            String content = messageLLLII.getContent();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("modifyContent doRequest conversationId: ");
                            sb.append(conversation.getConversationId());
                            sb.append(" uuid: ");
                            sb.append(messageLLLII.getUuid());
                            sb.append(" oldContent: ");
                            sb.append(content);
                            sb.append(" newContent: ");
                            sb.append(str5);
                            modifyMessageHandler2.logi(StringBuilderCache.release(sb));
                            modifyMessageHandler2.d = conversation.getConversationId();
                            ModifyMessageExtRequestBody.Builder builder = new ModifyMessageExtRequestBody.Builder();
                            builder.message_id(Long.valueOf(messageLLLII.getMsgId()));
                            builder.message_type(Integer.valueOf(messageLLLII.getMsgType()));
                            builder.is_edited(Boolean.TRUE);
                            builder.conversation_id(messageLLLII.getConversationId());
                            builder.conversation_short_id(Long.valueOf(messageLLLII.getConversationShortId()));
                            builder.conversation_type(Integer.valueOf(messageLLLII.getConversationType()));
                            builder.content(str5);
                            builder.ticket(conversation.getTicket());
                            if (map2 != null) {
                                builder.ext(map2);
                            }
                            RequestBody.Builder builder2 = new RequestBody.Builder();
                            builder2.modify_message_ext_body(builder.build());
                            modifyMessageHandler2.C3(builder2.build(), messageLLLII.getUuid(), str5);
                        } else {
                            return null;
                        }
                    }
                    return messageLLLII;
                }
                return null;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14gT
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                ModifyMessageHandler modifyMessageHandler2 = modifyMessageHandler;
                modifyMessageHandler2.getClass();
                if (obj == null) {
                    IMError iMError = IMError.LIZIZ().LIZ;
                    iMError.LIZ = -1015;
                    iMError.LJ = "msg not exist";
                    modifyMessageHandler2.l3(iMError);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ModifyMessageHandler_modifyMessageContent", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        modifyMessageHandler.executeDB(dbTaskParams);
    }

    public void setMemberRole(String str, long j, int i, Map<String, String> map, IRequestListener<Member> iRequestListener) {
        GroupMemberHelper groupMemberHelper = getGroupMemberHelper();
        if (ImGroupMemberVersionExp.LIZ(groupMemberHelper.imSdkContext) && !groupMemberHelper.getBridge().isWsConnected()) {
            iRequestListener = new GroupMemberHelper$wrapListener$1(groupMemberHelper, str, iRequestListener);
        }
        new UpdateMemberHandler(this.imSdkContext, iRequestListener).G3(i, str, j, map);
    }

    public void addConversationBots(String str, long j, List<Long> list, Map<String, String> map, IRequestListener<List<ChatBot>> iRequestListener) {
        ConversationAddBotHandler conversationAddBotHandler = new ConversationAddBotHandler(this.imSdkContext, iRequestListener);
        int i = IMEnum.ConversationType.GROUP_CHAT;
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            ConversationAddBotsRequestBody.Builder builder = new ConversationAddBotsRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(j));
            builder.conversation_type(Integer.valueOf(i));
            builder.bots(list);
            if (map != null) {
                builder.biz_ext(map);
            }
            ConversationAddBotsRequestBody conversationAddBotsRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.conversation_add_bots_body(conversationAddBotsRequestBodyBuild);
            conversationAddBotHandler.C3(builder2.build(), str, list, Integer.valueOf(i));
        }
    }

    public void batchChangeMemberRole(String str, List<Long> list, int i, Map<String, String> map, IRequestListener<BatchUpdateConversationParticipantResponseBody> iRequestListener) {
        BatchUpdateMemberHandler batchUpdateMemberHandler = new BatchUpdateMemberHandler(this.imSdkContext, iRequestListener);
        Conversation conversation = batchUpdateMemberHandler.getConversationListModel().getConversation(str);
        if (conversation == null) {
            batchUpdateMemberHandler.k3(RequestItem.g3(batchUpdateMemberHandler.imSdkContext, -1017));
            return;
        }
        if (list != null && !list.isEmpty()) {
            BatchUpdateConversationParticipantRequestBody.Builder builder = new BatchUpdateConversationParticipantRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.participants(list);
            builder.role(Integer.valueOf(i));
            if (map != null) {
                builder.biz_ext(map);
            }
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.batch_update_conversation_participant_body(builder.build());
            batchUpdateMemberHandler.B3(conversation.getInboxType(), builder2.build(), str);
            return;
        }
        batchUpdateMemberHandler.k3(RequestItem.g3(batchUpdateMemberHandler.imSdkContext, -1015));
    }

    public void batchUpsertSettingExtForLabel(List<String> list, String str, String str2, boolean z, IRequestListener<ArrayList<Conversation>> iRequestListener) {
        BatchUpsertConversationSettingExtHandler batchUpsertConversationSettingExtHandler = new BatchUpsertConversationSettingExtHandler(this.imSdkContext, iRequestListener);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (list != null && !list.isEmpty() && str != null && str2 != null && boolValueOf != null) {
            Iterator<String> it = list.iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                Conversation conversationLJLILLLLZI = batchUpsertConversationSettingExtHandler.getConversationListModel().LJLILLLLZI(it.next(), false);
                if (conversationLJLILLLLZI != null && conversationLJLILLLLZI.getSettingInfo() != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(conversationLJLILLLLZI);
                }
            }
            batchUpsertConversationSettingExtHandler.G3(null, arrayList, str, str2, boolValueOf);
        }
    }

    public void getBlockListByConType(int i, long j, int i2, int i3, IRequestListener<BlockListInfo> iRequestListener) {
        GetBlockListHandler getBlockListHandler = new GetBlockListHandler(this.imSdkContext, iRequestListener);
        if (!getBlockListHandler.getIMClient().isLogin()) {
            getBlockListHandler.logi(", should login first");
            return;
        }
        if (i2 <= 0) {
            i2 = 50;
        }
        GetBlockListRequestBody.Builder builder = new GetBlockListRequestBody.Builder();
        builder.cursor(Long.valueOf(j));
        builder.block_type(Boolean.FALSE);
        builder.conv_type(ConversationType.fromValue(i3));
        builder.limit(Integer.valueOf(i2));
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_blocklist_body(builder.build());
        getBlockListHandler.B3(i, builder2.build(), new Object[0]);
    }

    public void getGroupConversationInfoList(int i, int i2, long j, long j2, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        GetGroupConversationListHandler getGroupConversationListHandler = new GetGroupConversationListHandler(this.imSdkContext, iPageRequestListener, i2);
        GetUserConversationListRequestBody.Builder builder = new GetUserConversationListRequestBody.Builder();
        builder.con_type(ConversationType.fromValue(i));
        builder.cursor(Long.valueOf(j));
        builder.limit(Long.valueOf(j2));
        builder.sort_type(SortType.JOIN_TIME);
        builder.member_param(getGroupConversationListHandler.getGroupMemberHelper().j3(i, "GetGroupConversationListHandlergetGroupConversationList"));
        GetUserConversationListRequestBody getUserConversationListRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_list_body(getUserConversationListRequestBodyBuild);
        getGroupConversationListHandler.B3(getGroupConversationListHandler.d, builder2.build(), new Object[0]);
    }

    public void getSpecifiedMessageList(String str, ConversationMessageListType conversationMessageListType, long j, long j2, IPageRequestListener<List<com.bytedance.im.core.model.Message>> iPageRequestListener) {
        Conversation conversation;
        if (TextUtils.isEmpty(str)) {
            iPageRequestListener.onFailure(IMError.LIZ(RequestItem.g3(this.imSdkContext, -1015)));
            return;
        }
        GetSpecifiedMsgListHandler getSpecifiedMsgListHandler = new GetSpecifiedMsgListHandler(this.imSdkContext, iPageRequestListener);
        if (!TextUtils.isEmpty(str) && (conversation = getSpecifiedMsgListHandler.getConversationListModel().getConversation(str)) != null) {
            GetConversationSpecifiedMessageListRequestBody.Builder builder = new GetConversationSpecifiedMessageListRequestBody.Builder();
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.message_list_type(conversationMessageListType);
            builder.offset(Long.valueOf(j));
            builder.count(Long.valueOf(j2));
            GetConversationSpecifiedMessageListRequestBody getConversationSpecifiedMessageListRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.get_conversation_specified_message_list_body(getConversationSpecifiedMessageListRequestBodyBuild);
            getSpecifiedMsgListHandler.B3(conversation.getInboxType(), builder2.build(), conversation.getConversationId());
        }
    }

    public void removeConversationBots(String str, long j, List<Long> list, Map<String, String> map, IRequestListener<List<ChatBot>> iRequestListener) {
        ConversationRemoveBotHandler conversationRemoveBotHandler = new ConversationRemoveBotHandler(this.imSdkContext, iRequestListener);
        int i = IMEnum.ConversationType.GROUP_CHAT;
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            ConversationRemoveBotsRequestBody.Builder builder = new ConversationRemoveBotsRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(j));
            builder.conversation_type(Integer.valueOf(i));
            builder.bots(list);
            if (map != null) {
                builder.biz_ext(map);
            }
            ConversationRemoveBotsRequestBody conversationRemoveBotsRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.conversation_remove_bots_body(conversationRemoveBotsRequestBodyBuild);
            conversationRemoveBotHandler.C3(builder2.build(), str, list, Integer.valueOf(i));
        }
    }

    public void setBlockStateByConType(int i, boolean z, List<Long> list, int i2, IRequestListener<List<Long>> iRequestListener) {
        SetBlockStateHandler setBlockStateHandler = new SetBlockStateHandler(this.imSdkContext, false, iRequestListener);
        if (list != null && !list.isEmpty()) {
            if (!setBlockStateHandler.getIMClient().isLogin()) {
                setBlockStateHandler.logi(", should login first");
                return;
            }
            SetBlocklistRequestBody.Builder builder = new SetBlocklistRequestBody.Builder();
            builder.blocklist(list);
            builder.set_block_list(Boolean.valueOf(z));
            builder.conv_type(ConversationType.fromValue(i2));
            builder.block_type(Boolean.FALSE);
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.set_blocklist_body(builder.build());
            setBlockStateHandler.B3(i, builder2.build(), list);
            return;
        }
        setBlockStateHandler.logi(", userList is empty");
    }

    public void updateConversationGroupBots(String str, long j, long j2, Map<String, String> map, IRequestListener<Boolean> iRequestListener) {
        ConversationUpdateAiDoubleUpdatePermissionHandler conversationUpdateAiDoubleUpdatePermissionHandler = new ConversationUpdateAiDoubleUpdatePermissionHandler(this.imSdkContext, iRequestListener);
        conversationUpdateAiDoubleUpdatePermissionHandler.d = str;
        conversationUpdateAiDoubleUpdatePermissionHandler.e = j2;
        conversationUpdateAiDoubleUpdatePermissionHandler.f = map;
        int i = IMEnum.ConversationType.GROUP_CHAT;
        if (j2 != 0 && !TextUtils.isEmpty(str)) {
            ConversationUpdateBotRequestBody.Builder builder = new ConversationUpdateBotRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(j));
            builder.conversation_type(Integer.valueOf(i));
            builder.bot_id(Long.valueOf(j2));
            builder.biz_ext(map);
            ConversationUpdateBotRequestBody conversationUpdateBotRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.conversation_update_bot_body(conversationUpdateBotRequestBodyBuild);
            conversationUpdateAiDoubleUpdatePermissionHandler.C3(builder2.build(), str, Long.valueOf(j), Long.valueOf(j2), map);
        }
    }

    public void setMemberSilent(BlockStatus blockStatus, String str, List<SilentMemberInfo> list, Map<String, String> map, IRequestListener<List<Long>> iRequestListener) {
        GroupMemberHelper groupMemberHelper = getGroupMemberHelper();
        if (ImGroupMemberVersionExp.LIZ(groupMemberHelper.imSdkContext) && !groupMemberHelper.getBridge().isWsConnected()) {
            iRequestListener = new GroupMemberHelper$wrapListener$1(groupMemberHelper, str, iRequestListener);
        }
        SilentMemberHandler silentMemberHandler = new SilentMemberHandler(this.imSdkContext, iRequestListener);
        if (list != null && list.size() != 0) {
            HashMap map2 = new HashMap();
            for (SilentMemberInfo silentMemberInfo : list) {
                map2.put(Long.valueOf(silentMemberInfo.getUserId()), Long.valueOf(silentMemberInfo.getSilentTime()));
            }
            Conversation conversation = silentMemberHandler.getConversationListModel().getConversation(str);
            BlockMembersRequestBody.Builder builder = new BlockMembersRequestBody.Builder();
            builder.block_status(blockStatus);
            builder.block_time(map2);
            builder.conv_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_id(str);
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            if (map != null) {
                builder.biz_ext(map);
            }
            BlockMembersRequestBody blockMembersRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.block_members_body(blockMembersRequestBodyBuild);
            silentMemberHandler.B3(conversation.getInboxType(), builder2.build(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleResponse$0(String str, long j, InterfaceC20423614p5 interfaceC20423614p5, final IMBaseHandler iMBaseHandler, RequestItem requestItem) {
        int i;
        SendMessageRequestBody sendMessageRequestBody;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMHandlerCenter_handleResponse:beginExecuteTask,taskName=");
        sb.append(str);
        sb.append(",seqId=");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        if (interfaceC20423614p5 != null) {
            interfaceC20423614p5.Y0(SystemClock.uptimeMillis());
        }
        iMBaseHandler.getClass();
        TraceStruct traceStruct = requestItem.f;
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIIJJI, SystemClock.elapsedRealtimeNanos());
        }
        if (!requestItem.p3()) {
            int i2 = requestItem.h;
            if (i2 != IMEnum.StatusCode.INVALID_TOKEN && i2 != IMEnum.StatusCode.EXPIRED_TOKEN) {
                if (i2 == IMEnum.StatusCode.INVALID_TICKET && iMBaseHandler.a == IMCMD.SEND_MESSAGE.getValue() && requestItem.d.body != null && (sendMessageRequestBody = requestItem.d.body.send_message_body) != null) {
                    iMBaseHandler.getIMHandlerCenter().getConversationInfoByConversationId(sendMessageRequestBody.conversation_id, null);
                }
            } else {
                iMBaseHandler.getBridge().onTokenInvalid(requestItem.h);
            }
            if (iMBaseHandler.isPigeon() && ((i = requestItem.h) == 155 || i == 152 || i == 153 || i == 161 || i == 154)) {
                iMBaseHandler.getBridge().onAuthError(requestItem.h);
            }
        } else {
            if (requestItem.e != null && requestItem.e.req_user_id != null && requestItem.e.req_user_id.longValue() != 0 && iMBaseHandler.getUid() != 0 && iMBaseHandler.getUid() != requestItem.e.req_user_id.longValue()) {
                if (IMCMD.SEND_MESSAGE.getValue() == requestItem.h3() && requestItem.e.body != null && requestItem.e.body.send_message_body != null && requestItem.e.body.send_message_body.status != null && SendMessageStatus.USER_NOT_IN_CONVERSATION.getValue() == requestItem.e.body.send_message_body.status.intValue()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("req_user_id maybe incorrect, response uid: ");
                    sb2.append(requestItem.e.req_user_id);
                    sb2.append(", local uid: ");
                    sb2.append(iMBaseHandler.getUid());
                    sb2.append(", CMD: ");
                    sb2.append(requestItem.h3());
                    iMBaseHandler.logi(StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("uid is incorrect, response uid: ");
                    sb3.append(requestItem.e.req_user_id);
                    sb3.append(", local uid: ");
                    sb3.append(iMBaseHandler.getUid());
                    sb3.append(", CMD: ");
                    sb3.append(requestItem.h3());
                    iMBaseHandler.logi(StringBuilderCache.release(sb3));
                    IMPerfMonitor iMPerfMonitor = iMBaseHandler.getIMPerfMonitor();
                    int iH3 = requestItem.h3();
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_response_uid_diff";
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(iH3), "imcmd");
                    teaEventMonitorBuilder.LJ(1.0f);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("IMHandlerCenter_handleResponse:endExecuteTask,taskName=");
                    sb4.append(str);
                    sb4.append(",seqId=");
                    sb4.append(j);
                    logi(StringBuilderCache.release(sb4));
                }
            }
            RetryMessageCenter retryMessageCenter = iMBaseHandler.getNetworkDetector().getRetryMessageCenter();
            if (retryMessageCenter.imSdkContext.LJIIIZ.getOptions().autoRetrySend && retryMessageCenter.imSdkContext.LJIIIZ.isLogin()) {
                synchronized (retryMessageCenter) {
                    if (retryMessageCenter.b > retryMessageCenter.h3()) {
                        retryMessageCenter.n3(retryMessageCenter.h3());
                        RetryMessageCenter$mHandler$2$1 retryMessageCenter$mHandler$2$1I3 = retryMessageCenter.i3();
                        if (retryMessageCenter$mHandler$2$1I3 != null) {
                            QmiHandler.removeMessages2(retryMessageCenter$mHandler$2$1I3, 1);
                        }
                    }
                    RetryMessageCenter$mHandler$2$1 retryMessageCenter$mHandler$2$1I32 = retryMessageCenter.i3();
                    if (retryMessageCenter$mHandler$2$1I32 != null && (!retryMessageCenter.j3().isEmpty()) && !QmiHandler.hasMessages2(retryMessageCenter$mHandler$2$1I32, 1)) {
                        retryMessageCenter$mHandler$2$1I32.sendEmptyMessageDelayed(1, retryMessageCenter.b);
                    }
                }
            }
        }
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIIL, SystemClock.elapsedRealtimeNanos());
        }
        iMBaseHandler.x3(requestItem, new Runnable(iMBaseHandler) { // from class: com.bytedance.im.core.internal.link.handler.IMBaseHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }

            public AnonymousClass1(final IMBaseHandler iMBaseHandler2) {
            }
        });
        StringBuilder sb42 = StringBuilderCache.get();
        sb42.append("IMHandlerCenter_handleResponse:endExecuteTask,taskName=");
        sb42.append(str);
        sb42.append(",seqId=");
        sb42.append(j);
        logi(StringBuilderCache.release(sb42));
    }

    public void getBlockListByConId(int i, long j, String str, long j2, int i2, IRequestListener<Boolean> iRequestListener) {
        new GetBlockStateHandler(this.imSdkContext, iRequestListener).F3(i, j, str, j2, i2, true);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IIMHandlerCenter
    public void updateGroup(long j, int i, String str, int i2, String str2, IRequestListener<Object> iRequestListener) {
        UpdateGroupHandler updateGroupHandler = new UpdateGroupHandler(this.imSdkContext, iRequestListener);
        updateGroupHandler.d = j;
        updateGroupHandler.e = i;
        updateGroupHandler.f = str;
        UpdateGroupRequestBody.Builder builder = new UpdateGroupRequestBody.Builder();
        builder.conversation_short_id(Long.valueOf(j));
        builder.type(Integer.valueOf(i));
        builder.update_value(str);
        builder.group_feature_id(Integer.valueOf(i2));
        builder.group_feature_value(str2);
        UpdateGroupRequestBody updateGroupRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.update_group_info(updateGroupRequestBodyBuild);
        updateGroupHandler.C3(builder2.build(), new Object[0]);
    }

    public void addMember(String str, long j, List<Long> list, int i, int i2, Map<String, String> map, IRequestListener<List<Member>> iRequestListener) {
        AddMemberHandler addMemberHandler = new AddMemberHandler(this.imSdkContext, iRequestListener);
        addMemberHandler.d = j;
        addMemberHandler.G3(str, j, list, i, i2, map);
    }

    public void getBlockListByConId(int i, long j, int i2, String str, long j2, int i3, IRequestListener<BlockListInfo> iRequestListener) {
        GetBlockListHandler getBlockListHandler = new GetBlockListHandler(this.imSdkContext, iRequestListener);
        if (!getBlockListHandler.getIMClient().isLogin()) {
            getBlockListHandler.logi(", should login first");
            return;
        }
        if (i2 <= 0) {
            i2 = 50;
        }
        GetBlockListRequestBody.Builder builder = new GetBlockListRequestBody.Builder();
        builder.cursor(Long.valueOf(j));
        builder.block_type(Boolean.TRUE);
        builder.conv_id(str);
        builder.conv_short_id(Long.valueOf(j2));
        builder.conv_type(ConversationType.fromValue(i3));
        builder.limit(Integer.valueOf(i2));
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_blocklist_body(builder.build());
        getBlockListHandler.B3(i, builder2.build(), new Object[0]);
    }

    public void setBlockStateByConId(int i, boolean z, List<Long> list, String str, long j, int i2, IRequestListener<List<Long>> iRequestListener) {
        SetBlockStateHandler setBlockStateHandler = new SetBlockStateHandler(this.imSdkContext, false, iRequestListener);
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            if (!setBlockStateHandler.getIMClient().isLogin()) {
                setBlockStateHandler.logi(", should login first");
                return;
            }
            SetBlocklistRequestBody.Builder builder = new SetBlocklistRequestBody.Builder();
            builder.blocklist(list);
            builder.set_block_list(Boolean.valueOf(z));
            builder.conv_id(str);
            builder.conv_short_id(Long.valueOf(j));
            builder.conv_type(ConversationType.fromValue(i2));
            builder.block_type(Boolean.TRUE);
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.set_blocklist_body(builder.build());
            setBlockStateHandler.B3(i, builder2.build(), list);
            return;
        }
        setBlockStateHandler.logi(", userList is empty");
    }

    public void markMessage(String str, long j, int i, long j2, boolean z, ActionType actionType, long j3, IRequestListener<Long> iRequestListener) {
        MarkMessageHandler markMessageHandler = new MarkMessageHandler(this.imSdkContext, iRequestListener);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid: ");
        sb.append(str);
        sb.append(", shortCid: ");
        sb.append(j);
        sb.append(", conversationType: ");
        sb.append(i);
        sb.append(", messageId: ");
        sb.append(j2);
        sb.append(", isMark: ");
        sb.append(z);
        sb.append(", actionType: ");
        sb.append(actionType);
        sb.append(", sortTime: ");
        sb.append(j3);
        markMessageHandler.logi(StringBuilderCache.release(sb));
        if (!markMessageHandler.getIMClient().isLogin()) {
            markMessageHandler.logi(", should login first");
            return;
        }
        markMessageHandler.d = str;
        MarkMessageRequestBody.Builder builder = new MarkMessageRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i));
        builder.server_message_id(Long.valueOf(j2));
        builder.do_action(Boolean.valueOf(z));
        builder.action_type(actionType);
        builder.sort_time(Long.valueOf(j3));
        MarkMessageRequestBody markMessageRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.mark_message_body(markMessageRequestBodyBuild);
        markMessageHandler.B3(0, builder2.build(), new Object[0]);
    }

    public void pullMarkMessage(String str, long j, int i, long j2, long j3, boolean z, ActionType actionType, IRequestListener<MarkMessageListModel> iRequestListener) {
        Conversation conversation;
        PullMarkMessageHandler pullMarkMessageHandler = new PullMarkMessageHandler(this.imSdkContext, iRequestListener);
        if (!pullMarkMessageHandler.getIMClient().isLogin()) {
            pullMarkMessageHandler.logi(", should login first");
            return;
        }
        PullMarkMessageRequestBody.Builder builder = new PullMarkMessageRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i));
        builder.cursor(Long.valueOf(j2));
        builder.limit(Long.valueOf(j3));
        builder.asc(Boolean.valueOf(z));
        builder.action_type(actionType);
        if ((actionType == ActionType.PIN || actionType == ActionType.UNREAD) && (conversation = pullMarkMessageHandler.getConversationListModel().getConversation(str)) != null) {
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        }
        PullMarkMessageRequestBody pullMarkMessageRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.pull_mark_message_body(pullMarkMessageRequestBodyBuild);
        pullMarkMessageHandler.B3(0, builder2.build(), new Object[0]);
    }
}
