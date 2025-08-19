package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes37.dex */
public class Member implements Serializable {
    public String alias;
    public String bizRole;
    public String conversationId;
    public int conversationType;
    public String groupSymbol;
    public long localCreateDataTime = System.currentTimeMillis();
    public long mentionTime;
    public int role;
    public String secUid;
    public int silent;
    public long silentUtilTime;
    public long sortOrder;
    public long uid;

    public String getAlias() {
        return this.alias;
    }

    public String getBizRole() {
        return this.bizRole;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public int getConversationType() {
        return this.conversationType;
    }

    public String getGroupSymbol() {
        return this.groupSymbol;
    }

    public long getLocalCreateDataTime() {
        return this.localCreateDataTime;
    }

    public long getMentionTime() {
        return this.mentionTime;
    }

    public int getRole() {
        return this.role;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public int getSilent() {
        return this.silent;
    }

    public long getSilentUtilTime() {
        return this.silentUtilTime;
    }

    public long getSortOrder() {
        return this.sortOrder;
    }

    public long getUid() {
        return this.uid;
    }

    public int hashCode() {
        if (this.conversationId != null && this.uid != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.conversationId);
            sb.append("_");
            sb.append(this.uid);
            return StringBuilderCache.release(sb).hashCode();
        }
        return 0;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setBizRole(String str) {
        this.bizRole = str;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setConversationType(int i) {
        this.conversationType = i;
    }

    public void setGroupSymbol(String str) {
        this.groupSymbol = str;
    }

    public void setLocalCreateDataTime(long j) {
        this.localCreateDataTime = j;
    }

    public void setMentionTime(long j) {
        this.mentionTime = j;
    }

    public void setRole(int i) {
        this.role = i;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setSilent(int i) {
        this.silent = i;
    }

    public void setSilentUtilTime(long j) {
        this.silentUtilTime = j;
    }

    public void setSortOrder(long j) {
        this.sortOrder = j;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Member member = (Member) obj;
        String str = this.conversationId;
        if (str != null) {
            if (!str.equals(member.conversationId)) {
                return false;
            }
        } else if (member.conversationId != null) {
            return false;
        }
        if (this.uid == member.uid) {
            return true;
        }
        return false;
    }

    public boolean absolutelyEqual(Member member) {
        if (member == null || this.uid != member.uid || this.sortOrder != member.sortOrder || this.role != member.role || !TextUtils.equals(this.alias, member.alias) || !TextUtils.equals(this.conversationId, member.conversationId) || !TextUtils.equals(this.secUid, member.secUid) || this.conversationType != member.conversationType || this.silent != member.silent || this.silentUtilTime != member.silentUtilTime || this.mentionTime != member.mentionTime) {
            return false;
        }
        return true;
    }
}
