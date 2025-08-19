package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20383414ib;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.GetSubConversationRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.SubConversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes37.dex */
public class GetSubConversationInfoHandler extends IMBaseHandler<ConversationSubInfo> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.GetSubConversationInfoHandler$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;
        public final /* synthetic */ int d;

        @Override // java.lang.Runnable
        public final void run() {
            GetSubConversationRequestBody.Builder builder = new GetSubConversationRequestBody.Builder();
            builder.con_id(this.a);
            builder.con_short_id(Long.valueOf(this.b));
            builder.sub_con_short_id(Long.valueOf(this.c));
            GetSubConversationRequestBody getSubConversationRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.get_sub_conversation_body(getSubConversationRequestBodyBuild);
            GetSubConversationInfoHandler.this.B3(this.d, builder2.build(), Long.valueOf(this.c));
            GetSubConversationInfoHandler.this.getTaskCheckerManager().f7857m.LIZ(Long.valueOf(this.c));
        }

        public AnonymousClass3(String str, long j, long j2, int i) {
            this.a = str;
            this.b = j;
            this.c = j2;
            this.d = i;
        }
    }

    public GetSubConversationInfoHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_SUB_CONVERSATION.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_sub_conversation_body != null && requestItem.e.body.get_sub_conversation_body.sub_conversation != null) {
            return true;
        }
        return false;
    }

    public GetSubConversationInfoHandler(IMSdkContext iMSdkContext, IRequestListener<ConversationSubInfo> iRequestListener) {
        super(IMCMD.GET_SUB_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, final Runnable runnable) {
        long jLongValue;
        final int iIntValue = requestItem.d.inbox_type.intValue();
        Object[] objArr = requestItem.c;
        if (objArr.length != 0) {
            jLongValue = ((Long) objArr[0]).longValue();
        } else {
            jLongValue = 0;
        }
        getTaskCheckerManager().f7857m.LIZLLL(Long.valueOf(jLongValue));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get ConversationSubInfo finish: ");
        sb.append(jLongValue);
        logw(StringBuilderCache.release(sb));
        if (requestItem.p3() && z3(requestItem)) {
            final SubConversation subConversation = requestItem.e.body.get_sub_conversation_body.sub_conversation;
            execute("GetSubConversationInfoHandler_handleResponse", new ITaskRunnable<ConversationSubInfo>() { // from class: com.bytedance.im.core.internal.link.handler.GetSubConversationInfoHandler.1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final ConversationSubInfo LJLJLLL() {
                    return GetSubConversationInfoHandler.F3(GetSubConversationInfoHandler.this.imSdkContext, subConversation, "GetSubConversationInfoHandler_handleResponse");
                }
            }, new ITaskCallback<ConversationSubInfo>() { // from class: com.bytedance.im.core.internal.link.handler.GetSubConversationInfoHandler.2
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(ConversationSubInfo conversationSubInfo) {
                    Boolean bool;
                    final ConversationSubInfo conversationSubInfo2 = conversationSubInfo;
                    if (conversationSubInfo2 != null) {
                        GetSubConversationInfoHandler.this.imSdkContext.LJIIIZ().LJIILL().l3(conversationSubInfo2.getParentConversationId(), new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.GetSubConversationInfoHandler.2.1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                GetSubConversationInfoHandler.this.loge("GetSubConversationInfoHandler getConversationAsync error");
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                Conversation conversation2 = conversation;
                                if (conversation2 == null) {
                                    GetSubConversationInfoHandler.this.loge("GetSubConversationInfoHandler getConversationAsync result is null");
                                    return;
                                }
                                if (conversation2.getSubInfo() == null || conversationSubInfo2.getShortId() != conversation2.getSubInfo().getShortId()) {
                                    return;
                                }
                                ConversationListModel conversationListModel = GetSubConversationInfoHandler.this.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withOldReason(17);
                                builder.from("GetSubConversationInfoHandler_onSuccess");
                                builder.withConversation(conversation2);
                                conversationListModel.k1(builder.build());
                            }
                        });
                        ParticipantsPage participantsPage = subConversation.first_page_participants;
                        if (participantsPage != null && (bool = participantsPage.has_more) != null && bool.booleanValue()) {
                            new LoadMemberForSubConversationHandler(GetSubConversationInfoHandler.this.imSdkContext).G3(conversationSubInfo2);
                        }
                        if (ImSdkWaitCheckerOptAB.LIZ(GetSubConversationInfoHandler.this.imSdkContext)) {
                            GetSubConversationInfoHandler.this.getDelayTaskWrapperManager().b.j3(iIntValue, Long.valueOf(conversationSubInfo2.getShortId()));
                        } else {
                            GetSubConversationInfoHandler.this.getWaitChecker().t3(iIntValue, Long.valueOf(conversationSubInfo2.getShortId()));
                        }
                        GetSubConversationInfoHandler.this.n3(conversationSubInfo2);
                    } else {
                        GetSubConversationInfoHandler getSubConversationInfoHandler = GetSubConversationInfoHandler.this;
                        getSubConversationInfoHandler.k3(RequestItem.g3(getSubConversationInfoHandler.imSdkContext, -3001));
                    }
                    runnable.run();
                }
            });
        } else {
            k3(requestItem);
        }
    }

    public static ConversationSubInfo F3(IMSdkContext iMSdkContext, SubConversation subConversation, String str) {
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        int iIntValue;
        long createTime;
        long createTime2;
        ISQLiteDatabase iSQLiteDatabase = null;
        if (subConversation == null) {
            iMSdkContext.getIMLogInternal().e("fail to save ConversationSubInfo!, subConversation is NULL!", new Exception());
            return null;
        }
        try {
            IMLogInternal iMLogInternal = iMSdkContext.getIMLogInternal();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveSingleConversationSubInfo subConId:");
            sb.append(subConversation.sub_con_id);
            sb.append("from: ");
            sb.append(str);
            iMLogInternal.i(StringBuilderCache.release(sb));
            iSQLiteDatabaseStartTransaction = iMSdkContext.getIMDBProxy().startTransaction("saveSingleConversationSubInfo");
            try {
                ConversationSubInfo conversationSubInfo = iMSdkContext.LJIIIZ().LJIILJJIL().get(subConversation.sub_con_short_id.longValue());
                iMSdkContext.LJIIIZ().LJII().deleteConversation(subConversation.sub_con_id);
                InterfaceC20383414ib interfaceC20383414ibLJII = iMSdkContext.LJIIIZ().LJII();
                String str2 = subConversation.sub_con_id;
                Integer num = subConversation.conversation_type;
                if (num == null) {
                    iIntValue = IMEnum.ConversationType.BC_SUB_CONVERSATION;
                } else {
                    iIntValue = num.intValue();
                }
                interfaceC20383414ibLJII.insertOrUpdateMember(str2, iIntValue, iMSdkContext.LIZLLL().p3(subConversation.sub_con_id, subConversation.first_page_participants.participants, null));
                ConversationSubInfo conversationSubInfoG3 = iMSdkContext.LIZLLL().g3(conversationSubInfo, subConversation);
                try {
                    if (iMSdkContext.LJIIIZ().LJIILJJIL().insertOrUpdate(conversationSubInfoG3)) {
                        Conversation conversation = iMSdkContext.LJIIIZ().LJIJ().getConversation(subConversation.parent_con_id);
                        try {
                            if (conversation != null) {
                                if (conversation.getSubInfo() == null) {
                                    createTime2 = 0;
                                } else {
                                    createTime2 = conversation.getSubInfo().getCreateTime();
                                }
                                long createTime3 = conversationSubInfoG3.getCreateTime();
                                IMLogInternal iMLogInternal2 = iMSdkContext.getIMLogInternal();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("saveSingleConversationSubInfo saveDB");
                                sb2.append(subConversation.sub_con_id);
                                sb2.append("from: ");
                                sb2.append(str);
                                sb2.append(" createTimeOnParent: ");
                                sb2.append(createTime2);
                                sb2.append(" createTimeOnSub: ");
                                sb2.append(createTime3);
                                iMLogInternal2.i(StringBuilderCache.release(sb2));
                                if (conversation.getSubInfo() == null || createTime2 <= createTime3) {
                                    iMSdkContext.LJIIIZ().LJIJ().updateSubConversationShortId(conversation.getConversationId(), conversationSubInfoG3.getShortId());
                                    conversation.setSubInfo(conversationSubInfoG3);
                                }
                            } else {
                                IMLogInternal iMLogInternal3 = iMSdkContext.getIMLogInternal();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("saveSingleConversationSubInfo saveDB: db Conv Is NULL!");
                                sb3.append(subConversation.sub_con_id);
                                sb3.append("from: ");
                                sb3.append(str);
                                iMLogInternal3.i(StringBuilderCache.release(sb3));
                            }
                            Conversation conversationI3 = iMSdkContext.LJIIIZ().LJIILL().i3(subConversation.parent_con_id);
                            if (conversationI3 != null) {
                                if (conversationI3.getSubInfo() == null) {
                                    createTime = 0;
                                } else {
                                    createTime = conversationI3.getSubInfo().getCreateTime();
                                }
                                long createTime4 = conversationSubInfoG3.getCreateTime();
                                IMLogInternal iMLogInternal4 = iMSdkContext.getIMLogInternal();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("saveSingleConversationSubInfo saveMemory");
                                sb4.append(subConversation.sub_con_id);
                                sb4.append("from: ");
                                sb4.append(str);
                                sb4.append(" createTimeOnParent: ");
                                sb4.append(createTime);
                                sb4.append(" createTimeOnSub: ");
                                sb4.append(createTime4);
                                iMLogInternal4.i(StringBuilderCache.release(sb4));
                                if (conversationI3.getSubInfo() == null || createTime <= createTime4) {
                                    conversationI3.setSubInfo(conversationSubInfoG3);
                                }
                            } else {
                                IMLogInternal iMLogInternal5 = iMSdkContext.getIMLogInternal();
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("saveSingleConversationSubInfo saveMemory: memory Conv Is NULL!");
                                sb5.append(subConversation.sub_con_id);
                                sb5.append("from: ");
                                sb5.append(str);
                                iMLogInternal5.i(StringBuilderCache.release(sb5));
                            }
                        } catch (Throwable th) {
                            th = th;
                            iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                            iMSdkContext.getIMDBProxy().endTransaction2(iSQLiteDatabase, "saveSingleConversationSubInfo", false);
                            throw th;
                        }
                    } else {
                        try {
                            iMSdkContext.getIMLogInternal().e("fail to save ConversationSubInfo!", new Exception());
                            conversationSubInfoG3 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                            iMSdkContext.getIMDBProxy().endTransaction2(iSQLiteDatabase, "saveSingleConversationSubInfo", false);
                            throw th;
                        }
                    }
                    iMSdkContext.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "saveSingleConversationSubInfo", true);
                    return conversationSubInfoG3;
                } catch (Exception e) {
                    e = e;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.get73", "sasincon3subi", "java/lang/Exception", ProfileManager.VERSION);
                        iMSdkContext.getIMLogInternal().e("GetConversationInfoHandler saveSingleConversation", e);
                        iMSdkContext.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "saveSingleConversationSubInfo", false);
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                        iMSdkContext.getIMDBProxy().endTransaction2(iSQLiteDatabase, "saveSingleConversationSubInfo", false);
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e3) {
            e = e3;
            iSQLiteDatabaseStartTransaction = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
