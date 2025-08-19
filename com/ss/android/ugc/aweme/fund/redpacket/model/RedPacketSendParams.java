package com.ss.android.ugc.aweme.fund.redpacket.model;

import X.C2185501AYn;
import X.C2185511AYo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class RedPacketSendParams implements Serializable {
    public static final C2185511AYo Companion = new Object() { // from class: X.1AYo
    };
    public String configId;
    public final String conversationId;
    public final String conversationShortId;
    public long delayTime;
    public String enterFrom;
    public String enterMethod;
    public FansCreatorRedPacketInfo fansCreatorRedPacketInfo;
    public int groupMemberCount;
    public long invokeTime;
    public boolean isFanGroupOwner;
    public final boolean isGroupConversation;
    public String mangoTaskInfo;
    public String openMode;
    public String ownerSecUID;
    public String ownerUId;
    public String payloadStr;
    public String redPacketType;
    public String targetSecUid;
    public String targetUid;
    public String teaSource;

    public static final class FansCreatorRedPacketInfo implements Serializable {
        public static final C2185501AYn Companion = new Object() { // from class: X.1AYn
        };
        public final int fansCreatorRedPacketType;
        public final int followStatus;
        public final String logRoleIds;

        public final int getFansCreatorRedPacketType() {
            return this.fansCreatorRedPacketType;
        }

        public final int getFollowStatus() {
            return this.followStatus;
        }

        public final String getLogRoleIds() {
            return this.logRoleIds;
        }

        public final boolean isSendFansRedPacket() {
            int i = this.fansCreatorRedPacketType;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }

        public FansCreatorRedPacketInfo(int i, int i2, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this.fansCreatorRedPacketType = i;
            this.followStatus = i2;
            this.logRoleIds = str;
        }
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getConversationShortId() {
        return this.conversationShortId;
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final FansCreatorRedPacketInfo getFansCreatorRedPacketInfo() {
        return this.fansCreatorRedPacketInfo;
    }

    public final int getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public final long getInvokeTime() {
        return this.invokeTime;
    }

    public final String getMangoTaskInfo() {
        return this.mangoTaskInfo;
    }

    public final String getOpenMode() {
        return this.openMode;
    }

    public final String getOwnerSecUID() {
        return this.ownerSecUID;
    }

    public final String getOwnerUId() {
        return this.ownerUId;
    }

    public final String getPayloadStr() {
        return this.payloadStr;
    }

    public final String getRedPacketType() {
        return this.redPacketType;
    }

    public final String getTargetSecUid() {
        return this.targetSecUid;
    }

    public final String getTargetUid() {
        return this.targetUid;
    }

    public final String getTeaSource() {
        return this.teaSource;
    }

    public final boolean isFanGroupOwner() {
        return this.isFanGroupOwner;
    }

    public final boolean isGroupConversation() {
        return this.isGroupConversation;
    }

    public boolean isValid() {
        if (this.conversationShortId.length() == 0) {
            return false;
        }
        if (this.isGroupConversation) {
            if (this.groupMemberCount > 0) {
                return true;
            }
            return false;
        }
        if (this.targetUid.length() > 0 && this.targetSecUid.length() > 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketEnv{conversationShortId=");
        sb.append(this.conversationShortId);
        sb.append(", isGroupConversation=");
        sb.append(this.isGroupConversation);
        sb.append(", targetUid=");
        sb.append(this.targetUid);
        sb.append(", targetSecUid=");
        sb.append(this.targetSecUid);
        sb.append(", groupMemberCount=");
        sb.append(this.groupMemberCount);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setDelayTime(long j) {
        this.delayTime = j;
    }

    public final void setFanGroupOwner(boolean z) {
        this.isFanGroupOwner = z;
    }

    public final void setFansCreatorRedPacketInfo(FansCreatorRedPacketInfo fansCreatorRedPacketInfo) {
        this.fansCreatorRedPacketInfo = fansCreatorRedPacketInfo;
    }

    public final void setGroupMemberCount(int i) {
        this.groupMemberCount = i;
    }

    public final void setInvokeTime(long j) {
        this.invokeTime = j;
    }

    public final void setMangoTaskInfo(String str) {
        this.mangoTaskInfo = str;
    }

    public final void setOwnerSecUID(String str) {
        this.ownerSecUID = str;
    }

    public final void setOwnerUId(String str) {
        this.ownerUId = str;
    }

    public final void setConfigId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.configId = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setOpenMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.openMode = str;
    }

    public final void setPayloadStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payloadStr = str;
    }

    public final void setRedPacketType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redPacketType = str;
    }

    public final void setTargetSecUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetSecUid = str;
    }

    public final void setTargetUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetUid = str;
    }

    public final void setTeaSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teaSource = str;
    }

    public RedPacketSendParams(String conversationId, String conversationShortId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        this.conversationId = conversationId;
        this.conversationShortId = conversationShortId;
        this.isGroupConversation = z;
        this.teaSource = "";
        this.targetUid = "";
        this.targetSecUid = "";
        this.groupMemberCount = 1;
        this.configId = "";
        this.ownerUId = "";
        this.ownerSecUID = "";
        this.enterMethod = "";
        this.enterFrom = "";
        this.redPacketType = "";
        this.openMode = "";
        this.payloadStr = "";
        this.invokeTime = -1L;
        this.mangoTaskInfo = "";
        this.delayTime = -1L;
    }
}
