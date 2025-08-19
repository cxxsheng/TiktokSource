package com.bytedance.im.core.internal.db.conversation;

import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationDaoUtil {
    void fillConversationWithFullInfo(Conversation conversation, IMConversationBuildParams iMConversationBuildParams, List<Long> list, List<? extends Member> list2, Map<String, String> map, Message message);

    void updateConversationInfo(Conversation conversation, Message message, ConversationCoreInfo conversationCoreInfo, ConversationSettingInfo conversationSettingInfo, List<Message> list);
}
