package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.DeleteConversationRequestBody;
import com.bytedance.im.core.proto.MuteBadgeCountInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes37.dex */
public class DeleteConversationRequest implements Serializable {

    @SerializedName("badge")
    public int badgeCount;

    @SerializedName("cid")
    public String conversationId;

    @SerializedName("short_id")
    public long conversationShortId;

    @SerializedName("c_type")
    public int conversationType;

    @SerializedName("delete_action")
    public int deleteAction;

    @SerializedName("inbox")
    public int inboxType;

    @SerializedName("index")
    public long lastMsgIndex;

    @SerializedName("index_v2")
    public long lastMsgIndexV2;

    @SerializedName("mute_badge_count_infos")
    public List<MuteBadgeCountInfo> muteBadgeCountInfos;

    @SerializedName("retry_times")
    public int retryTimes;

    @SerializedName("del_time")
    public long userDelTime;

    public DeleteConversationRequestBody toReqBody() {
        DeleteConversationRequestBody.Builder builder = new DeleteConversationRequestBody.Builder();
        builder.conversation_id(this.conversationId);
        builder.conversation_short_id(Long.valueOf(this.conversationShortId));
        builder.conversation_type(Integer.valueOf(this.conversationType));
        builder.last_message_index(Long.valueOf(this.lastMsgIndex));
        builder.last_message_index_v2(Long.valueOf(this.lastMsgIndexV2));
        builder.badge_count(Integer.valueOf(this.badgeCount));
        builder.mute_badge_count_infos(this.muteBadgeCountInfos);
        builder.delete_action(Integer.valueOf(this.deleteAction));
        return builder.build();
    }

    public static DeleteConversationRequest fromReqBody(int i, String str, DeleteConversationRequestBody deleteConversationRequestBody) {
        DeleteConversationRequest deleteConversationRequest = new DeleteConversationRequest();
        deleteConversationRequest.inboxType = i;
        deleteConversationRequest.conversationId = str;
        deleteConversationRequest.conversationShortId = deleteConversationRequestBody.conversation_short_id.longValue();
        deleteConversationRequest.conversationType = deleteConversationRequestBody.conversation_type.intValue();
        deleteConversationRequest.lastMsgIndex = deleteConversationRequestBody.last_message_index.longValue();
        deleteConversationRequest.lastMsgIndexV2 = deleteConversationRequestBody.last_message_index_v2.longValue();
        deleteConversationRequest.badgeCount = deleteConversationRequestBody.badge_count.intValue();
        deleteConversationRequest.muteBadgeCountInfos = deleteConversationRequestBody.mute_badge_count_infos;
        Integer num = deleteConversationRequestBody.delete_action;
        if (num != null) {
            deleteConversationRequest.deleteAction = num.intValue();
        }
        deleteConversationRequest.userDelTime = System.currentTimeMillis();
        return deleteConversationRequest;
    }
}
