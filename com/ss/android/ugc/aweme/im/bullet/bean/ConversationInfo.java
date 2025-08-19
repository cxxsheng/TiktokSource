package com.ss.android.ugc.aweme.im.bullet.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConversationInfo implements Serializable {

    @SerializedName("chat_type")
    public final int chatType;

    @SerializedName("conversation_id")
    public final String conversationId;

    @SerializedName("conversation_short_id")
    public final String conversationShortId;

    @SerializedName("cur_uid")
    public final String curUid;

    @SerializedName("group_create_type")
    public final String groupCreateType;

    @SerializedName("owner_uid")
    public final String groupOwnerId;

    @SerializedName("group_owner_type")
    public final String groupOwnerType;

    @SerializedName("is_group_invalid")
    public final int isGroupInvalid;

    @SerializedName("other_uid")
    public final String otherUid;

    @SerializedName("private_type")
    public final String privatType;

    public final ConversationInfo copy(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, int i2) {
        return new ConversationInfo(str, str2, i, str3, str4, str5, str6, str7, str8, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationInfo)) {
            return false;
        }
        ConversationInfo conversationInfo = (ConversationInfo) obj;
        return Intrinsics.areEqual(this.conversationId, conversationInfo.conversationId) && Intrinsics.areEqual(this.conversationShortId, conversationInfo.conversationShortId) && this.chatType == conversationInfo.chatType && Intrinsics.areEqual(this.groupCreateType, conversationInfo.groupCreateType) && Intrinsics.areEqual(this.groupOwnerId, conversationInfo.groupOwnerId) && Intrinsics.areEqual(this.groupOwnerType, conversationInfo.groupOwnerType) && Intrinsics.areEqual(this.privatType, conversationInfo.privatType) && Intrinsics.areEqual(this.curUid, conversationInfo.curUid) && Intrinsics.areEqual(this.otherUid, conversationInfo.otherUid) && this.isGroupInvalid == conversationInfo.isGroupInvalid;
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.conversationShortId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.chatType) * 31;
        String str3 = this.groupCreateType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.groupOwnerId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.groupOwnerType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.privatType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.curUid;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.otherUid;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.isGroupInvalid;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationInfo(conversationId=");
        sb.append(this.conversationId);
        sb.append(", conversationShortId=");
        sb.append(this.conversationShortId);
        sb.append(", chatType=");
        sb.append(this.chatType);
        sb.append(", groupCreateType=");
        sb.append(this.groupCreateType);
        sb.append(", groupOwnerId=");
        sb.append(this.groupOwnerId);
        sb.append(", groupOwnerType=");
        sb.append(this.groupOwnerType);
        sb.append(", privatType=");
        sb.append(this.privatType);
        sb.append(", curUid=");
        sb.append(this.curUid);
        sb.append(", otherUid=");
        sb.append(this.otherUid);
        sb.append(", isGroupInvalid=");
        sb.append(this.isGroupInvalid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getChatType() {
        return this.chatType;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getConversationShortId() {
        return this.conversationShortId;
    }

    public final String getCurUid() {
        return this.curUid;
    }

    public final String getGroupCreateType() {
        return this.groupCreateType;
    }

    public final String getGroupOwnerId() {
        return this.groupOwnerId;
    }

    public final String getGroupOwnerType() {
        return this.groupOwnerType;
    }

    public final String getOtherUid() {
        return this.otherUid;
    }

    public final String getPrivatType() {
        return this.privatType;
    }

    public final int isGroupInvalid() {
        return this.isGroupInvalid;
    }

    public ConversationInfo(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, int i2) {
        this.conversationId = str;
        this.conversationShortId = str2;
        this.chatType = i;
        this.groupCreateType = str3;
        this.groupOwnerId = str4;
        this.groupOwnerType = str5;
        this.privatType = str6;
        this.curUid = str7;
        this.otherUid = str8;
        this.isGroupInvalid = i2;
    }
}
