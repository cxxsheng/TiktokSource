package com.bytedance.im.core.internal.link.handler.conversation;

import android.util.Pair;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.LeaveConversationHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ConversationLeaveRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.DeleteConversationUtil;

/* loaded from: classes37.dex */
public final class LeaveConversationHandler extends IMBaseHandler<String> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public LeaveConversationHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.LEAVE_CONVERSATION.getValue(), iMSdkContext);
    }

    public LeaveConversationHandler(IMSdkContext iMSdkContext, IRequestListener<String> iRequestListener) {
        super(IMCMD.LEAVE_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    public final long G3(String str, boolean z) {
        Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation == null) {
            l3(IMError.LIZ(RequestItem.g3(this.imSdkContext, -1017)));
            return 0L;
        }
        ConversationLeaveRequestBody.Builder builder = new ConversationLeaveRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        ConversationLeaveRequestBody conversationLeaveRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.leave_conversation_body(conversationLeaveRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str, Boolean.valueOf(z), Integer.valueOf(conversation.getConversationType()));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        String str = (String) requestItem.k3(0);
        Boolean bool = (Boolean) requestItem.k3(1);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        requestItem.l3();
        if (requestItem.p3()) {
            F3(str, zBooleanValue, requestItem, runnable);
            return;
        }
        final IMError iMErrorLIZ = IMError.LIZ(requestItem);
        if (iMErrorLIZ.getCode() == 50) {
            logi("the code is 50and  do backup ");
            F3(str, zBooleanValue, requestItem, runnable);
            IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            int code = iMErrorLIZ.getCode();
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_leave_conversation_not_existed";
            teaEventMonitorBuilder.LIZ(str, "conversation_id");
            teaEventMonitorBuilder.LIZ(String.valueOf(code), "error_code");
            teaEventMonitorBuilder.LJ(1.0f);
        } else {
            getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14i1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.l3(iMErrorLIZ);
                }
            });
            k3(requestItem);
        }
        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str);
        iMEventMonitorBuilderLJI.LIZ();
    }

    public final void F3(final String str, final boolean z, final RequestItem requestItem, final Runnable runnable) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14hp
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeaveConversationHandler leaveConversationHandler = this.a;
                String str2 = str;
                Conversation conversation = leaveConversationHandler.getIMConversationDaoDelegate().getConversation(str2);
                if (conversation != null) {
                    conversation.setIsMember(false);
                }
                long maxIndexV1 = leaveConversationHandler.getIMMsgDaoDelegate().getMaxIndexV1(str2);
                leaveConversationHandler.getIMConversationDaoDelegate().leaveConversation(str2);
                if (leaveConversationHandler.getCommonUtil().l3()) {
                    ((DeleteConversationUtil) leaveConversationHandler.getInstance(DeleteConversationUtil.class)).p3(conversation, maxIndexV1, false);
                } else {
                    ((DeleteConversationUtil) leaveConversationHandler.getInstance(DeleteConversationUtil.class)).g3(conversation, maxIndexV1, false);
                }
                return new Pair(Boolean.TRUE, new Pair(Long.valueOf(maxIndexV1), conversation));
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14hr
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                LeaveConversationHandler leaveConversationHandler = this.a;
                boolean z2 = z;
                String str2 = str;
                Runnable runnable2 = runnable;
                RequestItem requestItem2 = requestItem;
                Pair pair = (Pair) obj;
                leaveConversationHandler.getClass();
                if (((Boolean) pair.first).booleanValue()) {
                    Conversation conversation = (Conversation) ((Pair) pair.second).second;
                    leaveConversationHandler.getConversationListModel().r3(conversation, false);
                    if (conversation != null && z2) {
                        new DeleteConversationHandler(leaveConversationHandler.imSdkContext).G3(((Long) ((Pair) pair.second).first).longValue(), conversation);
                    }
                    leaveConversationHandler.n3(str2);
                }
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                iMEventMonitorBuilderLJI.LIZ();
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("LeaveConversationHandler_handleSuccess", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }
}
