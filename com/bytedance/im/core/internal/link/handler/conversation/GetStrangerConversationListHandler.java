package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.IStrangerHandler;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.StrangerModel;
import com.bytedance.im.core.proto.GetStrangerConversationListResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.StrangerConversation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class GetStrangerConversationListHandler extends IMBaseHandler<List<Conversation>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_stranger_conversation_body != null) {
            return true;
        }
        return false;
    }

    public GetStrangerConversationListHandler(IMSdkContext iMSdkContext, IRequestListener<List<Conversation>> iRequestListener) {
        super(IMCMD.GET_STRANGER_CONVERSATION_LIST.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        ArrayList arrayList;
        long jLongValue;
        boolean zBooleanValue;
        Message messageW3;
        int iIntValue = 0;
        if (requestItem.p3() && z3(requestItem)) {
            GetStrangerConversationListResponseBody getStrangerConversationListResponseBody = requestItem.e.body.get_stranger_conversation_body;
            List<StrangerConversation> list = getStrangerConversationListResponseBody.conversation_list;
            ConvertUtils convertUtils = getConvertUtils();
            convertUtils.getClass();
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList();
                for (StrangerConversation strangerConversation : list) {
                    if (convertUtils.getMessageUtils().t3(strangerConversation.last_message) && (messageW3 = convertUtils.w3(strangerConversation.last_message)) != null) {
                        convertUtils.getIMClient().getBridge().attachMessageContent(messageW3, true);
                        Conversation conversation = new Conversation(convertUtils.getModuleDepend());
                        conversation.setConversationId(strangerConversation.conversation_id);
                        conversation.setConversationShortId(strangerConversation.conversation_short_id.longValue());
                        conversation.setConversationType(messageW3.getConversationType());
                        conversation.setMemberCount(2);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Long.valueOf(convertUtils.getUid()));
                        arrayList2.add(Long.valueOf(convertUtils.getConversationModelMultiInstanceExt().getUidFromConversationId(strangerConversation.conversation_id)));
                        conversation.setMemberIds(arrayList2);
                        conversation.setIsMember(true);
                        conversation.setInboxType(0);
                        conversation.setLastMessage(messageW3);
                        ConversationExtUtilKt.LJIIZILJ(conversation, convertUtils.imSdkContext);
                        conversation.setLastMessageIndex(messageW3.getIndex());
                        conversation.setMaxIndexV2(messageW3.getIndexInConversationV2());
                        Integer num = strangerConversation.badge_count;
                        if (num != null) {
                            conversation.setBadgeCount(num.intValue());
                        }
                        conversation.setUnreadCount(strangerConversation.unread.intValue());
                        conversation.setHasMore(false);
                        conversation.setStranger(true);
                        conversation.setUpdatedTime(messageW3.getCreatedAt());
                        arrayList.add(conversation);
                    }
                }
            } else {
                arrayList = null;
            }
            Long l = getStrangerConversationListResponseBody.next_cursor;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            Boolean bool = getStrangerConversationListResponseBody.has_more;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            o3(arrayList, jLongValue, zBooleanValue);
            StrangerModel strangerModel = getStrangerModel();
            Integer num2 = getStrangerConversationListResponseBody.total_unread;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            if (iIntValue != strangerModel.a && iIntValue >= 0) {
                strangerModel.a = iIntValue;
                Iterator it = ((HashSet) strangerModel.d).iterator();
                while (it.hasNext()) {
                    ((IStrangerHandler) it.next()).onTotalUnreadRefresh(iIntValue);
                }
            }
            IMMonitor.LJI(requestItem, true).LIZ();
            return;
        }
        IMMonitor.LJI(requestItem, false).LIZ();
        k3(requestItem);
    }
}
