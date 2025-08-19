package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes5.dex */
public class ConversationAuditUnReadResult {
    public final long LIZ;
    public int LIZIZ;
    public Map<String, String> LIZJ;
    public final Map<Long, Long> LIZLLL;
    public final ConversationApplyInfo LJ;

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationAuditUnReadResult{unreadCount=");
        sb.append(this.LIZ);
        sb.append(", lastDeleteTs=");
        sb.append(0L);
        sb.append(", ext=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", applyInfo=");
        ConversationApplyInfo conversationApplyInfo = this.LJ;
        if (conversationApplyInfo == null) {
            string = "";
        } else {
            string = conversationApplyInfo.toString();
        }
        sb.append(string);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public ConversationAuditUnReadResult(Map<Long, Long> map) {
        this.LIZLLL = map;
    }

    public ConversationAuditUnReadResult(long j, ConversationApplyInfo conversationApplyInfo) {
        this.LIZ = j;
        this.LJ = conversationApplyInfo;
    }
}
