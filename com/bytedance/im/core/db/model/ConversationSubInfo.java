package com.bytedance.im.core.db.model;

import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class ConversationSubInfo {
    public long LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public String LJI;
    public long LJII;
    public long LJIIIIZZ;
    public Map<String, String> LJIIIZ;
    public int LJIIJ;
    public long LJIIJJI;
    public List<Member> LJIIL;

    public String getBizStatus() {
        return this.LJI;
    }

    public String getConversationId() {
        return this.LIZIZ;
    }

    public int getConversationType() {
        return this.LJ;
    }

    public long getCreateTime() {
        return this.LJII;
    }

    public int getInbox() {
        return this.LJIIJ;
    }

    public List<Member> getMemberList() {
        return this.LJIIL;
    }

    public long getModifyTime() {
        return this.LJIIIIZZ;
    }

    public String getParentConversationId() {
        return this.LIZLLL;
    }

    public long getParentConversationShortId() {
        return this.LIZJ;
    }

    public long getShortId() {
        return this.LIZ;
    }

    public int getStatus() {
        return this.LJFF;
    }

    public long getVersion() {
        return this.LJIIJJI;
    }

    public String getExtStr() {
        return GsonUtil.convertMap(getExtra());
    }

    public Map<String, String> getExtra() {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new HashMap();
        }
        return this.LJIIIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationSubInfo{shortId=");
        sb.append(this.LIZ);
        sb.append(", conversationId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", parentConversationShortId=");
        sb.append(this.LIZJ);
        sb.append(", parentConversationId='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", conversationType=");
        sb.append(this.LJ);
        sb.append(", status=");
        sb.append(this.LJFF);
        sb.append(", bizStatus='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", createTime=");
        sb.append(this.LJII);
        sb.append(", modifyTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", extra=");
        sb.append(this.LJIIIZ);
        sb.append(", inbox=");
        sb.append(this.LJIIJ);
        sb.append(", version=");
        sb.append(this.LJIIJJI);
        sb.append(", memberList=");
        sb.append(this.LJIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBizStatus(String str) {
        this.LJI = str;
    }

    public void setConversationId(String str) {
        this.LIZIZ = str;
    }

    public void setConversationType(int i) {
        this.LJ = i;
    }

    public void setCreateTime(long j) {
        this.LJII = j;
    }

    public void setInbox(int i) {
        this.LJIIJ = i;
    }

    public void setMemberList(List<Member> list) {
        this.LJIIL = list;
    }

    public void setModifyTime(long j) {
        this.LJIIIIZZ = j;
    }

    public void setParentConversationId(String str) {
        this.LIZLLL = str;
    }

    public void setParentConversationShortId(long j) {
        this.LIZJ = j;
    }

    public void setShortId(long j) {
        this.LIZ = j;
    }

    public void setStatus(int i) {
        this.LJFF = i;
    }

    public void setVersion(long j) {
        this.LJIIJJI = j;
    }

    public void setExtStr(String str) {
        this.LJIIIZ = GsonUtil.convertMap(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.LIZ == ((ConversationSubInfo) obj).LIZ) {
            return true;
        }
        return false;
    }
}
