package com.bytedance.im.core.model;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes37.dex */
public class UpdateConversationInfo {
    public String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public HashSet<IMEnum.ConversationChangeReason> LJFF;
    public boolean LJI;
    public TraceLog LJII;
    public Conversation conversation;
    public Conversation[] conversations;

    public UpdateConversationInfo() {
    }

    public int getOldReason() {
        return this.LJ;
    }

    public boolean isBatchConversations() {
        Conversation[] conversationArr = this.conversations;
        if (conversationArr != null && conversationArr.length > 0) {
            return true;
        }
        return false;
    }

    public static class Builder {
        public final UpdateConversationInfo LIZ = new UpdateConversationInfo();

        public UpdateConversationInfo build() {
            UpdateConversationInfo updateConversationInfo = this.LIZ;
            if (updateConversationInfo.LJII == null) {
                updateConversationInfo.LJII = new TraceLog();
            }
            UpdateConversationInfo updateConversationInfo2 = this.LIZ;
            String str = updateConversationInfo2.LIZ;
            if (str != null) {
                updateConversationInfo2.LJII.LIZIZ(str, true);
            }
            return this.LIZ;
        }

        public Builder from(String str) {
            this.LIZ.LIZ = str;
            return this;
        }

        public Builder withConversation(Conversation conversation) {
            this.LIZ.conversation = conversation;
            return this;
        }

        public Builder withOldReason(int i) {
            this.LIZ.LJ = i;
            return this;
        }

        public final void LIZ(List list) {
            this.LIZ.conversations = (Conversation[]) list.toArray(new Conversation[0]);
        }

        public Builder withNewReason(IMEnum.ConversationChangeReason conversationChangeReason) {
            UpdateConversationInfo updateConversationInfo = this.LIZ;
            if (updateConversationInfo.LJFF == null) {
                updateConversationInfo.LJFF = new HashSet<>();
            }
            this.LIZ.LJFF.add(conversationChangeReason);
            return this;
        }
    }

    public final boolean LIZ() {
        HashSet<IMEnum.ConversationChangeReason> hashSet = this.LJFF;
        if (hashSet != null) {
            if (hashSet.contains(IMEnum.ConversationChangeReason.MSG_UPDATE) || this.LJFF.contains(IMEnum.ConversationChangeReason.DRAFT_CHANGE) || this.LJFF.contains(IMEnum.ConversationChangeReason.REFRESH_ALL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String toString() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateConversationInfo{conversations=");
        Conversation[] conversationArr = this.conversations;
        String conversationId = "null";
        if (conversationArr == null || conversationArr.length <= 0) {
            strRelease = "null";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("size");
            sb2.append(this.conversations.length);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append(", conversation=");
        Conversation conversation = this.conversation;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        sb.append(conversationId);
        sb.append(", from='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", needUpdateLastMsgUuid=");
        sb.append(this.LIZIZ);
        sb.append(", needCalUnread=");
        sb.append(this.LIZJ);
        sb.append(", recordIfSyncing=");
        sb.append(this.LIZLLL);
        sb.append(", reason=");
        sb.append(this.LJ);
        sb.append(", newReasons=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
