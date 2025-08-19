package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShootTogetherEntryData implements Serializable {
    public final int actionType;
    public final String conversationId;
    public final String enterFrom;
    public final String enterMethod;
    public final boolean forceUseIncreaseMode;
    public final boolean isGroupChat;
    public final Boolean rotateContent;
    public final String toUserId;

    public final ShootTogetherEntryData copy(boolean z, String str, int i, String str2, String str3, String str4, Boolean bool, boolean z2) {
        return new ShootTogetherEntryData(z, str, i, str2, str3, str4, bool, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootTogetherEntryData)) {
            return false;
        }
        ShootTogetherEntryData shootTogetherEntryData = (ShootTogetherEntryData) obj;
        return this.isGroupChat == shootTogetherEntryData.isGroupChat && Intrinsics.areEqual(this.conversationId, shootTogetherEntryData.conversationId) && this.actionType == shootTogetherEntryData.actionType && Intrinsics.areEqual(this.toUserId, shootTogetherEntryData.toUserId) && Intrinsics.areEqual(this.enterFrom, shootTogetherEntryData.enterFrom) && Intrinsics.areEqual(this.enterMethod, shootTogetherEntryData.enterMethod) && Intrinsics.areEqual(this.rotateContent, shootTogetherEntryData.rotateContent) && this.forceUseIncreaseMode == shootTogetherEntryData.forceUseIncreaseMode;
    }

    public int hashCode() {
        int i = (this.isGroupChat ? 1231 : 1237) * 31;
        String str = this.conversationId;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.actionType) * 31;
        String str2 = this.toUserId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.enterMethod;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.rotateContent;
        return ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.forceUseIncreaseMode ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherEntryData(isGroupChat=");
        sb.append(this.isGroupChat);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(", actionType=");
        sb.append(this.actionType);
        sb.append(", toUserId=");
        sb.append(this.toUserId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", rotateContent=");
        sb.append(this.rotateContent);
        sb.append(", forceUseIncreaseMode=");
        sb.append(this.forceUseIncreaseMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final boolean getForceUseIncreaseMode() {
        return this.forceUseIncreaseMode;
    }

    public final Boolean getRotateContent() {
        return this.rotateContent;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    public final boolean isGroupChat() {
        return this.isGroupChat;
    }

    public ShootTogetherEntryData(boolean z, String str, int i, String str2, String str3, String str4, Boolean bool, boolean z2) {
        this.isGroupChat = z;
        this.conversationId = str;
        this.actionType = i;
        this.toUserId = str2;
        this.enterFrom = str3;
        this.enterMethod = str4;
        this.rotateContent = bool;
        this.forceUseIncreaseMode = z2;
    }
}
