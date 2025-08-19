package com.bytedance.im.core.internal.link.handler.conversation;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandler;
import com.bytedance.im.core.internal.link.handler.msg.PullMarkMessageHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationCheckEventUtils;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.DeleteConversationRequest;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.WaitDelConversationManager;
import com.bytedance.im.core.proto.DeleteConversationRequestBody;
import com.bytedance.im.core.proto.DeleteStrangerConversationRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DeleteConversationHandler extends IMBaseHandler<String> {
    public boolean d;
    public boolean e;
    public long f;
    public int g;
    public int h;
    public RequestBody i;
    public boolean j;
    public long k;
    public boolean l;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public DeleteConversationHandler(IMSdkContext iMSdkContext) {
        this(iMSdkContext, false, null);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.14hs] */
    public final void F3(final Conversation conversation) {
        final boolean zG3;
        if (getCommonUtil().l3() && !conversation.isStranger()) {
            zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).p3(conversation, getSPUtils().F3(conversation.getConversationId()), false);
        } else {
            ConversationCheckEventUtils conversationCheckEventUtils = getConversationCheckEventUtils();
            String cid = conversation.getConversationId();
            conversationCheckEventUtils.getClass();
            Intrinsics.checkNotNullParameter(cid, "cid");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid: ");
            sb.append(cid);
            conversationCheckEventUtils.logi(StringBuilderCache.release(sb));
            zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).g3(conversation, getSPUtils().F3(conversation.getConversationId()), false);
        }
        final ?? r2 = new ITaskCallback() { // from class: X.14hs
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                DeleteConversationHandler deleteConversationHandler = this.a;
                Conversation conversation2 = conversation;
                deleteConversationHandler.getClass();
                if (((Boolean) obj).booleanValue()) {
                    deleteConversationHandler.n3(conversation2.getConversationId());
                    deleteConversationHandler.getConversationListModel().r3(conversation2, false);
                } else {
                    deleteConversationHandler.k3(RequestItem.g3(deleteConversationHandler.imSdkContext, -3001));
                }
            }
        };
        getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14hw
            @Override // java.lang.Runnable
            public final void run() {
                r2.LLIIJI(Boolean.valueOf(zG3));
            }
        });
    }

    public final void I3(DeleteConversationRequest deleteConversationRequest) {
        if (deleteConversationRequest == null) {
            loge("retryDeleteReq, request invalid");
            return;
        }
        this.e = true;
        this.d = false;
        this.g = deleteConversationRequest.retryTimes;
        this.f = deleteConversationRequest.userDelTime;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(deleteConversationRequest.conversationId);
        sb.append(", retryTimes:");
        sb.append(this.g);
        sb.append(", userDelTime:");
        sb.append(this.f);
        logi(StringBuilderCache.release(sb));
        RequestBody.Builder builder = new RequestBody.Builder();
        builder.delete_conversation_body(deleteConversationRequest.toReqBody());
        B3(deleteConversationRequest.inboxType, builder.build(), deleteConversationRequest.conversationId);
    }

    public DeleteConversationHandler(IMSdkContext iMSdkContext, boolean z) {
        this(iMSdkContext, z, null);
    }

    public final void H3(Conversation conversation, int i) {
        int inboxType = conversation.getInboxType();
        String conversationId = conversation.getConversationId();
        ConversationSubInfo subInfo = conversation.getSubInfo();
        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
            getDelayTaskWrapperManager().a.r3(inboxType, conversationId);
            if (subInfo != null) {
                getDelayTaskWrapperManager().b.j3(inboxType, Long.valueOf(subInfo.getShortId()));
            }
        } else {
            getWaitChecker().s3(inboxType, conversationId);
            if (subInfo != null) {
                getWaitChecker().t3(inboxType, Long.valueOf(subInfo.getShortId()));
            }
        }
        this.h = inboxType;
        this.f = System.currentTimeMillis();
        DeleteConversationRequestBody.Builder builder = new DeleteConversationRequestBody.Builder();
        builder.conversation_id(conversationId);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.delete_action(Integer.valueOf(i));
        DeleteConversationRequestBody deleteConversationRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.delete_conversation_body(deleteConversationRequestBodyBuild);
        RequestBody requestBodyBuild = builder2.build();
        this.i = requestBodyBuild;
        B3(inboxType, requestBodyBuild, conversationId);
    }

    public final void G3(long j, Conversation conversation) {
        int inboxType = conversation.getInboxType();
        String conversationId = conversation.getConversationId();
        long jMax = Math.max(j, conversation.getLastMessageIndex());
        ConversationSubInfo subInfo = conversation.getSubInfo();
        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
            getDelayTaskWrapperManager().a.r3(inboxType, conversationId);
            if (subInfo != null) {
                getDelayTaskWrapperManager().b.j3(inboxType, Long.valueOf(subInfo.getShortId()));
            }
        } else {
            getWaitChecker().s3(inboxType, conversationId);
            if (subInfo != null) {
                getWaitChecker().t3(inboxType, Long.valueOf(subInfo.getShortId()));
            }
        }
        this.h = inboxType;
        this.f = System.currentTimeMillis();
        if (this.d) {
            DeleteStrangerConversationRequestBody.Builder builder = new DeleteStrangerConversationRequestBody.Builder();
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            DeleteStrangerConversationRequestBody deleteStrangerConversationRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.delete_stranger_conversation_body(deleteStrangerConversationRequestBodyBuild);
            B3(inboxType, builder2.build(), conversationId);
            return;
        }
        if (conversation.getConvUnreadCountInfo() != null) {
            conversation.getConvUnreadCountInfo().LIZ();
        }
        DeleteConversationRequestBody.Builder builder3 = new DeleteConversationRequestBody.Builder();
        builder3.conversation_id(conversationId);
        builder3.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder3.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder3.last_message_index(Long.valueOf(jMax));
        builder3.last_message_index_v2(Long.valueOf(conversation.getMaxIndexV2()));
        builder3.badge_count(Integer.valueOf(conversation.getBadgeCount()));
        builder3.mute_badge_count_infos(ConversationExtUtilKt.LJIIIIZZ(conversation, this.imSdkContext));
        ConversationUnreadCountInfo.Factory factory = ConversationUnreadCountInfo.LIZIZ;
        ConversationUnreadCountInfo convUnreadCountInfo = conversation.getConvUnreadCountInfo();
        factory.getClass();
        builder3.conv_unread_union(ConversationUnreadCountInfo.Factory.LIZIZ(convUnreadCountInfo));
        if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
            builder3.total_thread_important_badge_count(Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()));
        }
        DeleteConversationRequestBody deleteConversationRequestBodyBuild = builder3.build();
        RequestBody.Builder builder4 = new RequestBody.Builder();
        builder4.delete_conversation_body(deleteConversationRequestBodyBuild);
        RequestBody requestBodyBuild = builder4.build();
        this.i = requestBodyBuild;
        B3(inboxType, requestBodyBuild, conversationId);
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.14hu, com.bytedance.im.core.mi.MultiInstanceBaseObject] */
    /* JADX WARN: Type inference failed for: r0v57, types: [X.14hu, com.bytedance.im.core.mi.MultiInstanceBaseObject] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        Object obj;
        Object obj2;
        DeleteConversationRequestBody deleteConversationRequestBody;
        ?? r0;
        Runnable runnable2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSuccess:");
        sb.append(requestItem.p3());
        sb.append(", mStranger:");
        sb.append(this.d);
        sb.append(", mIsRetry:");
        sb.append(this.e);
        logi(StringBuilderCache.release(sb));
        final String str = (String) requestItem.k3(0);
        if (this.l) {
            return;
        }
        ConversationCheckEventUtils conversationCheckEventUtils = getConversationCheckEventUtils();
        String strLJLLI = requestItem.LJLLI();
        conversationCheckEventUtils.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cid: ");
        sb2.append(str);
        sb2.append(" logId: ");
        sb2.append(strLJLLI);
        conversationCheckEventUtils.logi(StringBuilderCache.release(sb2));
        if (!this.d && !this.j) {
            if (requestItem.p3()) {
                getSPUtils().J4(this.k, str);
            }
            WaitDelConversationManager waitDelConversationManager = getWaitDelConversationManager();
            int i = this.h;
            RequestBody requestBody = this.i;
            if (requestBody != null) {
                deleteConversationRequestBody = requestBody.delete_conversation_body;
            } else {
                deleteConversationRequestBody = null;
            }
            boolean z = this.e;
            boolean zP3 = requestItem.p3();
            waitDelConversationManager.getClass();
            if (!TextUtils.isEmpty(str)) {
                if (zP3) {
                    ?? r02 = waitDelConversationManager.c;
                    if (r02 != 0) {
                        r02.remove(str);
                    }
                } else if (!z && deleteConversationRequestBody != null && (r0 = waitDelConversationManager.c) != 0) {
                    r0.P1(i, str, deleteConversationRequestBody);
                }
                ((CopyOnWriteArrayList) waitDelConversationManager.d).remove(str);
                if (((CopyOnWriteArrayList) waitDelConversationManager.d).isEmpty() && (runnable2 = waitDelConversationManager.e) != null) {
                    runnable2.run();
                    waitDelConversationManager.e = null;
                }
            }
        } else if (!this.j) {
            if (requestItem.p3()) {
                final Conversation conversation = getConversationListModel().getConversation(str);
                if (conversation != null && !conversation.isTemp()) {
                    executeWrite("handleDeleteResponse", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14hx
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            this.a.F3(conversation);
                            return null;
                        }
                    });
                } else {
                    k3(RequestItem.g3(this.imSdkContext, -1017));
                    return;
                }
            } else {
                k3(RequestItem.g3(this.imSdkContext, -9999));
            }
        } else if (requestItem.p3()) {
            n3(str);
        } else {
            k3(RequestItem.g3(this.imSdkContext, -9999));
        }
        boolean zCanSeeTopMsg = getIMClient().getBridge().canSeeTopMsg(str);
        if (requestItem.p3() && zCanSeeTopMsg) {
            final PullMarkMessageHandlerMultiInstanceExt pullMarkMessageHandlerMultiInstanceExt = getPullMarkMessageHandlerMultiInstanceExt();
            pullMarkMessageHandlerMultiInstanceExt.getClass();
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eZ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    PullMarkMessageHandlerMultiInstanceExt pullMarkMessageHandlerMultiInstanceExt2 = pullMarkMessageHandlerMultiInstanceExt;
                    String str2 = str;
                    pullMarkMessageHandlerMultiInstanceExt2.getClass();
                    try {
                        String json = GsonUtil.getGson().toJson(new ArrayList());
                        pullMarkMessageHandlerMultiInstanceExt2.getIMConversationKvDaoDelegate().insertOrUpdateKV(str2, "top_msg_models", json);
                        return json;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.ms.pul5", "lamdelcon79", "java/lang/Throwable", ProfileManager.VERSION);
                        pullMarkMessageHandlerMultiInstanceExt2.loge(th.getMessage());
                        return null;
                    }
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14hv
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj3) {
                    PullMarkMessageHandlerMultiInstanceExt pullMarkMessageHandlerMultiInstanceExt2 = pullMarkMessageHandlerMultiInstanceExt;
                    pullMarkMessageHandlerMultiInstanceExt2.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PullMarkMessageHandler.onDeleteConversation result: ");
                    sb3.append((String) obj3);
                    pullMarkMessageHandlerMultiInstanceExt2.logi(StringBuilderCache.release(sb3));
                }
            };
            if (pullMarkMessageHandlerMultiInstanceExt.enableKVSplit()) {
                pullMarkMessageHandlerMultiInstanceExt.writeKvDB("PullMarkMessageHandlerMultiInstanceExt_onDeleteConversation", DbExePriority.NORMAL, iTaskRunnable, iTaskCallback);
            } else {
                DbTaskParams dbTaskParams = new DbTaskParams("PullMarkMessageHandlerMultiInstanceExt_onDeleteConversation", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                dbTaskParams.LJFF = iTaskCallback;
                pullMarkMessageHandlerMultiInstanceExt.executeDB(dbTaskParams);
            }
        }
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        boolean z2 = this.d;
        boolean z3 = this.e;
        int i2 = this.g;
        long j = this.f;
        boolean zP32 = requestItem.p3();
        IMError iMErrorLIZ = IMError.LIZ(requestItem);
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_delete_conversation";
        teaEventMonitorBuilder.LIZ(str, "conversation_id");
        String str2 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "is_stranger");
        if (!z3) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj2, "is_retry");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "retry_cnt");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "del_time");
        if (!zP32) {
            str2 = "0";
        }
        teaEventMonitorBuilder.LIZ(str2, "is_success");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(iMPerfMonitor.getIMClient().getBridge().isNetAvailable() ? 1 : 0), "is_net_available");
        if (!zP32) {
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iMErrorLIZ.getCode()), "error_code");
            teaEventMonitorBuilder.LIZ(iMErrorLIZ.getLogId(), "log_id");
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DeleteConversationHandler(IMSdkContext iMSdkContext, boolean z, IRequestListener<String> iRequestListener) {
        IMCMD imcmd;
        if (z) {
            imcmd = IMCMD.DELETE_STRANGER_CONVERSATION;
        } else {
            imcmd = IMCMD.MARK_CONVERSATION_DELETE;
        }
        super(imcmd.getValue(), iMSdkContext, iRequestListener);
        this.d = z;
    }
}
