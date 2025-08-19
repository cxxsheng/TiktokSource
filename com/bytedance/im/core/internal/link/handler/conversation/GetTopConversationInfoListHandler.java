package com.bytedance.im.core.internal.link.handler.conversation;

import android.util.Pair;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetTopConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantsPage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes37.dex */
public final class GetTopConversationInfoListHandler extends IMBaseHandler<List<Conversation>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    public GetTopConversationInfoListHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATION_INFO_LIST_BY_TOP_V2.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_conversation_info_list_by_top_v2_body != null && requestItem.e.body.get_conversation_info_list_by_top_v2_body.conversation_info_list != null) {
            return true;
        }
        return false;
    }

    public GetTopConversationInfoListHandler(IMSdkContext iMSdkContext, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        super(IMCMD.GET_CONVERSATION_INFO_LIST_BY_TOP_V2.getValue(), iMSdkContext, iPageRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            final HashSet hashSet = new HashSet();
            final int iIntValue = requestItem.e.inbox_type.intValue();
            final List<ConversationInfoV2> list = requestItem.e.body.get_conversation_info_list_by_top_v2_body.conversation_info_list;
            final boolean zBooleanValue = requestItem.e.body.get_conversation_info_list_by_top_v2_body.has_more.booleanValue();
            final long jLongValue = requestItem.e.body.get_conversation_info_list_by_top_v2_body.next_cursor.longValue();
            final long jLIZ = KtUtils.LIZ(requestItem);
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14e2
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() throws Throwable {
                    Boolean bool;
                    GetTopConversationInfoListHandler getTopConversationInfoListHandler = this.a;
                    int i = iIntValue;
                    Set set = hashSet;
                    List<ConversationInfoV2> list2 = list;
                    long j = jLIZ;
                    getTopConversationInfoListHandler.getClass();
                    if (list2 != null && !list2.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (ConversationInfoV2 conversationInfoV2 : list2) {
                            SaveConvResult saveConvResultJ3 = getTopConversationInfoListHandler.getGetConversationInfoHandlerMultiInstanceExt().j3(i, 0L, conversationInfoV2, false, j);
                            if (saveConvResultJ3 != null && saveConvResultJ3.LIZIZ != null) {
                                arrayList.add(new Pair(saveConvResultJ3.LIZIZ, Boolean.valueOf(saveConvResultJ3.LIZJ)));
                                ParticipantsPage participantsPage = conversationInfoV2.first_page_participants;
                                if (participantsPage != null && (bool = participantsPage.has_more) != null && bool.booleanValue()) {
                                    set.add(conversationInfoV2.conversation_id);
                                }
                            }
                        }
                        return arrayList;
                    }
                    return null;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14e5
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    GetTopConversationInfoListHandler getTopConversationInfoListHandler = this.a;
                    Set set = hashSet;
                    RequestItem requestItem2 = requestItem;
                    long j = jLongValue;
                    boolean z = zBooleanValue;
                    List<Pair> list2 = (List) obj;
                    getTopConversationInfoListHandler.getClass();
                    ArrayList arrayList = new ArrayList();
                    if (list2 != null && !list2.isEmpty()) {
                        for (Pair pair : list2) {
                            arrayList.add(pair.first);
                            if (((Boolean) pair.second).booleanValue() && set.contains(((Conversation) pair.first).getConversationId())) {
                                new LoadMemberHandler(getTopConversationInfoListHandler.imSdkContext).G3(((Conversation) pair.first).getConversationId());
                            }
                        }
                    }
                    IMMonitor.LJI(requestItem2, true).LIZ();
                    getTopConversationInfoListHandler.o3(arrayList, j, z);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("GetTopConversationInfoListHandler_handleResponse", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        IMMonitor.LJI(requestItem, false).LIZ();
        k3(requestItem);
    }
}
