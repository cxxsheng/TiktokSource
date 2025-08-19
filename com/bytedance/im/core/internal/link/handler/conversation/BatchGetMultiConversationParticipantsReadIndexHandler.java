package com.bytedance.im.core.internal.link.handler.conversation;

import X.C20387014jB;
import X.RunnableC20387214jD;
import android.util.LongSparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkReadJudgeUnifySettings;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.core.model.P2PReadConversationInfo;
import com.bytedance.im.core.proto.BatchGetConversationParticipantsReadIndexRequestBody;
import com.bytedance.im.core.proto.ConversationParticipantReadIndex;
import com.bytedance.im.core.proto.GetConversationParticipantsReadIndexRequestParam;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantReadIndex;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class BatchGetMultiConversationParticipantsReadIndexHandler extends IMBaseHandler<List<MessageReadStatusModel>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (useHandlerExecutor(16)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHandler$1, reason: invalid class name */
    public class AnonymousClass1 implements ITaskRunnable<Object> {
        public final /* synthetic */ List a;
        public final /* synthetic */ Map b;
        public final /* synthetic */ String c;
        public final /* synthetic */ int d;
        public final /* synthetic */ List e;

        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
        public final Object LJLJLLL() {
            String[] strArr;
            ArrayList arrayList = new ArrayList();
            for (final Conversation conversation : this.a) {
                List<Member> members = conversation.getMembers();
                if ((members != null && !members.isEmpty()) || (members = (List) BatchGetMultiConversationParticipantsReadIndexHandler.this.executeReadBlock("BatchParticipantsReadIndexHandler_getMemberList", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14dj
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return BatchGetMultiConversationParticipantsReadIndexHandler.this.getIMConversationMemberDaoDelegate().getMemberList(conversation.getConversationId());
                    }
                })) != null) {
                    if (!members.isEmpty() && (strArr = (String[]) this.b.get(Integer.valueOf(conversation.getInboxType()))) != null && strArr.length > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Member member : members) {
                            for (String str : strArr) {
                                if (member.getBizRole() != null && member.getBizRole().equals(str)) {
                                    arrayList2.add(Long.valueOf(member.getUid()));
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            GetConversationParticipantsReadIndexRequestParam.Builder builder = new GetConversationParticipantsReadIndexRequestParam.Builder();
                            builder.conversation_id(conversation.getConversationId());
                            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                            builder.user_ids(arrayList2);
                            arrayList.add(builder.build());
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            BatchGetConversationParticipantsReadIndexRequestBody.Builder builder2 = new BatchGetConversationParticipantsReadIndexRequestBody.Builder();
            builder2.request_from(this.c);
            builder2.params(arrayList);
            builder2.min_index_required(Boolean.valueOf(BatchGetMultiConversationParticipantsReadIndexHandler.this.getIMClient().getOptions().isNewMemberCalculateInRead));
            BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBodyBuild = builder2.build();
            RequestBody.Builder builder3 = new RequestBody.Builder();
            builder3.batch_get_conversation_participants_readindex(batchGetConversationParticipantsReadIndexRequestBodyBuild);
            BatchGetMultiConversationParticipantsReadIndexHandler.this.B3(this.d, builder3.build(), this.e);
            return null;
        }

        public AnonymousClass1(List list, Map map, String str, int i, List list2) {
            this.a = list;
            this.b = map;
            this.c = str;
            this.d = i;
            this.e = list2;
        }
    }

    public BatchGetMultiConversationParticipantsReadIndexHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.BATCH_GAT_CONVERSATION_PARTICIPANTS_READINDEX.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.batch_get_conversation_participants_readindex != null) {
            return true;
        }
        return false;
    }

    public final void G3(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            P2PReadConversationInfo p2PReadConversationInfo = (P2PReadConversationInfo) it.next();
            arrayList.add(p2PReadConversationInfo);
            if (p2PReadConversationInfo != null) {
                i = p2PReadConversationInfo.LIZLLL;
                arrayList2.add(p2PReadConversationInfo.LIZ);
                arrayList3.add(p2PReadConversationInfo.LIZIZ);
            }
        }
        BatchGetConversationParticipantsReadIndexRequestBody.Builder builder = new BatchGetConversationParticipantsReadIndexRequestBody.Builder();
        builder.conversation_id(arrayList2);
        builder.conversation_short_id(arrayList3);
        builder.request_from("on_get_ws_msg");
        BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.batch_get_conversation_participants_readindex(batchGetConversationParticipantsReadIndexRequestBodyBuild);
        B3(i, builder2.build(), null, arrayList);
    }

    public BatchGetMultiConversationParticipantsReadIndexHandler(IMSdkContext iMSdkContext, IRequestListener<List<MessageReadStatusModel>> iRequestListener) {
        super(IMCMD.BATCH_GAT_CONVERSATION_PARTICIPANTS_READINDEX.getValue(), iMSdkContext, iRequestListener);
    }

    public final void F3(String str, List list) {
        if (getOptions().enableDistributeInboxTypeToGetReadInfo) {
            HashMap map = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if (!str.equals("conv_update") && !str.equals("sdk_init")) {
                    if (!str.equals("message_model")) {
                        str.equals("on_get_ws_msg");
                    }
                } else if (message.getSender() != getUid()) {
                }
                Conversation conversation = getConversationListModel().getConversation(message.getConversationId());
                if (conversation != null && conversation.getInboxType() >= 0) {
                    int inboxType = conversation.getInboxType();
                    if (!map.containsKey(Integer.valueOf(inboxType))) {
                        map.put(Integer.valueOf(inboxType), new ArrayList());
                    }
                    ((List) map.get(Integer.valueOf(inboxType))).add(message);
                }
            }
            if (map.size() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BatchGetMultiConversationParticipantsReadIndexHandler");
                sb.append(" getByMessage, inboxDistributionMap is null, return");
                logi(StringBuilderCache.release(sb));
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                List<Message> list2 = (List) entry.getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BatchGetMultiConversationParticipantsReadIndexHandler");
                sb2.append(" getByMessage, from + ");
                sb2.append(str);
                sb2.append(", messageListP size = ");
                sb2.append(list2.size());
                logi(StringBuilderCache.release(sb2));
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Map<Integer, String[]> map2 = getIMClient().getOptions().bizRoleWhenFetchConvReadInfo;
                for (Message message2 : list2) {
                    arrayList.add(message2);
                    String conversationId = message2.getConversationId();
                    Conversation conversation2 = getConversationListModel().getConversation(conversationId);
                    if (conversation2 != null) {
                        if (map2 != null && map2.containsKey(Integer.valueOf(conversation2.getInboxType()))) {
                            arrayList4.add(conversation2);
                        } else {
                            arrayList2.add(conversationId);
                            arrayList3.add(Long.valueOf(conversation2.getConversationShortId()));
                        }
                    }
                }
                if (CollectionUtils.LIZ(arrayList)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("BatchGetMultiConversationParticipantsReadIndexHandler");
                    sb3.append(" getByMessage, messageList is null, return");
                    logi(StringBuilderCache.release(sb3));
                } else {
                    if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
                        BatchGetConversationParticipantsReadIndexRequestBody.Builder builder = new BatchGetConversationParticipantsReadIndexRequestBody.Builder();
                        builder.conversation_id(arrayList2);
                        builder.conversation_short_id(arrayList3);
                        builder.request_from(str);
                        builder.min_index_required(Boolean.valueOf(getIMClient().getOptions().isNewMemberCalculateInRead));
                        BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBodyBuild = builder.build();
                        RequestBody.Builder builder2 = new RequestBody.Builder();
                        builder2.batch_get_conversation_participants_readindex(batchGetConversationParticipantsReadIndexRequestBodyBuild);
                        B3(iIntValue, builder2.build(), arrayList);
                    }
                    if (!arrayList4.isEmpty()) {
                        execute("BatchGetMultiConversationParticipantsReadIndexHandler_getFiltered", new AnonymousClass1(arrayList4, map2, str, iIntValue, arrayList), null);
                    }
                }
            }
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator it2 = list.iterator();
        int inboxType2 = 0;
        while (it2.hasNext()) {
            Message message3 = (Message) it2.next();
            if (message3.getSender() == getUid()) {
                arrayList5.add(message3);
                String conversationId2 = message3.getConversationId();
                Conversation conversation3 = getConversationListModel().getConversation(conversationId2);
                if (conversation3 != null) {
                    inboxType2 = conversation3.getInboxType();
                    arrayList6.add(conversationId2);
                    arrayList7.add(Long.valueOf(conversation3.getConversationShortId()));
                }
            }
        }
        BatchGetConversationParticipantsReadIndexRequestBody.Builder builder3 = new BatchGetConversationParticipantsReadIndexRequestBody.Builder();
        builder3.conversation_id(arrayList6);
        builder3.conversation_short_id(arrayList7);
        builder3.request_from(str);
        BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBodyBuild2 = builder3.build();
        RequestBody.Builder builder4 = new RequestBody.Builder();
        builder4.batch_get_conversation_participants_readindex(batchGetConversationParticipantsReadIndexRequestBodyBuild2);
        B3(inboxType2, builder4.build(), arrayList5);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        boolean z;
        final ArrayList arrayList;
        if (requestItem.p3() && z3(requestItem)) {
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!context.isPigeon()) {
                C20387014jB c20387014jB = new C20387014jB(this);
                List<P2PReadConversationInfo> list = (List) requestItem.k3(1);
                if (list != null && list.size() > 0) {
                    HashMap map = new HashMap();
                    for (ConversationParticipantReadIndex conversationParticipantReadIndex : requestItem.e.body.batch_get_conversation_participants_readindex.conversationParticipantsReadIndex) {
                        map.put(conversationParticipantReadIndex.conversation_id, conversationParticipantReadIndex);
                    }
                    long uid = getUid();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processResponse start the currentUid is ");
                    sb.append(uid);
                    logi(StringBuilderCache.release(sb));
                    HashMap map2 = new HashMap();
                    LongSparseArray longSparseArray = new LongSparseArray();
                    for (P2PReadConversationInfo p2PReadConversationInfo : list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("the conversation id is ");
                        sb2.append(p2PReadConversationInfo.LIZ);
                        logi(StringBuilderCache.release(sb2));
                        ConversationParticipantReadIndex conversationParticipantReadIndex2 = (ConversationParticipantReadIndex) map.get(p2PReadConversationInfo.LIZ);
                        Message message = p2PReadConversationInfo.LJFF;
                        if (conversationParticipantReadIndex2 != null && message != null) {
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            for (ParticipantReadIndex participantReadIndex : conversationParticipantReadIndex2.participantReadIndex) {
                                long jLongValue = participantReadIndex.user_id.longValue();
                                if (jLongValue != uid) {
                                    arrayList2.add(Long.valueOf(jLongValue));
                                    if (H3(message, participantReadIndex.index, Long.valueOf(jLongValue))) {
                                        arrayList3.add(Long.valueOf(jLongValue));
                                    }
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                map2.put(message, new Pair(arrayList3, arrayList2));
                            }
                            longSparseArray.put(message.getMsgId(), new MessageReadStatusModel(arrayList3, arrayList2, conversationParticipantReadIndex2.conversation_id, message.getMsgId(), message.getSender()));
                        } else {
                            loge("the ConversationParticipantReadIndex is null");
                        }
                    }
                    I3(map2, longSparseArray, c20387014jB);
                } else {
                    List<Message> list2 = (List) requestItem.k3(0);
                    if (list2 == null) {
                        c20387014jB.LLIIJI(Collections.emptyList());
                    } else {
                        HashMap map3 = new HashMap();
                        for (ConversationParticipantReadIndex conversationParticipantReadIndex3 : requestItem.e.body.batch_get_conversation_participants_readindex.conversationParticipantsReadIndex) {
                            map3.put(conversationParticipantReadIndex3.conversation_id, conversationParticipantReadIndex3);
                        }
                        long uid2 = getUid();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("processResponse start the currentUid is ");
                        sb3.append(uid2);
                        logi(StringBuilderCache.release(sb3));
                        HashMap map4 = new HashMap();
                        LongSparseArray longSparseArray2 = new LongSparseArray();
                        for (Message message2 : list2) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("the message id is ");
                            sb4.append(message2.getMsgId());
                            logi(StringBuilderCache.release(sb4));
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("the message index local value is ");
                            sb5.append(message2.getLocalExt().get("s:message_index_is_local"));
                            logi(StringBuilderCache.release(sb5));
                            final ConversationParticipantReadIndex conversationParticipantReadIndex4 = (ConversationParticipantReadIndex) map3.get(message2.getConversationId());
                            if (conversationParticipantReadIndex4 != null) {
                                ArrayList arrayList4 = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                Conversation conversation = getConversationListModel().getConversation(conversationParticipantReadIndex4.conversation_id);
                                if (conversation != null && conversation.getMemberIds() != null && !conversation.getMemberIds().isEmpty()) {
                                    arrayList5.addAll(conversation.getMemberIds());
                                } else {
                                    arrayList5.addAll((Collection) executeReadBlock("BatchParticipantsReadIndexHandler_processRespV2_getMemberList", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14dm
                                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                        public final Object LJLJLLL() {
                                            return this.a.getIMConversationMemberDaoDelegate().getMemberIdList(conversationParticipantReadIndex4.conversation_id);
                                        }
                                    }));
                                }
                                arrayList5.remove(Long.valueOf(uid2));
                                for (ParticipantReadIndex participantReadIndex2 : conversationParticipantReadIndex4.participantReadIndex) {
                                    if (H3(message2, participantReadIndex2.index, participantReadIndex2.user_id)) {
                                        arrayList4.add(participantReadIndex2.user_id);
                                    }
                                }
                                if (!arrayList4.isEmpty()) {
                                    map4.put(message2, new Pair(arrayList4, arrayList5));
                                }
                                longSparseArray2.put(message2.getMsgId(), new MessageReadStatusModel(arrayList4, arrayList5, conversationParticipantReadIndex4.conversation_id, message2.getMsgId(), message2.getSender()));
                            } else {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("the ConversationParticipantReadIndex ");
                                sb6.append(message2.getConversationId());
                                sb6.append("is null");
                                loge(StringBuilderCache.release(sb6));
                            }
                        }
                        z = true;
                        I3(map4, longSparseArray2, c20387014jB);
                    }
                }
                z = true;
            } else {
                z = true;
                List<P2PReadConversationInfo> list3 = (List) requestItem.k3(1);
                if (list3 != null && list3.size() > 0) {
                    HashMap map5 = new HashMap();
                    arrayList = new ArrayList();
                    for (ConversationParticipantReadIndex conversationParticipantReadIndex5 : requestItem.e.body.batch_get_conversation_participants_readindex.conversationParticipantsReadIndex) {
                        map5.put(conversationParticipantReadIndex5.conversation_id, conversationParticipantReadIndex5);
                    }
                    long uid3 = getUid();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("processResponse start the currentUid is ");
                    sb7.append(uid3);
                    logi(StringBuilderCache.release(sb7));
                    for (P2PReadConversationInfo p2PReadConversationInfo2 : list3) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("the conversation id is ");
                        sb8.append(p2PReadConversationInfo2.LIZ);
                        logi(StringBuilderCache.release(sb8));
                        ConversationParticipantReadIndex conversationParticipantReadIndex6 = (ConversationParticipantReadIndex) map5.get(p2PReadConversationInfo2.LIZ);
                        Message message3 = p2PReadConversationInfo2.LJFF;
                        if (conversationParticipantReadIndex6 != null && message3 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            for (ParticipantReadIndex participantReadIndex3 : conversationParticipantReadIndex6.participantReadIndex) {
                                long jLongValue2 = participantReadIndex3.user_id.longValue();
                                if (jLongValue2 != uid3) {
                                    arrayList6.add(Long.valueOf(jLongValue2));
                                    if (H3(message3, participantReadIndex3.index, Long.valueOf(jLongValue2))) {
                                        arrayList7.add(Long.valueOf(jLongValue2));
                                    }
                                }
                            }
                            arrayList.add(new MessageReadStatusModel(arrayList7, arrayList6, conversationParticipantReadIndex6.conversation_id, message3.getMsgId(), message3.getSender()));
                        } else {
                            loge("the ConversationParticipantReadIndex is null");
                        }
                    }
                } else {
                    List<Message> list4 = (List) requestItem.k3(0);
                    HashMap map6 = new HashMap();
                    arrayList = new ArrayList();
                    for (ConversationParticipantReadIndex conversationParticipantReadIndex7 : requestItem.e.body.batch_get_conversation_participants_readindex.conversationParticipantsReadIndex) {
                        map6.put(conversationParticipantReadIndex7.conversation_id, conversationParticipantReadIndex7);
                    }
                    MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14j8
                        @Override // java.lang.Runnable
                        public final void run() {
                            final BatchGetMultiConversationParticipantsReadIndexHandler batchGetMultiConversationParticipantsReadIndexHandler = this.a;
                            final RequestItem requestItem2 = requestItem;
                            batchGetMultiConversationParticipantsReadIndexHandler.getClass();
                            batchGetMultiConversationParticipantsReadIndexHandler.executeWrite("BatchGetMultiConversationParticipantsReadIndexHandler_processResponse", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14j9
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    batchGetMultiConversationParticipantsReadIndexHandler.getConvReadInfoHelper().h3(requestItem2.e.body.batch_get_conversation_participants_readindex.conversationParticipantsReadIndex);
                                    return null;
                                }
                            });
                        }
                    });
                    long uid4 = getUid();
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("processResponse start the currentUid is ");
                    sb9.append(uid4);
                    logi(StringBuilderCache.release(sb9));
                    for (Message message4 : list4) {
                        final ConversationParticipantReadIndex conversationParticipantReadIndex8 = (ConversationParticipantReadIndex) map6.get(message4.getConversationId());
                        if (conversationParticipantReadIndex8 != null) {
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            Conversation conversation2 = getConversationListModel().getConversation(conversationParticipantReadIndex8.conversation_id);
                            if (conversation2 != null && conversation2.getMemberIds() != null && !conversation2.getMemberIds().isEmpty()) {
                                arrayList9.addAll(conversation2.getMemberIds());
                            } else {
                                arrayList9.addAll((Collection) executeReadBlock("BatchParticipantsReadIndexHandler_processResp_getMemberList", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14dl
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        return this.a.getIMConversationMemberDaoDelegate().getMemberIdList(conversationParticipantReadIndex8.conversation_id);
                                    }
                                }));
                            }
                            arrayList9.remove(Long.valueOf(uid4));
                            for (ParticipantReadIndex participantReadIndex4 : conversationParticipantReadIndex8.participantReadIndex) {
                                if (H3(message4, participantReadIndex4.index, participantReadIndex4.user_id)) {
                                    arrayList8.add(participantReadIndex4.user_id);
                                }
                            }
                            arrayList.add(new MessageReadStatusModel(arrayList8, arrayList9, conversationParticipantReadIndex8.conversation_id, message4.getMsgId(), message4.getSender()));
                        } else {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("the ConversationParticipantReadIndex ");
                            sb10.append(message4.getConversationId());
                            sb10.append("is null");
                            loge(StringBuilderCache.release(sb10));
                        }
                    }
                }
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14jC
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.n3(arrayList);
                    }
                });
            }
        } else {
            z = false;
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14jA
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k3(requestItem);
                }
            });
        }
        IMMonitor.LJI(requestItem, z).LIZ();
    }

    public final boolean H3(Message message, Long l, Long l2) {
        if (ImSdkReadJudgeUnifySettings.LIZ(this.imSdkContext)) {
            return getMessageUtils().p3(message, l, l2);
        }
        if (l2.longValue() != getUid() && !ProfileManager.VERSION.equals(message.getLocalExt().get("s:message_index_is_local")) && l.longValue() >= message.getIndex()) {
            MessageUtils messageUtils = getMessageUtils();
            String strValueOf = String.valueOf(l2);
            messageUtils.getClass();
            if (!MessageUtils.s3(message, strValueOf)) {
                return true;
            }
        }
        return false;
    }

    public final void I3(Map map, final LongSparseArray longSparseArray, final C20387014jB c20387014jB) {
        if (!((HashMap) map).isEmpty()) {
            getIMClient().getBridge().transformSafeReaders(map, new Function2() { // from class: X.14j6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    BatchGetMultiConversationParticipantsReadIndexHandler batchGetMultiConversationParticipantsReadIndexHandler = this.a;
                    LongSparseArray longSparseArray2 = longSparseArray;
                    ITaskCallback iTaskCallback = c20387014jB;
                    Map map2 = (Map) obj;
                    batchGetMultiConversationParticipantsReadIndexHandler.getClass();
                    if (map2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < longSparseArray2.size(); i++) {
                            long jKeyAt = longSparseArray2.keyAt(i);
                            MessageReadStatusModel messageReadStatusModel = (MessageReadStatusModel) longSparseArray2.get(jKeyAt);
                            if (messageReadStatusModel != null) {
                                List<Long> list = (List) map2.get(Long.valueOf(jKeyAt));
                                if (list != null) {
                                    messageReadStatusModel.LIZ = list;
                                    messageReadStatusModel.LJFF = list.size();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("transformMessageReadStatusModelList msgId=");
                                    sb.append(jKeyAt);
                                    sb.append(", readUidList=");
                                    sb.append(Arrays.toString(list.toArray()));
                                    batchGetMultiConversationParticipantsReadIndexHandler.logi(StringBuilderCache.release(sb));
                                }
                                arrayList.add(messageReadStatusModel);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("transformMessageReadStatusModelList msgId=");
                                sb2.append(jKeyAt);
                                sb2.append(" messageReadStatusModel is null");
                                batchGetMultiConversationParticipantsReadIndexHandler.logi(StringBuilderCache.release(sb2));
                            }
                        }
                        if (ThreadUtils.LIZIZ()) {
                            iTaskCallback.LLIIJI(arrayList);
                        } else {
                            batchGetMultiConversationParticipantsReadIndexHandler.getIMHandlerCenter().postRunnable(new RunnableC20387214jD(iTaskCallback, arrayList));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < longSparseArray.size(); i++) {
            Object obj = longSparseArray.get(longSparseArray.keyAt(i));
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        if (ThreadUtils.LIZIZ()) {
            c20387014jB.LLIIJI(arrayList);
        } else {
            getIMHandlerCenter().postRunnable(new RunnableC20387214jD(c20387014jB, arrayList));
        }
    }
}
