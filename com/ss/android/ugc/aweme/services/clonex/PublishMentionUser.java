package com.ss.android.ugc.aweme.services.clonex;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PublishMentionUser {
    public String otherUserId;
    public String otherUserNickname;
    public String otherUserSecId;

    public final PublishMentionUser copy(String str, String str2, String str3) {
        return new PublishMentionUser(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishMentionUser)) {
            return false;
        }
        PublishMentionUser publishMentionUser = (PublishMentionUser) obj;
        return Intrinsics.areEqual(this.otherUserId, publishMentionUser.otherUserId) && Intrinsics.areEqual(this.otherUserSecId, publishMentionUser.otherUserSecId) && Intrinsics.areEqual(this.otherUserNickname, publishMentionUser.otherUserNickname);
    }

    public int hashCode() {
        String str = this.otherUserId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.otherUserSecId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otherUserNickname;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishMentionUser(otherUserId=");
        sb.append(this.otherUserId);
        sb.append(", otherUserSecId=");
        sb.append(this.otherUserSecId);
        sb.append(", otherUserNickname=");
        sb.append(this.otherUserNickname);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOtherUserId() {
        return this.otherUserId;
    }

    public final String getOtherUserNickname() {
        return this.otherUserNickname;
    }

    public final String getOtherUserSecId() {
        return this.otherUserSecId;
    }

    public PublishMentionUser() {
        this("", "", null);
    }

    public final void setOtherUserId(String str) {
        this.otherUserId = str;
    }

    public final void setOtherUserNickname(String str) {
        this.otherUserNickname = str;
    }

    public final void setOtherUserSecId(String str) {
        this.otherUserSecId = str;
    }

    public PublishMentionUser(String str, String str2, String str3) {
        this.otherUserId = str;
        this.otherUserSecId = str2;
        this.otherUserNickname = str3;
    }
}
