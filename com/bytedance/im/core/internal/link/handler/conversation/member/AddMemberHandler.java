package com.bytedance.im.core.internal.link.handler.conversation.member;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.member.AddMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.SecurityUtils;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.ConversationAddParticipantsRequestBody;
import com.bytedance.im.core.proto.ConversationAddParticipantsResponseBody;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.SecUidPair;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public final class AddMemberHandler extends IMBaseHandler<List<Member>> {
    public long d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    public AddMemberHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.ADD_CONVERSATION_PARTICIPANTS.getValue(), iMSdkContext);
        this.d = -1L;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.conversation_add_participants_body != null && requestItem.e.body.conversation_add_participants_body.status != null && requestItem.e.body.conversation_add_participants_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue()) {
            return true;
        }
        return false;
    }

    public AddMemberHandler(IMSdkContext iMSdkContext, IRequestListener<List<Member>> iRequestListener) {
        super(IMCMD.ADD_CONVERSATION_PARTICIPANTS.getValue(), iMSdkContext, iRequestListener);
        this.d = -1L;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.14gE] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        boolean z;
        Object arrayList;
        final ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody;
        String str;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        final String str2 = (String) requestItem.k3(0);
        Object[] objArr = requestItem.c;
        if (objArr != null && 1 < objArr.length) {
            arrayList = objArr[1];
        } else {
            arrayList = new ArrayList();
        }
        final List list = (List) arrayList;
        final int iL3 = requestItem.l3();
        final int size = list.size();
        ResponseBody responseBody = requestItem.e.body;
        if (responseBody != null) {
            conversationAddParticipantsResponseBody = responseBody.conversation_add_participants_body;
        } else {
            conversationAddParticipantsResponseBody = null;
        }
        if (z) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable(conversationAddParticipantsResponseBody, list, str2, iL3, requestItem) { // from class: X.14ie
                public final /* synthetic */ ConversationAddParticipantsResponseBody b;
                public final /* synthetic */ List c;
                public final /* synthetic */ String d;
                public final /* synthetic */ RequestItem e;

                {
                    this.e = requestItem;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    int conversationType;
                    HashMap map;
                    ArrayList arrayList2;
                    Long l;
                    AddMemberHandler addMemberHandler = this.a;
                    ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody2 = this.b;
                    List<Long> list2 = this.c;
                    String str3 = this.d;
                    RequestItem requestItem2 = this.e;
                    addMemberHandler.getClass();
                    List<Long> list3 = conversationAddParticipantsResponseBody2.failed_participants;
                    if (list3 != null) {
                        list2.removeAll(list3);
                    }
                    long largestOrder = addMemberHandler.getIMConversationMemberDaoDelegate().getLargestOrder(str3);
                    Conversation conversationH3 = addMemberHandler.getIMConversationDaoReadDelegate().h3(str3, "AddMember", true);
                    if (addMemberHandler.d > 0 && conversationH3 == null) {
                        conversationH3 = new Conversation(addMemberHandler.getModuleDepend());
                        conversationH3.setConversationId(str3);
                        conversationH3.setConversationShortId(addMemberHandler.d);
                        if (str3.contains(Constants.COLON_SEPARATOR)) {
                            addMemberHandler.getIMClient().getBusinessDepend().LIZ("add_member_conv_type", "localCreateConversation");
                        }
                        conversationH3.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
                        conversationH3.setIsMember(true);
                        HashMap map2 = new HashMap();
                        map2.put("s:conv_wait_info", ProfileManager.VERSION);
                        conversationH3.setLocalExt(map2);
                        conversationH3.setLegalUid(addMemberHandler.getUid());
                        if (addMemberHandler.getDebugConfigUtils().isDebug()) {
                            conversationH3.setLegalFrom("AddMemberHandler");
                        }
                        addMemberHandler.getIMConversationDaoDelegate().insertConversation(conversationH3);
                    }
                    InterfaceC20383414ib iMConversationMemberDaoDelegate = addMemberHandler.getIMConversationMemberDaoDelegate();
                    if (conversationH3 == null) {
                        conversationType = -1;
                    } else {
                        conversationType = conversationH3.getConversationType();
                    }
                    ConvertUtils convertUtils = addMemberHandler.getConvertUtils();
                    List<SecUidPair> list4 = conversationAddParticipantsResponseBody2.sec_success_participants;
                    if (list4 != null && !list4.isEmpty()) {
                        map = new HashMap();
                        for (SecUidPair secUidPair : list4) {
                            if (secUidPair != null && (l = secUidPair.uid) != null) {
                                map.put(l, secUidPair.sec_uid);
                            }
                        }
                    } else {
                        map = null;
                    }
                    convertUtils.getClass();
                    if (list2 != null && list2.size() != 0) {
                        arrayList2 = new ArrayList();
                        for (Long l2 : list2) {
                            if (l2 != null) {
                                largestOrder++;
                                Member member = new Member();
                                member.setConversationId(str3);
                                member.setSortOrder(largestOrder);
                                member.setUid(l2.longValue());
                                member.setSilent(BlockStatus.UNBLOCK.getValue());
                                member.setSilentUtilTime(0L);
                                if (map != null) {
                                    member.setSecUid((String) map.get(l2));
                                }
                                arrayList2.add(member);
                            }
                        }
                    } else {
                        arrayList2 = null;
                    }
                    iMConversationMemberDaoDelegate.insertOrUpdateMember(str3, conversationType, arrayList2, null);
                    if (conversationH3 != null) {
                        if (requestItem2.e != null) {
                            if (requestItem2.e.inbox_type.intValue() == 2) {
                                addMemberHandler.getIMClient().getBusinessDepend().LIZ("addMemberHandler", "handleResponse");
                            }
                            conversationH3.setInboxType(requestItem2.e.inbox_type.intValue());
                            addMemberHandler.getIMConversationDaoDelegate().LJIIZILJ(conversationH3);
                        }
                        if (list2.contains(Long.valueOf(addMemberHandler.getUid()))) {
                            conversationH3.setIsMember(true);
                        }
                        conversationH3.setMemberCount(conversationH3.getMemberCount() + list2.size());
                        addMemberHandler.getIMConversationDaoDelegate().LJJJJLI(conversationH3);
                    }
                    return new Pair(conversationH3, addMemberHandler.getIMConversationMemberDaoDelegate().getMemberList(str3, list2));
                }
            };
            final ?? r11 = new ITaskCallback() { // from class: X.14gE
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    AddMemberHandler addMemberHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    String str3 = str2;
                    int i = size;
                    Runnable runnable2 = runnable;
                    Pair pair = (Pair) obj;
                    ConversationListModel conversationListModel = addMemberHandler.getConversationListModel();
                    List<Member> list2 = (List) pair.second;
                    conversationListModel.getClass();
                    if (list2 != null && !list2.isEmpty()) {
                        conversationListModel.getObserverUtils().onAddMembers(list2);
                        Iterator it = ((CopyOnWriteArraySet) conversationListModel.i).iterator();
                        while (it.hasNext()) {
                            ((IConversationObserver) it.next()).onAddMembers(list2);
                        }
                    }
                    if (pair.first != null) {
                        ConversationListModel conversationListModel2 = addMemberHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation((Conversation) pair.first);
                        builder.withOldReason(1);
                        builder.withNewReason(IMEnum.ConversationChangeReason.MEMBER_CHANGE);
                        builder.from("AddMemberHandler");
                        builder.LIZ.LIZJ = true;
                        conversationListModel2.k1(builder.build());
                    }
                    addMemberHandler.p3(pair.second, requestItem2);
                    IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                    iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str3);
                    iMEventMonitorBuilderLJI.LIZJ.put("total_count", Integer.valueOf(i));
                    iMEventMonitorBuilderLJI.LIZJ.put("count", Integer.valueOf(((List) pair.second).size()));
                    iMEventMonitorBuilderLJI.LIZ();
                    runnable2.run();
                }
            };
            final Pair pair = (Pair) iTaskRunnable.LJLJLLL();
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14e1
                @Override // java.lang.Runnable
                public final void run() {
                    r11.LLIIJI(pair);
                }
            });
            return;
        }
        k3(requestItem);
        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
        iMEventMonitorBuilderLJI.LIZJ.put("total_count", Integer.valueOf(size));
        iMEventMonitorBuilderLJI.LIZ();
        if (conversationAddParticipantsResponseBody == null || (str = conversationAddParticipantsResponseBody.check_message) == null) {
            return;
        }
        SecurityUtils.LIZ(this.imSdkContext, str, new Function1() { // from class: X.14e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AddMemberHandler addMemberHandler = this.a;
                RequestItem requestItem2 = requestItem;
                addMemberHandler.getClass();
                if (((Boolean) obj).booleanValue()) {
                    addMemberHandler.B3(requestItem2.d.inbox_type.intValue(), requestItem2.d.body, requestItem2.c);
                    return null;
                }
                return null;
            }
        });
    }

    public final long F3(String str, List<Long> list, Map<String, String> map) {
        Conversation conversation;
        if (list == null || list.isEmpty() || (conversation = getConversationListModel().getConversation(str)) == null) {
            return -1L;
        }
        return G3(str, conversation.getConversationShortId(), list, conversation.getConversationType(), conversation.getInboxType(), map);
    }

    public final long G3(String str, long j, List<Long> list, int i, int i2, Map<String, String> map) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            ConversationAddParticipantsRequestBody.Builder builder = new ConversationAddParticipantsRequestBody.Builder();
            builder.conversation_id(str);
            builder.conversation_short_id(Long.valueOf(j));
            builder.conversation_type(Integer.valueOf(i));
            builder.participants(list);
            if (map != null) {
                builder.biz_ext(map);
            }
            ConversationAddParticipantsRequestBody conversationAddParticipantsRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.conversation_add_participants_body(conversationAddParticipantsRequestBodyBuild);
            return B3(i2, builder2.build(), str, list, Integer.valueOf(i));
        }
        return -1L;
    }
}
