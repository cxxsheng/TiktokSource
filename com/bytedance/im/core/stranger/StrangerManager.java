package com.bytedance.im.core.stranger;

import X.C20413414nR;
import X.InterfaceC1865540yXN;
import X.InterfaceC1865550yXO;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IStrangerListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.BatchMarkConversationReadRequestBody;
import com.bytedance.im.core.proto.DeleteStrangerAllConversationRequestBody;
import com.bytedance.im.core.proto.GetStrangerMessagesRequestBody;
import com.bytedance.im.core.proto.MarkConversationReadRequestBody;
import com.bytedance.im.core.proto.MarkStrangerAllConversationReadRequestBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.im.core.stranger.handler.DeleteAllStrangerConversationsHandler;
import com.bytedance.im.core.stranger.handler.MarkAllStrangerBoxConversationReadHandler;
import com.bytedance.im.core.stranger.handler.MarkAllStrangerConversationsReadHandler;
import com.bytedance.im.core.stranger.handler.StrangerMsgHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class StrangerManager extends MultiInstanceBaseObject implements InterfaceC1865540yXN {
    public List<IStrangerListModel> a;
    public InterfaceC1865550yXO b;
    public boolean c;
    public final LruCache<String, Conversation> d;
    public final Set<String> e;

    @Override // X.InterfaceC1865540yXN
    public final void A2() {
        logi("unregisterStrangerBoxObserver");
        this.b = null;
    }

    @Override // X.InterfaceC1865540yXN
    public final boolean LJLJJLL() {
        if (!getIMClient().getOptions().enableStranger) {
            return true;
        }
        return this.c;
    }

    @Override // X.InterfaceC1865540yXN
    public final void LLJLL() {
        if (!getIMClient().getOptions().enableStranger) {
            logi("refreshStrangerBox_ignore, it is PIGEON");
        } else {
            g3(new Runnable() { // from class: X.14k6
                @Override // java.lang.Runnable
                public final void run() {
                    final StrangerManager strangerManager = this.a;
                    if (!strangerManager.c) {
                        strangerManager.c = true;
                    }
                    if (strangerManager.getIMClient().getOptions().enableStranger) {
                        strangerManager.logi("refreshStrangerBoxLocal");
                        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14k0
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                return strangerManager.getIMConversationDaoDelegate().getStrangerBox(0);
                            }
                        };
                        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kB
                            /* JADX WARN: Removed duplicated region for block: B:20:0x0103  */
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LLIIJI(java.lang.Object r10) {
                                /*
                                    Method dump skipped, instructions count: 367
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C20393214kB.LLIIJI(java.lang.Object):void");
                            }
                        };
                        DbTaskParams dbTaskParams = new DbTaskParams("StrangerManager_refreshStrangerBoxLocal", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
                        dbTaskParams.LJFF = iTaskCallback;
                        strangerManager.executeDB(dbTaskParams);
                    }
                }
            });
        }
    }

    public final void Y3() {
        logi("onDeleteAllConversation");
        if (!getIMClient().getOptions().enableStranger) {
            return;
        }
        this.d.evictAll();
        if (this.a != null) {
            for (int i = 0; i < this.a.size(); i++) {
                this.a.get(i).Y3();
            }
        }
        LLJLL();
    }

    public final void reset() {
        List<IStrangerListModel> list;
        logi("reset");
        ((CopyOnWriteArraySet) this.e).clear();
        this.d.evictAll();
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZ(context, "im_sdk_reuse_im_sdk_client", false, false) && (list = this.a) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                IStrangerListModel iStrangerListModel = (IStrangerListModel) it.next();
                if (iStrangerListModel != null) {
                    iStrangerListModel.reset();
                }
            }
        }
    }

    @Override // X.InterfaceC1865540yXN
    public final void U2(InterfaceC1865550yXO interfaceC1865550yXO) {
        logi("registerStrangerBoxObserver");
        this.b = interfaceC1865550yXO;
    }

    /* renamed from: com.bytedance.im.core.stranger.StrangerManager$5, reason: invalid class name */
    public class AnonymousClass5 implements IRequestListener<Conversation> {
        public final /* synthetic */ IRequestListener a;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            StrangerManager.this.loge("moveOutConversation", "upsertStrangerBoxSettingExt failure");
            this.a.onFailure(iMError);
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(Conversation conversation) {
            final Conversation conversation2 = conversation;
            StrangerManager.this.logi("moveOutConversation", "upsertStrangerBoxSettingExt success");
            final StrangerManager strangerManager = StrangerManager.this;
            final IRequestListener iRequestListener = this.a;
            if (!strangerManager.getIMClient().getOptions().enableStranger) {
                iRequestListener.onSuccess(null);
            } else {
                final String conversationId = conversation2.getConversationId();
                strangerManager.execute("StrangerManager_afterMoveOutConversation", new C20413414nR(), new ITaskCallback() { // from class: X.14ll
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        StrangerManager strangerManager2 = strangerManager;
                        Conversation conversation3 = conversation2;
                        String str = conversationId;
                        IRequestListener iRequestListener2 = iRequestListener;
                        strangerManager2.getClass();
                        conversation3.setInStrangerBox(false);
                        strangerManager2.getConversationListModel().a.put(str, conversation3);
                        strangerManager2.LJJJLL(conversation3);
                        iRequestListener2.onSuccess(conversation3);
                    }
                });
            }
        }

        public AnonymousClass5(IRequestListener iRequestListener) {
            this.a = iRequestListener;
        }
    }

    public StrangerManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.d = new LruCache<>(getIMClient().getOptions().strangerConversationLruSize);
        this.e = new CopyOnWriteArraySet();
    }

    public static boolean l3(MessageBody messageBody) {
        if (messageBody != null && messageBody.message_type.intValue() == MessageType.MESSAGE_TYPE_MODE_CHANGE.getValue()) {
            return true;
        }
        return false;
    }

    public final Conversation getConversation(String str) {
        if (!getIMClient().getOptions().enableStranger || TextUtils.isEmpty(str)) {
            return null;
        }
        Conversation conversationI3 = this.d.get(str);
        if (conversationI3 == null && this.a != null && (conversationI3 = i3(str)) != null) {
            this.d.put(str, conversationI3);
        }
        return conversationI3;
    }

    public final Conversation i3(String str) {
        if (this.a == null) {
            return null;
        }
        for (int i = 0; i < this.a.size(); i++) {
            Conversation conversation = this.a.get(i).getConversation(str);
            if (conversation != null) {
                return conversation;
            }
        }
        return null;
    }

    public final void Jh(Conversation conversation) {
        String conversationId;
        if (!getIMClient().getOptions().enableStranger) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMemoryConversation:");
        if (conversation == null) {
            conversationId = null;
        } else {
            conversationId = conversation.getConversationId();
        }
        sb.append(conversationId);
        logi(StringBuilderCache.release(sb));
        if (conversation != null) {
            this.d.put(conversation.getConversationId(), conversation);
        }
        if (this.a != null) {
            for (int i = 0; i < this.a.size(); i++) {
                this.a.get(i).Jh(conversation);
            }
        }
    }

    @Override // X.InterfaceC1865540yXN
    public final void LLILII(final IRequestListener<Boolean> iRequestListener) {
        logi("deleteStrangerBox", "delete StrangerBox");
        if (!getIMClient().getOptions().enableStranger) {
            iRequestListener.onSuccess(Boolean.TRUE);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SPUtils sPUtils = getSPUtils();
        sPUtils.a.putLong(sPUtils.f4("stranger_box_delete_time"), Long.valueOf(jCurrentTimeMillis));
        logi("deleteAllConversation");
        if (!getIMClient().getOptions().enableStranger) {
            iRequestListener.onSuccess(Boolean.TRUE);
        } else {
            executeDB(new DbTaskParams("StrangerManager_deleteAllConversation", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14kD
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final StrangerManager strangerManager = this.a;
                    final IRequestListener iRequestListener2 = iRequestListener;
                    strangerManager.getIMConversationDaoDelegate().deleteAllStranger(0);
                    DeleteAllStrangerConversationsHandler deleteAllStrangerConversationsHandler = new DeleteAllStrangerConversationsHandler(strangerManager.imSdkContext, new IRequestListener<Boolean>() { // from class: com.bytedance.im.core.stranger.StrangerManager.2
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            StrangerManager.this.loge("deleteAllConversation onFailure");
                            StrangerManager.this.Y3();
                            IRequestListener iRequestListener3 = iRequestListener2;
                            if (iRequestListener3 != null) {
                                iRequestListener3.onFailure(iMError);
                            }
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Boolean bool) {
                            StrangerManager.this.logi("onSuccess");
                            StrangerManager.this.Y3();
                            IRequestListener iRequestListener3 = iRequestListener2;
                            if (iRequestListener3 != null) {
                                iRequestListener3.onSuccess(bool);
                            }
                        }
                    });
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inbox:");
                    sb.append(0);
                    deleteAllStrangerConversationsHandler.logi(StringBuilderCache.release(sb));
                    DeleteStrangerAllConversationRequestBody deleteStrangerAllConversationRequestBodyBuild = new DeleteStrangerAllConversationRequestBody.Builder().build();
                    RequestBody.Builder builder = new RequestBody.Builder();
                    builder.delete_stranger_all_conversation_body(deleteStrangerAllConversationRequestBodyBuild);
                    deleteAllStrangerConversationsHandler.B3(0, builder.build(), new Object[0]);
                    return Boolean.TRUE;
                }
            }));
        }
    }

    public final void g3(final Runnable runnable) {
        if (!getIMClient().getOptions().enableStranger) {
            runnable.run();
            return;
        }
        boolean zX3 = getSPUtils().X3();
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (zX3 != (!context.isPigeon())) {
            logi("checkMigrate true");
            execute("StrangerManager_afterMigrateCheck", new ITaskRunnable<Object>() { // from class: com.bytedance.im.core.stranger.StrangerManager.3
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final StrangerManager strangerManager = StrangerManager.this;
                    boolean zX32 = strangerManager.getSPUtils().X3();
                    IMSdkContext context2 = strangerManager.imSdkContext;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    boolean z = !context2.isPigeon();
                    if (!zX32) {
                        if (z) {
                            strangerManager.logi("from old to new");
                            SPUtils sPUtils = strangerManager.getSPUtils();
                            sPUtils.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("IMSDK_SPUtils setStrangerSync:");
                            sb.append(true);
                            sPUtils.logi(StringBuilderCache.release(sb));
                            sPUtils.a.putBoolean("opt_stranger_sync", true);
                            return null;
                        }
                        return null;
                    }
                    if (z) {
                        return null;
                    }
                    strangerManager.logi("from new to old");
                    if (strangerManager.getIMClient().getOptions().enableStranger) {
                        strangerManager.logi("deleteAllStrangerLocalConversation");
                        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14kC
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                return Boolean.valueOf(strangerManager.getIMConversationDaoDelegate().deleteAllStranger(0));
                            }
                        };
                        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kF
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj) {
                                strangerManager.Y3();
                            }
                        };
                        DbTaskParams dbTaskParams = new DbTaskParams("StrangerManager_deleteAllLocalConversation", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
                        dbTaskParams.LJFF = iTaskCallback;
                        strangerManager.executeDB(dbTaskParams);
                    }
                    strangerManager.getSPUtils().S4(0L);
                    strangerManager.getSPUtils().R4(0L);
                    SPUtils sPUtils2 = strangerManager.getSPUtils();
                    sPUtils2.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("IMSDK_SPUtils setStrangerSync:");
                    sb2.append(false);
                    sPUtils2.logi(StringBuilderCache.release(sb2));
                    sPUtils2.a.putBoolean("opt_stranger_sync", false);
                    return null;
                }
            }, new ITaskCallback<Object>(this) { // from class: com.bytedance.im.core.stranger.StrangerManager.4
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    runnable.run();
                }
            }, getExecutorFactory().I0());
        } else {
            logi("false");
            runnable.run();
        }
    }

    public final void m3(String str) {
        if (!getIMClient().getOptions().enableStranger) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStrangerTransferred:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        ((CopyOnWriteArraySet) this.e).remove(str);
        if (this.a != null) {
            if (getIMClient().getOptions().creatorChatOptExpVal != 0) {
                return;
            }
            for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
                ((IStrangerListModel) ((ArrayList) this.a).get(i)).Nh(str);
            }
        }
    }

    public final void LJJJLL(Conversation conversation) {
        String conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeleteConversation:");
        if (conversation == null) {
            conversationId = null;
        } else {
            conversationId = conversation.getConversationId();
        }
        sb.append(conversationId);
        logi(StringBuilderCache.release(sb));
        if (!getIMClient().getOptions().enableStranger) {
            return;
        }
        if (conversation != null) {
            if (this.d.get(conversation.getConversationId()) == null && (this.a == null || i3(conversation.getConversationId()) == null)) {
                if (!ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                    logi("conversation is not in stranger box");
                    LLJLL();
                    return;
                }
                return;
            }
            this.d.remove(conversation.getConversationId());
        }
        if (this.a != null) {
            for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
                ((IStrangerListModel) ((ArrayList) this.a).get(i)).LJJJLL(conversation);
            }
        }
        LLJLL();
    }

    public final synchronized void k3(int i, MessageBody messageBody) {
        if (!getIMClient().getOptions().enableStranger) {
            return;
        }
        if (messageBody != null) {
            String str = messageBody.conversation_id;
            j3(i, messageBody.conversation_type.intValue(), messageBody.conversation_short_id.longValue(), messageBody, str);
            getCmdMsgIntegrityManager().l3(messageBody, true);
            getCmdMsgIntegrityManager().h3(i, messageBody, null, new CmdResult(true, false, ""), 0);
            Long l = messageBody.cmd_message_index;
            if (l != null) {
                getCmdVersionRangeManager().g3(Long.valueOf(l.longValue() - 1), l, Long.valueOf(l.longValue() + 1));
            }
        }
    }

    @Override // X.InterfaceC1865540yXN
    public final void b(boolean z, IRequestListener iRequestListener) {
        long maxIndexV2;
        logi("markAllRead");
        if (!getIMClient().getOptions().enableStranger) {
            iRequestListener.onSuccess(Boolean.TRUE);
            logi("markAllRead_ignore, it is PIGEON");
            return;
        }
        MarkAllStrangerConversationsReadHandler markAllStrangerConversationsReadHandler = new MarkAllStrangerConversationsReadHandler(this.imSdkContext, iRequestListener);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete, inbox:");
        sb.append(0);
        markAllStrangerConversationsReadHandler.logi(StringBuilderCache.release(sb));
        MarkStrangerAllConversationReadRequestBody markStrangerAllConversationReadRequestBodyBuild = new MarkStrangerAllConversationReadRequestBody.Builder().build();
        RequestBody.Builder builder = new RequestBody.Builder();
        builder.mark_stranger_all_conversation_read_body(markStrangerAllConversationReadRequestBodyBuild);
        markAllStrangerConversationsReadHandler.B3(0, builder.build(), new Object[0]);
        final MarkAllStrangerBoxConversationReadHandler markAllStrangerBoxConversationReadHandler = new MarkAllStrangerBoxConversationReadHandler(this.imSdkContext);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14io
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() throws Throwable {
                ISQLiteDatabase iSQLiteDatabaseG3;
                MarkAllStrangerBoxConversationReadHandler markAllStrangerBoxConversationReadHandler2 = markAllStrangerBoxConversationReadHandler;
                List<Conversation> listL1 = markAllStrangerBoxConversationReadHandler2.getIMConversationDaoDelegate().l1();
                ArrayList arrayList = new ArrayList();
                ISQLiteDatabase iSQLiteDatabase = null;
                if (listL1.isEmpty()) {
                    return null;
                }
                try {
                    try {
                        iSQLiteDatabaseG3 = markAllStrangerBoxConversationReadHandler2.getTransactionDelegate().g3("markAllStrangerBoxNormalConversation.markAll");
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    iSQLiteDatabaseG3 = iSQLiteDatabase;
                }
                try {
                    ArrayList arrayList2 = new ArrayList();
                    for (Conversation conversation : listL1) {
                        if (conversation != null && (conversation.getLastMessageIndex() > conversation.getReadIndex() || conversation.getUnreadCount() != 0)) {
                            conversation.setUnreadCount(0L);
                            conversation.setBizUnreadCount(0L);
                            conversation.setReadIndex(conversation.getLastMessageIndex());
                            conversation.setReadIndexV2(conversation.getMaxIndexV2());
                            conversation.setReadBadgeCount(conversation.getBadgeCount());
                            conversation.setUnreadSelfMentionedMessages(null);
                            conversation.setUnreadGroupOwnerMessages(null);
                            conversation.setB2cInfoMessage(null);
                            arrayList2.add(conversation.getConversationId());
                        }
                    }
                    if (markAllStrangerBoxConversationReadHandler2.getIMConversationDaoDelegate().updateConversation(listL1)) {
                        markAllStrangerBoxConversationReadHandler2.getIMMentionDaoDelegate().deleteAll(arrayList2);
                        markAllStrangerBoxConversationReadHandler2.getIMMsgDaoDelegate().markLocalMsgRead(arrayList2);
                        for (Conversation conversation2 : listL1) {
                            Conversation conversation3 = markAllStrangerBoxConversationReadHandler2.getConversationListModel().getConversation(conversation2.getConversationId());
                            if (conversation3 != null) {
                                conversation3.setUnreadCount(conversation2.getUnreadCount());
                                conversation3.setBizUnreadCount(conversation2.getBizUnreadCount());
                                conversation3.setReadIndex(conversation2.getReadIndex());
                                conversation3.setReadIndexV2(conversation2.getReadIndexV2());
                                conversation3.setReadBadgeCount(conversation2.getReadBadgeCount());
                                if (conversation3.getReadBadgeCount() > 0) {
                                    conversation3.getLocalExt().put("s:read_badge_count_update", ProfileManager.VERSION);
                                }
                                conversation3.setUnreadSelfMentionedMessages(conversation2.getUnreadSelfMentionedMessages());
                                conversation3.setUnreadGroupOwnerMessages(conversation2.getUnreadGroupOwnerMessages());
                                conversation3.setB2cInfoMessage(conversation2.getB2cInfoMessage());
                                arrayList.add(conversation3);
                            }
                        }
                    }
                    markAllStrangerBoxConversationReadHandler2.getTransactionDelegate().h3(iSQLiteDatabaseG3, "markAllStrangerBoxNormalConversation.markAll", true);
                    return arrayList;
                } catch (Exception e2) {
                    e = e2;
                    iSQLiteDatabase = iSQLiteDatabaseG3;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.str3.ha.mar17", "lam66alstr6boxnorcon75", "java/lang/Exception", ProfileManager.VERSION);
                    markAllStrangerBoxConversationReadHandler2.loge("markAllStrangerBoxNormalConversation markAll", e);
                    markAllStrangerBoxConversationReadHandler2.getTransactionDelegate().h3(iSQLiteDatabase, "markAllStrangerBoxNormalConversation.markAll", false);
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    markAllStrangerBoxConversationReadHandler2.getTransactionDelegate().h3(iSQLiteDatabaseG3, "markAllStrangerBoxNormalConversation.markAll", false);
                    throw th;
                }
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ix
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MarkAllStrangerBoxConversationReadHandler markAllStrangerBoxConversationReadHandler2 = markAllStrangerBoxConversationReadHandler;
                List list = (List) obj;
                markAllStrangerBoxConversationReadHandler2.getClass();
                if (list != null && !list.isEmpty()) {
                    ConversationListModel conversationListModel = markAllStrangerBoxConversationReadHandler2.getConversationListModel();
                    UpdateConversationInfo.Builder builder2 = new UpdateConversationInfo.Builder();
                    builder2.LIZ.conversations = (Conversation[]) list.toArray(new Conversation[list.size()]);
                    builder2.withOldReason(3);
                    builder2.withNewReason(IMEnum.ConversationChangeReason.MARK_READ);
                    builder2.from("markAllStrangerBoxNormalConversation");
                    builder2.LIZ.LIZJ = true;
                    conversationListModel.k1(builder2.build());
                    if (!list.isEmpty()) {
                        int size = list.size();
                        int i = 50;
                        int i2 = 0;
                        while (i2 < size) {
                            if (i2 + i > size) {
                                i = size - i2;
                            }
                            int i3 = i2 + i;
                            List<Conversation> listSubList = list.subList(i2, i3);
                            if (listSubList != null && !listSubList.isEmpty()) {
                                ArrayList arrayList = new ArrayList();
                                for (Conversation conversation : listSubList) {
                                    if (conversation != null) {
                                        MarkConversationReadRequestBody.Builder builder3 = new MarkConversationReadRequestBody.Builder();
                                        builder3.conversation_id(conversation.getConversationId());
                                        builder3.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                                        builder3.conversation_type(Integer.valueOf(conversation.getConversationType()));
                                        builder3.read_message_index(Long.valueOf(conversation.getReadIndex()));
                                        builder3.ticket(conversation.getTicket());
                                        builder3.read_message_index_v2(Long.valueOf(conversation.getReadIndexV2()));
                                        builder3.read_badge_count(Integer.valueOf(conversation.getReadBadgeCount()));
                                        builder3.conv_unread_count(Long.valueOf(conversation.getUnreadCount()));
                                        arrayList.add(builder3.build());
                                    }
                                }
                                BatchMarkConversationReadRequestBody.Builder builder4 = new BatchMarkConversationReadRequestBody.Builder();
                                builder4.mark_read_requests(arrayList);
                                BatchMarkConversationReadRequestBody batchMarkConversationReadRequestBodyBuild = builder4.build();
                                RequestBody.Builder builder5 = new RequestBody.Builder();
                                builder5.batch_mark_read_body(batchMarkConversationReadRequestBodyBuild);
                                markAllStrangerBoxConversationReadHandler2.B3(0, builder5.build(), new Object[0]);
                            }
                            i2 = i3;
                        }
                    }
                }
            }
        };
        DbType dbType = DbType.CONV;
        DbAction dbAction = DbAction.WRITE;
        DbExePriority dbExePriority = DbExePriority.NORMAL;
        DbTaskParams dbTaskParams = new DbTaskParams("MarkAllStrangerBoxConversationReadHandler_markAllStrangerBoxNormalConversation", dbType, dbAction, dbExePriority, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        markAllStrangerBoxConversationReadHandler.executeDB(dbTaskParams);
        executeDB(new DbTaskParams("StrangerManager_markAllRead", dbType, dbAction, dbExePriority, new ITaskRunnable() { // from class: X.14k2
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                this.a.getIMConversationDaoDelegate().markStrangerRead(0);
                return Boolean.TRUE;
            }
        }));
        for (Conversation conversation : this.d.snapshot().values()) {
            if (conversation != null) {
                conversation.setUnreadCount(0L);
                conversation.setReadIndex(conversation.getLastMessageIndex());
                if (conversation.getLastMessage() != null) {
                    maxIndexV2 = conversation.getLastMessage().getIndexInConversationV2();
                } else {
                    maxIndexV2 = conversation.getMaxIndexV2();
                }
                conversation.setReadIndexV2(maxIndexV2);
                conversation.setReadBadgeCount(conversation.getBadgeCount());
                conversation.setUnreadSelfMentionedMessages(null);
                conversation.setB2cInfoMessage(null);
            }
        }
        if (this.a != null) {
            for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
                ((IStrangerListModel) ((ArrayList) this.a).get(i)).xb();
            }
        }
        if (z) {
            LLJLL();
        }
    }

    public final void h3(String str, IRequestListener<List<Message>> iRequestListener) {
        if (!getIMClient().getOptions().enableStranger) {
            iRequestListener.onSuccess(new ArrayList());
            return;
        }
        Conversation conversation = getConversation(str);
        if (conversation == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("but conversation is null, cid:");
            sb.append(str);
            logi(StringBuilderCache.release(sb));
            iRequestListener.onFailure(null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cid:");
        sb2.append(str);
        logi(StringBuilderCache.release(sb2));
        StrangerMsgHandler strangerMsgHandler = new StrangerMsgHandler(this.imSdkContext, iRequestListener);
        int inboxType = conversation.getInboxType();
        long conversationShortId = conversation.getConversationShortId();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("inbox:");
        sb3.append(inboxType);
        sb3.append(", shortId:");
        sb3.append(conversationShortId);
        strangerMsgHandler.logi(StringBuilderCache.release(sb3));
        GetStrangerMessagesRequestBody.Builder builder = new GetStrangerMessagesRequestBody.Builder();
        builder.reset_unread_count(Boolean.FALSE);
        builder.conversation_short_id(Long.valueOf(conversationShortId));
        GetStrangerMessagesRequestBody getStrangerMessagesRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_stranger_messages_body(getStrangerMessagesRequestBodyBuild);
        strangerMsgHandler.B3(inboxType, builder2.build(), new Object[0]);
    }

    public final synchronized void j3(final int i, final int i2, final long j, final MessageBody messageBody, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!getIMClient().getOptions().enableStranger) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStrangerTransfer:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        if (((CopyOnWriteArraySet) this.e).contains(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("already transferring, ignore:");
            sb2.append(str);
            logi(StringBuilderCache.release(sb2));
            if (messageBody != null) {
                getCmdMsgIntegrityManager().k3(messageBody, null, true, true, "");
            }
            return;
        }
        ((CopyOnWriteArraySet) this.e).add(str);
        Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation != null && !conversation.isStranger()) {
            ((CopyOnWriteArraySet) this.e).remove(str);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("find memory already transferred, ignore:");
            sb3.append(str);
            logi(StringBuilderCache.release(sb3));
            if (messageBody != null) {
                getCmdMsgIntegrityManager().k3(messageBody, null, true, true, "");
            }
            return;
        }
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14j1
            /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    r18 = this;
                    r0 = r18
                    com.bytedance.im.core.stranger.StrangerManager r2 = r0.a
                    java.lang.String r4 = r2
                    int r9 = r3
                    com.bytedance.im.core.proto.MessageBody r5 = r4
                    int r6 = r5
                    long r7 = r6
                    com.bytedance.im.core.model.ConversationListModel r0 = r2.getConversationListModel()
                    com.bytedance.im.core.model.Conversation r10 = r0.getConversation(r4)
                    if (r10 != 0) goto L24
                    com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate r0 = r2.getIMConversationDaoReadDelegate()
                    X.14jt r0 = r0.getIMConversationDaoDelegate()
                    com.bytedance.im.core.model.Conversation r10 = r0.getConversation(r4)
                L24:
                    if (r10 == 0) goto L84
                    boolean r0 = r10.isStranger()
                    if (r0 != 0) goto L55
                    java.util.Set<java.lang.String> r0 = r2.e
                    java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0
                    r0.remove(r4)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "find db already transferred, ignore:"
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.logi(r0)
                    if (r5 == 0) goto L54
                    com.bytedance.im.core.internal.link.handler.notify.CmdMsgIntegrityManager r4 = r2.getCmdMsgIntegrityManager()
                    r6 = 0
                    r7 = 1
                    java.lang.String r9 = ""
                    r8 = r7
                    r4.k3(r5, r6, r7, r8, r9)
                L54:
                    return r10
                L55:
                    java.lang.String r0 = "find db stranger conversation, do transfer"
                    r2.logi(r0)
                    X.14jt r0 = r2.getIMConversationDaoDelegate()
                    r0.LJLJJI(r4)
                    r0 = 0
                    r10.setStranger(r0)
                    r0 = 0
                    r10.setStrangerVersion(r0)
                    com.bytedance.im.core.client.IMClient r0 = r2.getIMClient()
                    com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()
                    int r1 = r0.creatorChatOptExpVal
                    r0 = 1
                    if (r1 == 0) goto L7a
                    r10.setInStrangerBox(r0)
                L7a:
                    com.bytedance.im.core.model.ConversationListModel r1 = r2.getConversationListModel()
                    java.lang.String r0 = "handleStrangerTransfer"
                    r1.z3(r10, r0)
                    goto L86
                L84:
                    if (r10 == 0) goto L8c
                L86:
                    boolean r0 = r10.isInStrangerBox()
                    if (r0 != 0) goto L91
                L8c:
                    android.util.LruCache<java.lang.String, com.bytedance.im.core.model.Conversation> r0 = r2.d
                    r0.remove(r4)
                L91:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MESSAGE_TYPE_MODE_CHANGE|"
                    r1.append(r0)
                    java.util.UUID r0 = java.util.UUID.randomUUID()
                    java.lang.String r0 = r0.toString()
                    r1.append(r0)
                    java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.bytedance.im.core.internal.link.handler.notify.CmdMsgIntegrityManager r0 = r2.getCmdMsgIntegrityManager()
                    r0.p3(r3)
                    com.bytedance.im.core.internal.link.handler.IMHandlerCenter r11 = r2.getIMHandlerCenter()
                    com.bytedance.im.core.stranger.StrangerManager$1 r1 = new com.bytedance.im.core.stranger.StrangerManager$1
                    r1.<init>()
                    r12 = r6
                    r13 = r4
                    r14 = r7
                    r16 = r9
                    r17 = r1
                    r11.getConversationInfoByConvIdAndShortId(r12, r13, r14, r16, r17)
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20386014j1.LJLJLLL():java.lang.Object");
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kE
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                StrangerManager strangerManager = this.a;
                Conversation conversation2 = (Conversation) obj;
                if (conversation2 != null) {
                    strangerManager.getClass();
                    if (conversation2.isInStrangerBox()) {
                        strangerManager.LLJLL();
                        return;
                    }
                }
                strangerManager.LJJJLL(conversation2);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("StrangerManager_handleStrangerTransfer", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }
}
