package com.bytedance.im.core.internal.link.handler.conversation.member;

import android.util.LongSparseArray;
import android.util.Pair;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.member.BatchUpdateMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.BatchUpdateConversationParticipantResponseBody;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Participant;
import com.bytedance.im.core.proto.UpdateConversationParticipantResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public final class BatchUpdateMemberHandler extends IMBaseHandler<BatchUpdateConversationParticipantResponseBody> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.batch_update_conversation_participant_body != null) {
            return true;
        }
        return false;
    }

    public BatchUpdateMemberHandler(IMSdkContext iMSdkContext, IRequestListener<BatchUpdateConversationParticipantResponseBody> iRequestListener) {
        super(IMCMD.BATCH_UPDATE_CONVERSATION_PARTICIPANT.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.14kk] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        final String str = (String) requestItem.k3(0);
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
            iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str);
            iMEventMonitorBuilderLJI.LIZ();
            k3(requestItem);
            return;
        }
        BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody = requestItem.e.body.batch_update_conversation_participant_body;
        final List<UpdateConversationParticipantResult> list = batchUpdateConversationParticipantResponseBody.success_participants;
        final Conversation conversation = getConversationListModel().getConversation(str);
        if (!CollectionUtils.LIZ(list) && conversation != null) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14kl
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    BatchUpdateMemberHandler batchUpdateMemberHandler = this.a;
                    String str2 = str;
                    Conversation conversation2 = conversation;
                    List<UpdateConversationParticipantResult> list2 = list;
                    batchUpdateMemberHandler.getClass();
                    int conversationType = conversation2.getConversationType();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (UpdateConversationParticipantResult updateConversationParticipantResult : list2) {
                        if (updateConversationParticipantResult != null && updateConversationParticipantResult.participant != null) {
                            arrayList2.add(updateConversationParticipantResult.participant.user_id);
                        }
                    }
                    List<Member> memberList = batchUpdateMemberHandler.getIMConversationMemberDaoDelegate().getMemberList(str2, arrayList2);
                    LongSparseArray longSparseArray = new LongSparseArray();
                    for (Member member : memberList) {
                        longSparseArray.put(member.getUid(), member);
                    }
                    Iterator it = list2.iterator();
                    while (true) {
                        Member member2 = null;
                        if (it.hasNext()) {
                            UpdateConversationParticipantResult updateConversationParticipantResult2 = (UpdateConversationParticipantResult) it.next();
                            if (updateConversationParticipantResult2 != null && updateConversationParticipantResult2.participant != null) {
                                Participant participant = updateConversationParticipantResult2.participant;
                                long jLongValue = participant.user_id.longValue();
                                ConvertUtils convertUtils = batchUpdateMemberHandler.getConvertUtils();
                                Member member3 = (Member) longSparseArray.get(jLongValue);
                                convertUtils.getClass();
                                if (participant.user_id != null) {
                                    member2 = new Member();
                                    if (member3 != null) {
                                        member2 = member3;
                                    } else {
                                        member2.setConversationId(str2);
                                        Long l = participant.sort_order;
                                        if (l != null) {
                                            member2.setSortOrder(l.longValue());
                                        }
                                    }
                                    member2.setUid(participant.user_id.longValue());
                                    member2.setSecUid(participant.sec_uid);
                                    Integer num = participant.role;
                                    if (num != null) {
                                        member2.setRole(num.intValue());
                                    }
                                    member2.setAlias(participant.alias);
                                    BlockStatus blockStatus = participant.blocked;
                                    if (blockStatus != null) {
                                        member2.setSilent(blockStatus.getValue());
                                    }
                                    Long l2 = participant.left_block_time;
                                    if (l2 != null && l2.longValue() > 0) {
                                        member2.setSilentUtilTime(System.currentTimeMillis() + convertUtils.getIMClient().getBridge().getDeltaTimeFromServer() + (participant.left_block_time.longValue() * 1000));
                                    } else {
                                        member2.setSilentUtilTime(-1L);
                                    }
                                }
                                arrayList.add(member2);
                            }
                        } else {
                            return new Pair(Boolean.valueOf(batchUpdateMemberHandler.getIMConversationMemberDaoDelegate().insertOrUpdateMember(str2, conversationType, arrayList, null)), arrayList);
                        }
                    }
                }
            };
            final ?? r3 = new ITaskCallback() { // from class: X.14kk
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    BatchUpdateMemberHandler batchUpdateMemberHandler = this.a;
                    Pair pair = (Pair) obj;
                    batchUpdateMemberHandler.getClass();
                    if (pair != null && ((Boolean) pair.first).booleanValue()) {
                        batchUpdateMemberHandler.getConversationListModel().onUpdateMembers((List) pair.second);
                    }
                }
            };
            final Pair pair = (Pair) iTaskRunnable.LJLJLLL();
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14km
                @Override // java.lang.Runnable
                public final void run() {
                    r3.LLIIJI(pair);
                }
            });
        }
        n3(batchUpdateConversationParticipantResponseBody);
        IMEventMonitorBuilder iMEventMonitorBuilderLJI2 = IMMonitor.LJI(requestItem, true);
        iMEventMonitorBuilderLJI2.LIZJ.put("conversation_id", str);
        iMEventMonitorBuilderLJI2.LIZ();
    }
}
