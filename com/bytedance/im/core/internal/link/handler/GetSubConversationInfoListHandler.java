package com.bytedance.im.core.internal.link.handler;

import android.util.Pair;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.GetSubConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.GetSubConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.LoadMemberForSubConversationHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.SubConversation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes37.dex */
public final class GetSubConversationInfoListHandler extends IMBaseHandler {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    public GetSubConversationInfoListHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_SUB_CONVERSATION_LIST.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_sub_conversation_list_body != null && requestItem.e.body.get_sub_conversation_list_body.sub_conversation_list != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        final int iIntValue = requestItem.d.inbox_type.intValue();
        final Map map = (Map) requestItem.c[0];
        if (requestItem.p3() && z3(requestItem)) {
            final HashSet hashSet = new HashSet();
            execute("GetSubConversationInfoListHandler_handleResponse", new ITaskRunnable() { // from class: X.14h6
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationSubInfo conversationSubInfoF3;
                    List listP3;
                    Boolean bool;
                    GetSubConversationInfoListHandler getSubConversationInfoListHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    Map map2 = map;
                    Set set = hashSet;
                    getSubConversationInfoListHandler.getClass();
                    List<SubConversation> list = requestItem2.e.body.get_sub_conversation_list_body.sub_conversation_list;
                    if (list == null || list.isEmpty()) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (SubConversation subConversation : list) {
                        if (map2.get(subConversation.sub_con_short_id) != null && (conversationSubInfoF3 = GetSubConversationInfoHandler.F3(getSubConversationInfoListHandler.imSdkContext, subConversation, "GetSubConversationInfoListHandler")) != null) {
                            if (subConversation.first_page_participants != null) {
                                listP3 = getSubConversationInfoListHandler.getConvertUtils().p3(conversationSubInfoF3.getConversationId(), subConversation.first_page_participants.participants, null);
                            } else {
                                listP3 = null;
                            }
                            arrayList.add(new Pair(conversationSubInfoF3, listP3));
                            ParticipantsPage participantsPage = subConversation.first_page_participants;
                            if (participantsPage != null && (bool = participantsPage.has_more) != null && bool.booleanValue()) {
                                set.add(subConversation.sub_con_short_id);
                            }
                        }
                    }
                    return arrayList;
                }
            }, new ITaskCallback() { // from class: X.14h5
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    GetSubConversationInfoListHandler getSubConversationInfoListHandler = this.a;
                    Set set = hashSet;
                    int i = iIntValue;
                    List list = (List) obj;
                    getSubConversationInfoListHandler.getClass();
                    if (list != null && !list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Object obj2 = ((Pair) it.next()).first;
                            if (obj2 == null) {
                                getSubConversationInfoListHandler.loge("buildConvListWithConvSubInfo subInfo is null");
                            } else {
                                ConversationSubInfo conversationSubInfo = (ConversationSubInfo) obj2;
                                Conversation conversationI3 = getSubConversationInfoListHandler.imSdkContext.LJIIIZ().LJIILL().i3(conversationSubInfo.getParentConversationId());
                                if (conversationI3 == null) {
                                    getSubConversationInfoListHandler.loge("buildConvListWithConvSubInfo getConversationAsync result is null");
                                } else {
                                    if (conversationI3.getSubInfo() != null && conversationI3.getSubInfo().getShortId() == conversationSubInfo.getShortId()) {
                                        arrayList.add(conversationI3);
                                    }
                                    if (set.contains(Long.valueOf(conversationSubInfo.getShortId()))) {
                                        new LoadMemberForSubConversationHandler(getSubConversationInfoListHandler.imSdkContext).G3(conversationSubInfo);
                                    }
                                    if (ImSdkWaitCheckerOptAB.LIZ(getSubConversationInfoListHandler.imSdkContext)) {
                                        getSubConversationInfoListHandler.getDelayTaskWrapperManager().b.j3(i, Long.valueOf(conversationSubInfo.getShortId()));
                                    } else {
                                        getSubConversationInfoListHandler.getWaitChecker().t3(i, Long.valueOf(conversationSubInfo.getShortId()));
                                    }
                                }
                            }
                        }
                        ConversationListModel conversationListModel = getSubConversationInfoListHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withOldReason(17);
                        builder.LIZ.LIZLLL = true;
                        builder.from("GetSubConversationInfoListHandler_afterProcessResponse");
                        builder.LIZ.conversations = (Conversation[]) arrayList.toArray(new Conversation[arrayList.size()]);
                        conversationListModel.k1(builder.build());
                    }
                }
            });
        }
    }
}
