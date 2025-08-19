package com.bytedance.im.core.stranger;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConversationReadInfo;
import com.bytedance.im.core.proto.ConversationRecentMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.Participant;
import com.bytedance.im.core.proto.StrangerConversation;
import com.bytedance.im.core.proto.StrangerInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class StrangerUtil extends MultiInstanceBaseObject implements IStrangerUtil {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerUtil(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void g3(Conversation conversation) {
        int mode;
        if (conversation == null || TextUtils.isEmpty(conversation.getConversationId()) || conversation.getConversationType() != IMEnum.ConversationType.SINGLE_CHAT || conversation.getCoreInfo() == null || (mode = conversation.getCoreInfo().getMode()) < 0) {
            return;
        }
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        boolean z = false;
        String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) conversationId, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 4) {
            long j = getCommonUtil().getLong(strArr[2]);
            long j2 = getCommonUtil().getLong(strArr[3]);
            long uid = getCommonUtil().getUid();
            if (mode == 1 ? uid == j2 : !(mode == 2 ? uid != j : mode != 3 || (uid != j2 && uid != j))) {
                z = true;
            }
        }
        conversation.setStranger(z);
    }

    @Override // com.bytedance.im.core.stranger.IStrangerUtil
    public final void updateConversationWithLastMsg(Conversation conversation, Message message) {
        if (conversation != null && message != null) {
            conversation.setLastMessage(message);
            ConversationExtUtilKt.LJIIZILJ(conversation, this.imSdkContext);
            conversation.setLastMessageIndex(message.getIndex());
            conversation.setUpdatedTime(message.getCreatedAt());
        }
    }

    @Override // com.bytedance.im.core.stranger.IStrangerUtil
    public final void updateConversationWithExt(Conversation conversation, StrangerConversation c) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(c, "c");
        Map<String, String> localExt = conversation.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        Map<String, String> ext = c.ext;
        Intrinsics.checkNotNullExpressionValue(ext, "ext");
        for (Map.Entry<String, String> entry : ext.entrySet()) {
            localExt.put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.bytedance.im.core.stranger.IStrangerUtil
    public final Conversation convertStrangerConversation(int i, StrangerConversation strangerConversation) {
        long jLongValue;
        int iIntValue;
        String str;
        Message message;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        int iIntValue2;
        long jLongValue5;
        int iIntValue3;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        Integer num;
        if (strangerConversation == null) {
            return null;
        }
        Conversation conversation = new Conversation(getModuleDepend());
        conversation.setConversationId(strangerConversation.conversation_id);
        Long l = strangerConversation.conversation_short_id;
        long jLongValue9 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        conversation.setConversationShortId(jLongValue);
        MessageBody messageBody = strangerConversation.last_message;
        if (messageBody != null && (num = messageBody.conversation_type) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = IMEnum.ConversationType.SINGLE_CHAT;
        }
        conversation.setConversationType(iIntValue);
        conversation.setMemberCount(2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(getUid()));
        arrayList.add(Long.valueOf(getConversationModelMultiInstanceExt().getUidFromConversationId(strangerConversation.conversation_id)));
        conversation.setMemberIds(arrayList);
        conversation.setIsMember(true);
        if (i == 2) {
            getIMClient().getBusinessDepend().LIZ("StrangerUtil", "convertStrangerConversation");
        }
        conversation.setInboxType(i);
        MessageBody messageBody2 = strangerConversation.last_message;
        if (messageBody2 == null) {
            message = null;
        } else {
            Map<String, String> map = messageBody2.ext;
            if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(messageBody2.ext.get("s:client_message_id"))) {
                str = messageBody2.ext.get("s:client_message_id");
            } else {
                str = "";
            }
            message = new Message(getModuleDepend());
            message.setUuid(str);
            Long l2 = messageBody2.server_message_id;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            message.setMsgId(jLongValue2);
            message.setSecSender(messageBody2.sec_sender);
            Long l3 = messageBody2.sender;
            if (l3 != null) {
                jLongValue3 = l3.longValue();
            } else {
                jLongValue3 = 0;
            }
            message.setSender(jLongValue3);
            Long l4 = messageBody2.create_time;
            if (l4 != null) {
                jLongValue4 = l4.longValue();
            } else {
                jLongValue4 = 0;
            }
            message.setCreatedAt(jLongValue4);
            Integer num2 = messageBody2.message_type;
            int iIntValue4 = 0;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            message.setMsgType(iIntValue2);
            message.setConversationId(messageBody2.conversation_id);
            Long l5 = messageBody2.conversation_short_id;
            if (l5 != null) {
                jLongValue5 = l5.longValue();
            } else {
                jLongValue5 = 0;
            }
            message.setConversationShortId(jLongValue5);
            Integer num3 = messageBody2.conversation_type;
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 0;
            }
            message.setConversationType(iIntValue3);
            message.setContent(messageBody2.content);
            if (getIMClient().getOptions().autoMergeAttachment) {
                getAttachmentUtils().g3(message);
            }
            message.setDeleted(0);
            message.setMsgStatus(5);
            Long l6 = messageBody2.index_in_conversation;
            if (l6 != null) {
                jLongValue6 = l6.longValue();
            } else {
                jLongValue6 = 0;
            }
            message.setIndex(jLongValue6);
            Long l7 = messageBody2.order_in_conversation;
            if (l7 != null) {
                jLongValue7 = l7.longValue();
            } else {
                jLongValue7 = 0;
            }
            message.setOrderIndex(jLongValue7);
            Long l8 = messageBody2.index_in_conversation_v2;
            if (l8 != null) {
                jLongValue8 = l8.longValue();
            } else {
                jLongValue8 = 0;
            }
            message.setIndexInConversationV2(jLongValue8);
            Integer num4 = messageBody2.status;
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            }
            message.setSvrStatus(iIntValue4);
            message.updatePropertyFromServer(messageBody2);
            Long l9 = messageBody2.version;
            if (l9 != null) {
                jLongValue9 = l9.longValue();
            }
            message.setVersion(jLongValue9);
            message.setExt(messageBody2.ext);
            message.setReadStatus(1);
            ConvertUtils convertUtils = getConvertUtils();
            Map<String, String> map2 = messageBody2.user_profile;
            convertUtils.getClass();
            message.setSenderInfo(ConvertUtils.o3(map2));
        }
        conversation.setLastMessage(message);
        ConversationExtUtilKt.LJIIZILJ(conversation, this.imSdkContext);
        Intrinsics.checkNotNull(message);
        conversation.setLastMessageIndex(message.getIndex());
        conversation.setLastMessageOrderIndex(message.getOrderIndex());
        conversation.setMaxIndexV2(message.getIndexInConversationV2());
        Integer num5 = strangerConversation.badge_count;
        if (num5 != null) {
            conversation.setBadgeCount(num5.intValue());
        }
        conversation.setUnreadCount(strangerConversation.unread.intValue());
        conversation.setUpdatedTime(message.getCreatedAt());
        conversation.setHasMore(true);
        conversation.setStranger(true);
        conversation.setSingleChatMembers(getConvertUtils().p3(strangerConversation.conversation_id, strangerConversation.participants, null));
        updateConversationWithExt(conversation, strangerConversation);
        return conversation;
    }

    public final void h3(Conversation conversation, ConversationRecentMessage recentMsg, Message lastMsg) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(recentMsg, "recentMsg");
        Intrinsics.checkNotNullParameter(lastMsg, "lastMsg");
        Long l = recentMsg.version;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        conversation.setStrangerVersion(jLongValue);
        conversation.setLastMessage(lastMsg);
        ConversationExtUtilKt.LJIIZILJ(conversation, this.imSdkContext);
        conversation.setLastMessageIndex(lastMsg.getIndex());
        conversation.setLastMessageOrderIndex(lastMsg.getOrderIndex());
        conversation.setMaxIndexV2(lastMsg.getIndexInConversationV2());
        conversation.setUpdatedTime(lastMsg.getCreatedAt());
        conversation.setHasMore(true);
        conversation.setStranger(true);
        Integer badge_count = recentMsg.badge_count;
        Intrinsics.checkNotNullExpressionValue(badge_count, "badge_count");
        conversation.setBadgeCount(badge_count.intValue());
        StrangerInfo strangerInfo = recentMsg.stranger_info;
        if (strangerInfo != null) {
            List<Participant> list = strangerInfo.participants;
            if (list != null) {
                conversation.setSingleChatMembers(getConvertUtils().p3(conversation.getConversationId(), list, null));
            }
            Map<String, String> map = recentMsg.stranger_info.ext;
            if (map != null) {
                conversation.getLocalExt().putAll(map);
            }
            ConversationReadInfo conversationReadInfo = recentMsg.stranger_info.read_info;
            if (conversationReadInfo != null) {
                conversation.setReadBadgeCount((int) conversationReadInfo.read_badge_count.longValue());
                Long read_index = conversationReadInfo.read_index;
                Intrinsics.checkNotNullExpressionValue(read_index, "read_index");
                conversation.setReadIndex(read_index.longValue());
                Long read_index_v2 = conversationReadInfo.read_index_v2;
                Intrinsics.checkNotNullExpressionValue(read_index_v2, "read_index_v2");
                conversation.setReadIndexV2(read_index_v2.longValue());
                Map<String, String> localExt = conversation.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("s:read_badge_count_update", ProfileManager.VERSION);
            }
        }
        conversation.setUnreadCount(conversation.getBadgeCount() - conversation.getReadBadgeCount());
    }
}
