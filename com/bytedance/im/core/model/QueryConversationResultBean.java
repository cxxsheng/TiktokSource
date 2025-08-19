package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class QueryConversationResultBean {
    public final List<Conversation> LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryConversationResultBean)) {
            return false;
        }
        QueryConversationResultBean queryConversationResultBean = (QueryConversationResultBean) obj;
        return Intrinsics.areEqual(this.LIZ, queryConversationResultBean.LIZ) && this.LIZIZ == queryConversationResultBean.LIZIZ && this.LIZJ == queryConversationResultBean.LIZJ;
    }

    public final int hashCode() {
        List<Conversation> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryConversationResultBean(conversation=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", nextIndex=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QueryConversationResultBean(List<? extends Conversation> list, boolean z, long j) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = j;
    }
}
