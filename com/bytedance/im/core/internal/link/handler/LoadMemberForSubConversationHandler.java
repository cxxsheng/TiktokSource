package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20383414ib;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationParticipantsListRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class LoadMemberForSubConversationHandler extends IMBaseHandler<List<Member>> {
    public final List<Member> d;
    public final boolean e;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    public LoadMemberForSubConversationHandler(IMSdkContext iMSdkContext) {
        this(iMSdkContext, null, true);
    }

    public final void G3(ConversationSubInfo conversationSubInfo) {
        if (conversationSubInfo == null) {
            return;
        }
        int inbox = conversationSubInfo.getInbox();
        long shortId = conversationSubInfo.getShortId();
        F3(inbox, conversationSubInfo.getConversationId(), conversationSubInfo.getParentConversationId(), shortId, 0L, conversationSubInfo.getConversationType());
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.conversation_participants_body != null && requestItem.e.body.conversation_participants_body.participants_page != null) {
            return true;
        }
        return false;
    }

    public LoadMemberForSubConversationHandler(IMSdkContext iMSdkContext, IRequestListener<List<Member>> iRequestListener) {
        this(iMSdkContext, iRequestListener, true);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, final Runnable runnable) {
        int iIntValue = ((Integer) requestItem.c[0]).intValue();
        final long jLongValue = ((Long) requestItem.c[1]).longValue();
        Object[] objArr = requestItem.c;
        final String str = (String) objArr[2];
        int iIntValue2 = ((Integer) objArr[3]).intValue();
        if (requestItem.p3() && z3(requestItem)) {
            ParticipantsPage participantsPage = requestItem.e.body.conversation_participants_body.participants_page;
            final String str2 = (String) requestItem.c[4];
            ((ArrayList) this.d).addAll(getConvertUtils().p3(str, participantsPage.participants, null));
            if (participantsPage.has_more.booleanValue()) {
                F3(iIntValue, str, str2, jLongValue, participantsPage.cursor.longValue(), iIntValue2);
                return;
            } else {
                execute("LoadMemberForSubConversationHandler_handleResponse", new ITaskRunnable<Pair<Pair<Conversation, ConversationSubInfo>, List<Member>>>() { // from class: com.bytedance.im.core.internal.link.handler.LoadMemberForSubConversationHandler.1
                    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00aa: MOVE (r5 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:393386), block:B:25:0x00aa */
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Pair<Pair<Conversation, ConversationSubInfo>, List<Member>> LJLJLLL() throws Throwable {
                        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
                        ISQLiteDatabase iSQLiteDatabase;
                        int conversationType;
                        ISQLiteDatabase iSQLiteDatabase2 = null;
                        try {
                            try {
                                iSQLiteDatabaseStartTransaction = LoadMemberForSubConversationHandler.this.getIMDBProxy().startTransaction("saveSingleConversationSubInfo");
                                try {
                                    ConversationSubInfo conversationSubInfo = LoadMemberForSubConversationHandler.this.getIMConversationSubInfoDaoDelegate().get(jLongValue);
                                    if (conversationSubInfo == null) {
                                        LoadMemberForSubConversationHandler.this.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "saveSingleConversationSubInfo", true);
                                        return null;
                                    }
                                    LoadMemberForSubConversationHandler.this.getIMConversationMemberDaoDelegate().deleteConversation(str);
                                    InterfaceC20383414ib iMConversationMemberDaoDelegate = LoadMemberForSubConversationHandler.this.getIMConversationMemberDaoDelegate();
                                    String str3 = str;
                                    if (conversationSubInfo.getConversationType() != 0) {
                                        conversationType = conversationSubInfo.getConversationType();
                                    } else {
                                        conversationType = IMEnum.ConversationType.BC_SUB_CONVERSATION;
                                    }
                                    iMConversationMemberDaoDelegate.insertOrUpdateMember(str3, conversationType, LoadMemberForSubConversationHandler.this.d);
                                    Pair<Pair<Conversation, ConversationSubInfo>, List<Member>> pair = new Pair<>(new Pair(LoadMemberForSubConversationHandler.this.getIMConversationDaoDelegate().getConversation(conversationSubInfo.getParentConversationId()), conversationSubInfo), LoadMemberForSubConversationHandler.this.d);
                                    LoadMemberForSubConversationHandler.this.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "saveSingleConversationSubInfo", true);
                                    return pair;
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.LoadMemberForSubConversationHandler$1", "oru", "java/lang/Exception", ProfileManager.VERSION);
                                    LoadMemberForSubConversationHandler loadMemberForSubConversationHandler = LoadMemberForSubConversationHandler.this;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Exception when saveSingleConversationSubInfo ");
                                    sb.append(e);
                                    loadMemberForSubConversationHandler.loge(StringBuilderCache.release(sb));
                                    Pair<Pair<Conversation, ConversationSubInfo>, List<Member>> pair2 = new Pair<>(null, null);
                                    LoadMemberForSubConversationHandler.this.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "saveSingleConversationSubInfo", true);
                                    return pair2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                iSQLiteDatabase2 = iSQLiteDatabase;
                                LoadMemberForSubConversationHandler.this.getIMDBProxy().endTransaction2(iSQLiteDatabase2, "saveSingleConversationSubInfo", true);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            iSQLiteDatabaseStartTransaction = null;
                        } catch (Throwable th2) {
                            th = th2;
                            LoadMemberForSubConversationHandler.this.getIMDBProxy().endTransaction2(iSQLiteDatabase2, "saveSingleConversationSubInfo", true);
                            throw th;
                        }
                    }
                }, new ITaskCallback<Pair<Pair<Conversation, ConversationSubInfo>, List<Member>>>() { // from class: com.bytedance.im.core.internal.link.handler.LoadMemberForSubConversationHandler.2
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Pair<Pair<Conversation, ConversationSubInfo>, List<Member>> pair) {
                        Pair pair2;
                        Object obj;
                        Pair<Pair<Conversation, ConversationSubInfo>, List<Member>> pair3 = pair;
                        if (LoadMemberForSubConversationHandler.this.e) {
                            Object obj2 = pair3.first;
                            if (obj2 != null && (obj = (pair2 = (Pair) obj2).first) != null && pair2.second != null && ((Conversation) obj).getSubInfo().getShortId() == ((ConversationSubInfo) ((Pair) pair3.first).second).getShortId()) {
                                ConversationListModel conversationListModel = LoadMemberForSubConversationHandler.this.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withOldReason(17);
                                builder.withConversation((Conversation) ((Pair) pair3.first).first);
                                builder.from("LoadMemberForSubConversationHandler_onCallback");
                                conversationListModel.k1(builder.build());
                            }
                            Object obj3 = pair3.second;
                            if (obj3 != null && !((List) obj3).isEmpty()) {
                                LoadMemberForSubConversationHandler.this.getConversationListModel().onLoadMember2(str2, (List) pair3.second);
                            }
                        }
                        LoadMemberForSubConversationHandler.this.getTaskCheckerManager().n.LJI(String.valueOf(jLongValue));
                        LoadMemberForSubConversationHandler.this.n3(pair3.second);
                        runnable.run();
                    }
                });
                return;
            }
        }
        k3(requestItem);
        IMMonitor.LJI(requestItem, false).LIZ();
    }

    public LoadMemberForSubConversationHandler(IMSdkContext iMSdkContext, IRequestListener<List<Member>> iRequestListener, boolean z) {
        super(IMCMD.CONVERSATION_PARTICIPANTS_LIST.getValue(), iMSdkContext, iRequestListener);
        this.d = new ArrayList();
        this.e = z;
    }

    public final long F3(int i, String str, String str2, long j, long j2, int i2) {
        if (j <= 0) {
            return -1L;
        }
        String strValueOf = String.valueOf(j);
        if (getTaskCheckerManager().n.LJFF(strValueOf)) {
            return -1L;
        }
        getTaskCheckerManager().n.LJ(strValueOf);
        ConversationParticipantsListRequestBody.Builder builder = new ConversationParticipantsListRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i2));
        builder.cursor(Long.valueOf(j2));
        ConversationParticipantsListRequestBody conversationParticipantsListRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.conversation_participants_body(conversationParticipantsListRequestBodyBuild);
        return B3(i, builder2.build(), Integer.valueOf(i), Long.valueOf(j), str, Integer.valueOf(i2), str2);
    }
}
