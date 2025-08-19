package com.bytedance.im.core.model;

import X.AbstractC1834280xix;
import X.C14O5;
import X.C14O6;
import X.C1720530ulU;
import X.C1720540ulV;
import X.C1749690vWW;
import X.C1834170xim;
import X.C1834200xip;
import X.C1834330xj2;
import X.C1834350xj4;
import X.C20430714qE;
import X.C375450Eh2;
import X.C396890FaW;
import X.C399290FeO;
import X.C399330FeS;
import X.C399350FeU;
import X.C399360FeV;
import X.InterfaceC20423914p8;
import X.RunnableC20393814kH;
import X.RunnableC20394514kO;
import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.queue.IMRequestQueueManager;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.ConversationModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.im.core.proto.ThreadSubscribeStatus;
import com.bytedance.im.core.utils.aggregation.ConvKvWriteTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical$handleClick$1$1$onItemClick$1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Pair;

/* loaded from: classes37.dex */
public final class ConversationModel extends LifeModel implements IConversationObserver, IConversationModel {
    public final String b;
    public IConversationObserver c;

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        throw null;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final String getConversationId() {
        return this.b;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final int getSortSeq() {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            return iConversationObserver.getSortSeq();
        }
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void unregister() {
        this.c = null;
        ObserverUtils observerUtils = getObserverUtils();
        observerUtils.getClass();
        observerUtils.LJJLIIIJILLIZJL(this.b, this);
        IMRequestQueueManager iMRequestQueueManager = getIMRequestQueueManager();
        List<Long> list = this.a;
        Iterator it = ((ArrayList) iMRequestQueueManager.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC20423914p8) it.next()).LIZ().LLLLJ(list);
        }
        ((ArrayList) this.a).clear();
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onAddMembers(List<Member> list) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onAddMembers(list);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onCreateConversation(conversation);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDissolveConversation(Conversation conversation) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onDissolveConversation(conversation);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onLeaveConversation(Conversation conversation) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onLeaveConversation(conversation);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onRemoveMembers(List<Member> list) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onRemoveMembers(list);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onTopMessageUpdate(conversation);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateMembers(List<Member> list) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onUpdateMembers(list);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLI(C1749690vWW c1749690vWW) {
        getIMHandlerCenter().leaveConversation(this.b, c1749690vWW);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void o0(IConversationObserver iConversationObserver) {
        this.c = iConversationObserver;
        ObserverUtils observerUtils = getObserverUtils();
        observerUtils.getClass();
        observerUtils.LJJLIL(this.b, this);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void V0(final IRequestListener<List<Member>> iRequestListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryMemberList:");
        sb.append(this.b);
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14k9
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationModel conversationModel = this.a;
                return conversationModel.getIMConversationMemberDaoDelegate().getMemberList(conversationModel.b);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14eJ
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                int size;
                ConversationModel conversationModel = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                List list = (List) obj;
                conversationModel.getClass();
                if (list != null) {
                    size = list.size();
                } else {
                    size = -1;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("queryMemberList, onLoadMember, memberSize: ");
                sb2.append(size);
                conversationModel.logi(StringBuilderCache.release(sb2));
                if (iRequestListener2 != null) {
                    iRequestListener2.onSuccess(list);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_queryMemberList", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void Y(final C1720540ulV c1720540ulV) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnreadThreadRootMsgListV2 conversationId=");
        sb.append(this.b);
        logi(StringBuilderCache.release(sb));
        executeDB(new DbTaskParams("getUnreadThreadRootMsgListV2", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14kG
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                final ConversationModel conversationModel = this.a;
                final IRequestListener<List<Pair<Conversation, Message>>> iRequestListener = c1720540ulV;
                conversationModel.getClass();
                ArrayList arrayList = new ArrayList();
                Conversation conversation = conversationModel.getConversationListModel().getConversation(conversationModel.b);
                if (conversation == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getUnreadThreadRootMsgListV2Inner conversation is null, conversationId=");
                    sb2.append(conversationModel.b);
                    conversationModel.logi(StringBuilderCache.release(sb2));
                    if (iRequestListener != null) {
                        conversationModel.getIMHandlerCenter().postRunnable(new RunnableC20393814kH(arrayList, iRequestListener));
                    }
                } else {
                    final List<Conversation> listLJJJJ = conversationModel.getIMConversationDaoDelegate().LJJJJ(conversation.getConversationShortId());
                    if (listLJJJJ.isEmpty()) {
                        if (iRequestListener != null) {
                            conversationModel.getIMHandlerCenter().postRunnable(new RunnableC20393814kH(arrayList, iRequestListener));
                        }
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<Conversation> it = listLJJJJ.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Long.valueOf(it.next().getRootMessageId()));
                        }
                        List<Message> listLLLILZJ = conversationModel.getIMMsgDaoDelegate().LLLILZJ(conversationModel.b, arrayList2);
                        final HashMap map = new HashMap();
                        for (Message message : listLLLILZJ) {
                            if (message != null) {
                                map.put(Long.valueOf(message.getMsgId()), message);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Conversation conversation2 : listLJJJJ) {
                            long rootMessageId = conversation2.getRootMessageId();
                            Object obj = map.get(Long.valueOf(rootMessageId));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("thread_root_msg_visible_");
                            sb3.append(conversation2.getConversationId());
                            String strRelease = StringBuilderCache.release(sb3);
                            SPUtils sPUtils = conversationModel.getSPUtils();
                            Boolean bool = Boolean.TRUE;
                            boolean zBooleanValue = ((Boolean) sPUtils.P3(strRelease, bool)).booleanValue();
                            if (obj == null) {
                                if (zBooleanValue) {
                                    arrayList3.add(Long.valueOf(rootMessageId));
                                }
                            } else if (!zBooleanValue) {
                                conversationModel.getSPUtils().W4(bool, strRelease);
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            conversationModel.g3(listLJJJJ, map, iRequestListener);
                        }
                        conversationModel.getIMHandlerCenter().pullMsgListByServerId(arrayList3, conversation, new IRequestListener<List<Message>>() { // from class: com.bytedance.im.core.model.ConversationModel.1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                ConversationModel.this.g3(listLJJJJ, map, iRequestListener);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<Message> list) {
                                List<Message> list2 = list;
                                if (list2 != null && !list2.isEmpty()) {
                                    for (Message message2 : list2) {
                                        if (message2 != null) {
                                            map.put(Long.valueOf(message2.getMsgId()), message2);
                                        }
                                    }
                                }
                                ConversationModel.this.g3(listLJJJJ, map, iRequestListener);
                            }
                        });
                    }
                }
                return Boolean.TRUE;
            }
        }));
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void f1(final C1720530ulU c1720530ulU) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnreadThreadRootMsgList conversationId=");
        sb.append(this.b);
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14k7
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationModel conversationModel = this.a;
                conversationModel.getClass();
                ArrayList arrayList = new ArrayList();
                Conversation conversation = conversationModel.getConversationListModel().getConversation(conversationModel.b);
                if (conversation != null) {
                    arrayList.addAll(conversationModel.getIMMsgDaoDelegate().LLFF(conversationModel.b, conversationModel.getIMConversationDaoDelegate().getUnreadThreadRootMsgUuidList(conversation.getConversationShortId())));
                }
                Collections.sort(arrayList, new Comparator() { // from class: X.14k8
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        Message message = (Message) obj;
                        Message message2 = (Message) obj2;
                        if (message != null && message2 != null) {
                            return Long.compare(message.getCreatedAt(), message2.getCreatedAt());
                        }
                        return -1;
                    }
                });
                return arrayList;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kQ
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                IRequestListener iRequestListener = c1720530ulU;
                if (iRequestListener != null) {
                    iRequestListener.onSuccess(obj);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("getUnreadThreadRootMsgList", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void m(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eC
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                final ConversationModel conversationModel = this.a;
                final Conversation conversation = conversationModel.getConversationListModel().getConversation(str);
                if (conversation != null) {
                    conversationModel.writeKvDB("updateLocalSettingExt", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14eB
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ConversationModel conversationModel2 = conversationModel;
                            Conversation conversation2 = conversation;
                            return Integer.valueOf(conversationModel2.getIMConversationKvDaoDelegate().insertOrUpdateKV(conversation2.getConversationId(), ConversationExtUtilKt.LJFF(conversation2, conversationModel2.imSdkContext)));
                        }
                    });
                    return Boolean.valueOf(conversationModel.getIMConversationSettingDaoDelegate().insertOrUpdate(conversation.getSettingInfo()));
                }
                return Boolean.FALSE;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14g4
            public final /* synthetic */ IRequestListener c = null;

            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Conversation conversation;
                ConversationModel conversationModel = this.a;
                String str2 = str;
                IRequestListener iRequestListener = this.c;
                Boolean bool = (Boolean) obj;
                conversationModel.getClass();
                if (bool != null && bool.booleanValue() && (conversation = conversationModel.getConversationListModel().getConversation(str2)) != null) {
                    ConversationListModel conversationListModel = conversationModel.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversation);
                    builder.LIZ.LIZJ = true;
                    builder.withOldReason(5);
                    builder.withNewReason(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE);
                    builder.from("ConversationModel update setting Local");
                    conversationListModel.k1(builder.build());
                }
                if (iRequestListener != null) {
                    iRequestListener.onSuccess(bool);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_updateLocalSettingExt", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void updateConversation(final Conversation conversation) {
        if (conversation == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId: ");
        sb.append(conversation.getConversationId());
        logi(StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14kI
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationModel conversationModel = this.a;
                return Boolean.valueOf(conversationModel.getIMConversationDaoDelegate().updateConversation(conversation));
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14g8
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                ConversationModel conversationModel = this.a;
                Conversation conversation2 = conversation;
                conversationModel.getClass();
                if (((Boolean) obj).booleanValue()) {
                    ConversationListModel conversationListModel = conversationModel.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversation2);
                    builder.LIZ.LIZJ = false;
                    builder.withOldReason(5);
                    builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                    builder.from("ConversationModel update conversation");
                    conversationListModel.k1(builder.build());
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_updateConversation", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void saveDraft(final String str) {
        final long jCurrentTimeMillis;
        final String str2 = this.b;
        final Conversation conversation = getConversationListModel().getConversation(str2);
        if (conversation != null && !TextUtils.equals(str, conversation.getDraftContent())) {
            if (TextUtils.isEmpty(str)) {
                jCurrentTimeMillis = 0;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            if (TextUtils.isEmpty(str)) {
                conversation.setDraftContent(str);
                conversation.setDraftTime(jCurrentTimeMillis);
            }
            if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                final String conversationId = conversation.getConversationId();
                final boolean z = !conversation.isDisplayed();
                ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14kN
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        ConversationModel conversationModel = this;
                        Conversation conversation2 = conversation;
                        String str3 = str;
                        long j = jCurrentTimeMillis;
                        String str4 = conversationId;
                        boolean z2 = z;
                        conversationModel.getClass();
                        conversation2.setDraftContent(str3);
                        conversation2.setDraftTime(j);
                        SPUtils sPUtils = conversationModel.getSPUtils();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("conv_draft_content_");
                        sb.append(str4);
                        sPUtils.W4(str3, StringBuilderCache.release(sb));
                        SPUtils sPUtils2 = conversationModel.getSPUtils();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("conv_draft_time_");
                        sb2.append(str4);
                        sPUtils2.W4(Long.valueOf(j), StringBuilderCache.release(sb2));
                        if (z2) {
                            conversationModel.getIMConversationDaoDelegate().setConversationDisplayed(str4, 0);
                        }
                        conversationModel.getIMConversationDaoDelegate().updateConversationSortOrder(conversation2);
                        return conversation2;
                    }
                };
                final long j = jCurrentTimeMillis;
                ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kL
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        ConversationModel conversationModel = this;
                        String str3 = conversationId;
                        String str4 = str;
                        long j2 = j;
                        boolean z2 = z;
                        Conversation conversation2 = (Conversation) obj;
                        Conversation conversation3 = conversationModel.getConversationListModel().getConversation(str3);
                        if (conversation3 != null) {
                            conversation3.setDraftContent(str4);
                            conversation3.setDraftTime(j2);
                            conversation3.setSortOrder(conversation2.getSortOrder());
                            if (z2) {
                                conversation3.setDisplayed(0);
                                conversationModel.getSPUtils().w4(str3, true);
                            }
                            ConversationListModel conversationListModel = conversationModel.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation(conversation3);
                            builder.withOldReason(9);
                            builder.withNewReason(IMEnum.ConversationChangeReason.DRAFT_CHANGE);
                            builder.from("saveDraftOpt");
                            conversationListModel.k1(builder.build());
                        }
                    }
                };
                DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_saveDraftOpt", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                dbTaskParams.LJFF = iTaskCallback;
                dbTaskParams.LJI = getExecutorFactory().h0();
                executeDB(dbTaskParams);
                return;
            }
            SPUtils sPUtils = getSPUtils();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conv_draft_content_");
            sb.append(str2);
            if (sPUtils.a.contains(sPUtils.f4(StringBuilderCache.release(sb)))) {
                SPUtils sPUtils2 = getSPUtils();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("conv_draft_content_");
                sb2.append(str2);
                sPUtils2.remove(StringBuilderCache.release(sb2));
                SPUtils sPUtils3 = getSPUtils();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("conv_draft_time_");
                sb3.append(str2);
                sPUtils3.remove(StringBuilderCache.release(sb3));
            }
            logi("saveDraft");
            Executor executorH0 = getExecutorFactory().h0();
            final boolean z2 = !conversation.isDisplayed();
            final long j2 = jCurrentTimeMillis;
            ITaskRunnable iTaskRunnable2 = new ITaskRunnable() { // from class: X.14jm
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationModel conversationModel = this;
                    boolean z3 = z2;
                    String str3 = str2;
                    String str4 = str;
                    long j3 = j2;
                    if (z3) {
                        conversationModel.logi("display conversation");
                        conversationModel.getIMConversationDaoDelegate().setConversationDisplayed(str3, 0);
                        conversationModel.getSPUtils().w4(str3, true);
                    }
                    return Boolean.valueOf(conversationModel.getIMConversationDaoDelegate().updateDraft(str3, str4, j3));
                }
            };
            final long j3 = jCurrentTimeMillis;
            ITaskCallback<T> iTaskCallback2 = new ITaskCallback() { // from class: X.14kM
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    Conversation conversation2;
                    ConversationModel conversationModel = this;
                    String str3 = str2;
                    String str4 = str;
                    long j4 = j3;
                    boolean z3 = z2;
                    Boolean bool = (Boolean) obj;
                    conversationModel.getClass();
                    if (bool != null && bool.booleanValue() && (conversation2 = conversationModel.getConversationListModel().getConversation(str3)) != null) {
                        conversation2.setDraftContent(str4);
                        conversation2.setDraftTime(j4);
                        if (z3) {
                            conversation2.setDisplayed(0);
                        }
                        ConversationListModel conversationListModel = conversationModel.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation2);
                        builder.LIZ.LIZJ = true;
                        builder.withOldReason(9);
                        builder.withNewReason(IMEnum.ConversationChangeReason.DRAFT_CHANGE);
                        builder.from("saveDraft");
                        conversationListModel.k1(builder.build());
                    }
                }
            };
            DbTaskParams dbTaskParams2 = new DbTaskParams("ConversationModel_saveDraft", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable2);
            dbTaskParams2.LJFF = iTaskCallback2;
            dbTaskParams2.LJI = executorH0;
            executeDB(dbTaskParams2);
        }
    }

    public ConversationModel(String str, IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.b = str;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onDeleteConversation(conversation, deleteConversationInfo);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onLoadMember2(String str, List<Member> list) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onLoadMember2(str, list);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onUpdateConversation(conversation, i);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            iConversationObserver.onUpdateStrangerConversation(conversation, updateConversationInfo);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void mute(boolean z, IRequestListener<Conversation> iRequestListener) {
        getIMHandlerCenter().changeMute(this.b, z, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver iConversationObserver = this.c;
        if (iConversationObserver != null) {
            return iConversationObserver.onUpdateConversation(conversation, updateConversationInfo);
        }
        return false;
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void stickTop(boolean z, IRequestListener<Conversation> iRequestListener) {
        getIMHandlerCenter().changeStickTop(this.b, z, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LJLLL(List list, C399290FeO c399290FeO) {
        if (getConversationListModel().getConversation(this.b) != null) {
            getIMHandlerCenter().setMemberSilent(BlockStatus.BLOCK, this.b, list, null, c399290FeO);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLIIL(Map<String, String> map, IRequestListener iRequestListener) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().upsertSettingExt(this.b, map, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLILL(Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().upsertCoreExt(this.b, map, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLLLZLL(SpeakPermissionMode speakPermissionMode, C399360FeV c399360FeV) {
        boolean z;
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        IMHandlerCenter iMHandlerCenter = getIMHandlerCenter();
        String str = this.b;
        if (speakPermissionMode == SpeakPermissionMode.OWNER_AND_MANAGER) {
            z = true;
        } else {
            z = false;
        }
        iMHandlerCenter.setConversationSilent(str, z, speakPermissionMode, c399360FeV);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void M1(long j, String str) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            ConversationExtUtilKt.LJIJI(getConversationListModel().getConversation(str), this.imSdkContext, j);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void O2(boolean z, ThreadProfileLogical$handleClick$1$1$onItemClick$1 threadProfileLogical$handleClick$1$1$onItemClick$1) {
        ThreadSubscribeStatus threadSubscribeStatus;
        Conversation conversation = getConversationListModel().getConversation(this.b);
        if (z) {
            threadSubscribeStatus = ThreadSubscribeStatus.SUBSCRIBED;
        } else {
            threadSubscribeStatus = ThreadSubscribeStatus.UNSUBSCRIBED;
        }
        getIMHandlerCenter().updateThreadSubscribeStatus(conversation, threadSubscribeStatus, threadProfileLogical$handleClick$1$1$onItemClick$1);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void V1(String str, AbstractC1834280xix abstractC1834280xix) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().updateName(this.b, str, abstractC1834280xix);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void a0(String str, C1834170xim c1834170xim) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().updateNotice(this.b, str, c1834170xim);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void g(boolean z, C399350FeU c399350FeU) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().setConversationSilent(this.b, z, null, c399350FeU);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void q0(String str, AbstractC1834280xix abstractC1834280xix) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().updateDesc(this.b, str, abstractC1834280xix);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LJJLIIIJL(final long j, final String str) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14kJ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationModel conversationModel = this.a;
                    String str2 = str;
                    conversationModel.getIMConversationDaoDelegate().LLZIL(j, str2);
                    return null;
                }
            };
            IMSdkContext iMSdkContext = this.imSdkContext;
            DbType dbType = DbType.CONV;
            if (iMSdkContext.LIZIZ(dbType)) {
                executeWrite("updateUnreadDemoteTime", dbType, DbExePriority.LOW, iTaskRunnable);
            } else {
                iTaskRunnable.LJLJLLL();
            }
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLJJJIL(final String str, final IRequestListener<List<Member>> iRequestListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryGroupManagerList:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ic
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationModel conversationModel = this.a;
                    return conversationModel.getIMConversationMemberDaoDelegate().getGroupManagerList(str);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kS
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    iRequestListener.onSuccess(obj);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_queryGroupManagerList", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void j0(C14O6 c14o6, String str) {
        Conversation conversation = getConversationListModel().getConversation(this.b);
        if (conversation != null) {
            if (!conversation.getLocalKV().containsKey(str)) {
                if (c14o6 != null) {
                    getIMHandlerCenter().postRunnable(c14o6);
                    return;
                }
                return;
            }
            conversation.removeLocalKV(str);
        }
        getAggregationManager().g3(new ConvKvWriteTask(this.b, str, null, true, null, c14o6, true));
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void createSubInfo(CreateConversationBean createConversationBean, IRequestListener<ConversationSubInfo> iRequestListener) {
        Conversation conversation = getConversationListModel().getConversation(this.b);
        if (conversation == null) {
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "会话不存在";
            iRequestListener.onFailure(iMError);
        } else {
            if (conversation.getConversationType() != IMEnum.ConversationType.BC_PARENT_CONVERSATION) {
                IMError iMError2 = IMError.LIZIZ().LIZ;
                iMError2.LIZJ = "会话不是父会话";
                iRequestListener.onFailure(iMError2);
                return;
            }
            getIMHandlerCenter().createSubConversation(createConversationBean, conversation.getConversationShortId(), conversation.getConversationId(), iRequestListener);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void o1(List list, C399330FeS c399330FeS) {
        if (getConversationListModel().getConversation(this.b) != null && list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                SilentMemberInfo silentMemberInfo = new SilentMemberInfo();
                silentMemberInfo.setUserId(jLongValue);
                silentMemberInfo.setSilentTime(0L);
                arrayList.add(silentMemberInfo);
            }
            getIMHandlerCenter().setMemberSilent(BlockStatus.SPEAKABLE, this.b, arrayList, null, c399330FeS);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void updateLocal(final Map<String, String> map, final Runnable runnable) {
        final String str = this.b;
        if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLocalV2 conversationId=");
            sb.append(str);
            logi(StringBuilderCache.release(sb));
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gz
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationModel conversationModel = this.a;
                    String str2 = str;
                    Map<String, String> map2 = map;
                    Conversation conversationI3 = conversationModel.getIMConversationDaoReadDelegate().i3(str2);
                    if (conversationI3 == null) {
                        return null;
                    }
                    conversationI3.setLocalExt(map2);
                    conversationI3.setSortOrder(conversationModel.getAspectWrapper().l(conversationI3, "ConversationModel.updateLocalV2"));
                    DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                    builder.LIZ = true;
                    builder.LIZIZ = true;
                    if (!conversationModel.getIMConversationDaoDelegate().LJJIJIL(conversationI3, builder.LIZ())) {
                        return null;
                    }
                    return conversationI3;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14gS
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ConversationModel conversationModel = this.a;
                    String str2 = str;
                    Map<String, String> map2 = map;
                    Runnable runnable2 = runnable;
                    Conversation conversation = (Conversation) obj;
                    Conversation conversation2 = conversationModel.getConversationListModel().getConversation(str2);
                    if (conversation2 != null && conversation != null) {
                        conversation2.setSortOrder(conversation.getSortOrder());
                        conversation2.setLocalExt(map2);
                        ConversationListModel conversationListModel = conversationModel.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation2);
                        builder.withOldReason(10);
                        builder.LIZ.LIZJ = true;
                        builder.withNewReason(IMEnum.ConversationChangeReason.LOCAL_EXT_CHANGE);
                        builder.from("ConversationModel updateLocalV2");
                        conversationListModel.k1(builder.build());
                    }
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_updateLocalV2", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("conversationId:");
        sb2.append(str);
        logi(StringBuilderCache.release(sb2));
        ITaskRunnable iTaskRunnable2 = new ITaskRunnable() { // from class: X.14jg
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationModel conversationModel = this.a;
                return Boolean.valueOf(conversationModel.getIMConversationDaoDelegate().updateLocalExt(str, map));
            }
        };
        ITaskCallback<T> iTaskCallback2 = new ITaskCallback() { // from class: X.14gF
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Conversation conversation;
                ConversationModel conversationModel = this.a;
                String str2 = str;
                Map<String, String> map2 = map;
                Runnable runnable2 = runnable;
                Boolean bool = (Boolean) obj;
                conversationModel.getClass();
                if (bool != null && bool.booleanValue() && (conversation = conversationModel.getConversationListModel().getConversation(str2)) != null) {
                    conversation.setLocalExt(map2);
                    ConversationListModel conversationListModel = conversationModel.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversation);
                    builder.withOldReason(10);
                    builder.LIZ.LIZJ = true;
                    builder.withNewReason(IMEnum.ConversationChangeReason.LOCAL_EXT_CHANGE);
                    builder.from("ConversationModel updateLocal");
                    conversationListModel.k1(builder.build());
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        DbTaskParams dbTaskParams2 = new DbTaskParams("ConversationModel_updateLocal", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable2);
        dbTaskParams2.LJFF = iTaskCallback2;
        executeDB(dbTaskParams2);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void x2(List list, AbstractC1834280xix abstractC1834280xix) {
        if (getConversationListModel().getConversation(this.b) != null && list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                SilentMemberInfo silentMemberInfo = new SilentMemberInfo();
                silentMemberInfo.setUserId(jLongValue);
                silentMemberInfo.setSilentTime(0L);
                arrayList.add(silentMemberInfo);
            }
            getIMHandlerCenter().setMemberSilent(BlockStatus.UNBLOCK, this.b, arrayList, null, abstractC1834280xix);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLLJ(List list, Map map, C1834330xj2 c1834330xj2) {
        getIMHandlerCenter().removeMember(this.b, list, map, c1834330xj2);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void e3(List list, int i, IRequestListener iRequestListener) {
        getIMHandlerCenter().batchChangeMemberRole(this.b, list, i, null, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void F1(long j, String str, IRequestListener iRequestListener) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().changeMemberAlias(this.b, j, str, null, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void K(long j, int i, IRequestListener iRequestListener) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().setMemberRole(this.b, j, i, null, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLLLLIL(String str, Map map, IRequestListener2 iRequestListener2) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().updateIcon(this.b, str, map, iRequestListener2);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLJJI(String str, Map map, C1834200xip c1834200xip) {
        if (getConversationListModel().getConversation(this.b) == null) {
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "会话不存在";
            c1834200xip.onFailure(iMError);
            return;
        }
        getIMHandlerCenter().setGroupQuestion(this.b, str, map, c1834200xip);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LJLLILLLL(final String str, final String str2, final C375450Eh2 c375450Eh2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId:");
        sb.append(this.b);
        sb.append(", uid:");
        sb.append(str2);
        logi(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14jh
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationModel conversationModel = this.a;
                    return conversationModel.getIMConversationMemberDaoDelegate().queryMember(str, str2);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kR
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    c375450Eh2.onSuccess(obj);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_queryMember", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLJLIL(String str, String str2, C14O5 c14o5) {
        String str3 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v2 conversationId: ");
        sb.append(str3);
        sb.append(" key: ");
        sb.append(str);
        sb.append(" value: ");
        sb.append(str2);
        logi(StringBuilderCache.release(sb));
        Conversation conversation = getConversationListModel().getConversation(str3);
        if (conversation != null) {
            String localKV = conversation.getLocalKV(str);
            String str4 = "";
            if (localKV == null) {
                localKV = "";
            }
            if (str2 != null) {
                str4 = str2;
            }
            if (TextUtils.equals(localKV, str4)) {
                if (c14o5 != null) {
                    getIMHandlerCenter().postRunnable(c14o5);
                    return;
                }
                return;
            }
            conversation.addLocalKV(str, str2);
        }
        getAggregationManager().g3(new ConvKvWriteTask(str3, str, str2, true, null, c14o5));
    }

    public final void g3(List<Conversation> list, Map<Long, Message> map, IRequestListener<List<Pair<Conversation, Message>>> iRequestListener) {
        ArrayList arrayList = new ArrayList();
        for (Conversation conversation : list) {
            Message message = map.get(Long.valueOf(conversation.getRootMessageId()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread_root_msg_visible_");
            sb.append(conversation.getConversationId());
            String strRelease = StringBuilderCache.release(sb);
            SPUtils sPUtils = getSPUtils();
            Boolean bool = Boolean.TRUE;
            boolean zBooleanValue = ((Boolean) sPUtils.P3(strRelease, bool)).booleanValue();
            if (message == null) {
                if (zBooleanValue) {
                    getSPUtils().W4(Boolean.FALSE, strRelease);
                }
            } else {
                arrayList.add(new Pair(conversation, message));
                if (!zBooleanValue) {
                    getSPUtils().W4(bool, strRelease);
                }
            }
        }
        if (iRequestListener != null) {
            getIMHandlerCenter().postRunnable(new RunnableC20393814kH(arrayList, iRequestListener));
        }
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void D1(boolean z, boolean z2, boolean z3, C1834350xj4 c1834350xj4) {
        getIMHandlerCenter().dissolveConversation(this.b, z, z2, z3, c1834350xj4);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void d2(long j, List list, Map map, C396890FaW c396890FaW) {
        getIMHandlerCenter().addMember(this.b, j, list, map, c396890FaW);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void J2(long j, long j2, Map map, C20430714qE c20430714qE) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().updateConversationGroupBots(this.b, j, j2, map, c20430714qE);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void LLLLIL(final String str, final int i, final Member member, final IRequestListener<Boolean> iRequestListener) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eD
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationModel conversationModel = this.a;
                return Boolean.valueOf(conversationModel.getIMConversationMemberDaoDelegate().insertOrUpdateMember(str, i, Collections.singletonList(member), null));
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kT
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                IRequestListener iRequestListener2 = iRequestListener;
                if (iRequestListener2 != null) {
                    iRequestListener2.onSuccess(obj);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationModel_updateMember", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void O1(String str, String str2, RunnableC20394514kO runnableC20394514kO, boolean z) {
        getAggregationManager().g3(new ConvKvWriteTask(this.b, str, str2, z, null, runnableC20394514kO));
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void addConversationBots(String str, long j, List<Long> list, Map<String, String> map, IRequestListener<List<ChatBot>> iRequestListener) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().addConversationBots(this.b, j, list, map, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationModel
    public final void removeConversationBots(String str, long j, List<Long> list, Map<String, String> map, IRequestListener<List<ChatBot>> iRequestListener) {
        if (getConversationListModel().getConversation(this.b) == null) {
            return;
        }
        getIMHandlerCenter().removeConversationBots(this.b, j, list, null, iRequestListener);
    }
}
