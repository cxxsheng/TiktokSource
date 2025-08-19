package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.DissolveConversationHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.DissolveConversationRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes37.dex */
public final class DissolveConversationHandler extends IMBaseHandler<String> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public DissolveConversationHandler(IMSdkContext iMSdkContext, IRequestListener<String> iRequestListener) {
        super(IMCMD.DISSOLVE_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        String str = (String) requestItem.k3(0);
        Boolean bool = (Boolean) requestItem.k3(1);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        int iL3 = requestItem.l3();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dissolve response conversation: ");
        sb.append(str);
        sb.append(", deleteLocal: ");
        sb.append(zBooleanValue);
        sb.append(", conversationType: ");
        sb.append(iL3);
        sb.append(", isSuccess: ");
        sb.append(requestItem.p3());
        sb.append(", logId: ");
        sb.append(requestItem.LJLLI());
        logi(StringBuilderCache.release(sb));
        if (requestItem.p3()) {
            G3(zBooleanValue, str, requestItem);
            return;
        }
        final IMError iMErrorLIZ = IMError.LIZ(requestItem);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("the code is ");
        sb2.append(iMErrorLIZ.getCode());
        logi(StringBuilderCache.release(sb2));
        if (iMErrorLIZ.getCode() == 50) {
            logi("the code is 50 do handle success");
            G3(zBooleanValue, str, requestItem);
        } else {
            getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14fq
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.l3(iMErrorLIZ);
                }
            });
            IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
            iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str);
            iMEventMonitorBuilderLJI.LIZ();
        }
    }

    public final void G3(final boolean z, final String str, final RequestItem requestItem) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14fs
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                DissolveConversationHandler dissolveConversationHandler = this.a;
                boolean z2 = z;
                String str2 = str;
                if (z2) {
                    if (dissolveConversationHandler.getCommonUtil().l3()) {
                        dissolveConversationHandler.logi("db markDeleteConversation");
                        return Boolean.valueOf(dissolveConversationHandler.getIMConversationDaoDelegate().markDeleteConversation(str2));
                    }
                    dissolveConversationHandler.logi("db deleteConversation");
                    return Boolean.valueOf(dissolveConversationHandler.getIMConversationDaoDelegate().deleteConversation(str2));
                }
                dissolveConversationHandler.logi("db dissolveConversation");
                return Boolean.valueOf(dissolveConversationHandler.getIMConversationDaoDelegate().dissolveConversation(str2));
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14fr
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                DissolveConversationHandler dissolveConversationHandler = this.a;
                String str2 = str;
                boolean z2 = z;
                RequestItem requestItem2 = requestItem;
                Boolean bool = (Boolean) obj;
                dissolveConversationHandler.getClass();
                if (bool.booleanValue()) {
                    Conversation conversation = dissolveConversationHandler.getConversationListModel().getConversation(str2);
                    if (conversation != null) {
                        conversation.setDissolved(1);
                        if (z2) {
                            dissolveConversationHandler.getConversationListModel().r3(conversation, false);
                        }
                        dissolveConversationHandler.getConversationListModel().onDissolveConversation(conversation);
                    }
                    dissolveConversationHandler.n3(str2);
                } else {
                    dissolveConversationHandler.k3(RequestItem.g3(dissolveConversationHandler.imSdkContext, -3001));
                }
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, bool.booleanValue());
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                iMEventMonitorBuilderLJI.LIZ();
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("DissolveConversationHandler_handleSuccess", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    public final void F3(final String str, final boolean z, boolean z2, final boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dissolve conversation: ");
        sb.append(str);
        sb.append(", deleteLocal: ");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation == null) {
            if (z2) {
                getConversationListModel().LLJJL(str, true, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.DissolveConversationHandler.1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        DissolveConversationHandler dissolveConversationHandler = DissolveConversationHandler.this;
                        dissolveConversationHandler.k3(RequestItem.g3(dissolveConversationHandler.imSdkContext, -1017));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation2) throws NumberFormatException {
                        long j;
                        Conversation conversation3 = conversation2;
                        if (conversation3 != null) {
                            DissolveConversationHandler.this.H3(conversation3, str, z, z3);
                            return;
                        }
                        final DissolveConversationHandler dissolveConversationHandler = DissolveConversationHandler.this;
                        final String str2 = str;
                        final boolean z4 = z;
                        final boolean z5 = z3;
                        dissolveConversationHandler.getClass();
                        if (str2.contains(Constants.COLON_SEPARATOR)) {
                            dissolveConversationHandler.logi("only support group");
                            dissolveConversationHandler.getIMClient().getBusinessDepend().LIZ("DissolveConversationHandler", "pullGroup");
                            return;
                        }
                        int i = IMEnum.ConversationType.GROUP_CHAT;
                        try {
                            j = Long.parseLong(str2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.con3.dis45", "pulgr", "java/lang/Exception", ProfileManager.VERSION);
                            j = 0;
                        }
                        dissolveConversationHandler.getIMHandlerCenter().getConversationInfoByConvIdAndShortId(0, str2, j, i, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.DissolveConversationHandler.2
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                DissolveConversationHandler dissolveConversationHandler2 = DissolveConversationHandler.this;
                                dissolveConversationHandler2.k3(RequestItem.g3(dissolveConversationHandler2.imSdkContext, -1017));
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation4) {
                                Conversation conversation5 = conversation4;
                                if (conversation5 != null) {
                                    DissolveConversationHandler.this.H3(conversation5, str2, z4, z5);
                                } else {
                                    DissolveConversationHandler dissolveConversationHandler2 = DissolveConversationHandler.this;
                                    dissolveConversationHandler2.k3(RequestItem.g3(dissolveConversationHandler2.imSdkContext, -1017));
                                }
                            }
                        });
                    }
                });
                return;
            } else {
                k3(RequestItem.g3(this.imSdkContext, -1017));
                return;
            }
        }
        H3(conversation, str, z, z3);
    }

    public final void H3(Conversation conversation, String str, boolean z, boolean z2) {
        String str2;
        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
            getDelayTaskWrapperManager().a.r3(conversation.getInboxType(), str);
            if (conversation.getSubInfo() != null) {
                getDelayTaskWrapperManager().b.j3(conversation.getInboxType(), Long.valueOf(conversation.getSubInfo().getShortId()));
            }
        } else {
            getWaitChecker().s3(conversation.getInboxType(), str);
            if (conversation.getSubInfo() != null) {
                getWaitChecker().t3(conversation.getInboxType(), Long.valueOf(conversation.getSubInfo().getShortId()));
            }
        }
        DissolveConversationRequestBody.Builder builder = new DissolveConversationRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        if (z2) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        builder.dissolve_history_invisible(str2);
        DissolveConversationRequestBody dissolveConversationRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.dissolve_conversation_body(dissolveConversationRequestBodyBuild);
        B3(conversation.getInboxType(), builder2.build(), str, Boolean.valueOf(z), Integer.valueOf(conversation.getConversationType()));
    }
}
