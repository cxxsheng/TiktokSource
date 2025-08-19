package com.bytedance.im.core.internal.db.dao.conversation;

import com.bytedance.im.core.dependency.dao.ConversationCoreInfoQueryResult;
import com.bytedance.im.core.dependency.dao.ConversationSettingInfoQueryResult;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class QueryConversationListParam {
    public final List<Conversation> LIZ;
    public final ConversationCoreInfoQueryResult LIZIZ;
    public final ConversationSettingInfoQueryResult LIZJ;
    public final Map<String, List<Message>> LIZLLL;
    public final Map<String, Message> LJ;
    public final Map<String, Message> LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryConversationListParam)) {
            return false;
        }
        QueryConversationListParam queryConversationListParam = (QueryConversationListParam) obj;
        return Intrinsics.areEqual(this.LIZ, queryConversationListParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, queryConversationListParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, queryConversationListParam.LIZJ) && Intrinsics.areEqual(this.LIZLLL, queryConversationListParam.LIZLLL) && Intrinsics.areEqual(this.LJ, queryConversationListParam.LJ) && Intrinsics.areEqual(this.LJFF, queryConversationListParam.LJFF) && this.LJI == queryConversationListParam.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ConversationCoreInfoQueryResult conversationCoreInfoQueryResult = this.LIZIZ;
        int iHashCode2 = (iHashCode + (conversationCoreInfoQueryResult == null ? 0 : conversationCoreInfoQueryResult.hashCode())) * 31;
        ConversationSettingInfoQueryResult conversationSettingInfoQueryResult = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (conversationSettingInfoQueryResult == null ? 0 : conversationSettingInfoQueryResult.hashCode())) * 31;
        Map<String, List<Message>> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Message> map2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Message> map3 = this.LJFF;
        return ((iHashCode5 + (map3 != null ? map3.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryConversationListParam(conversationList=");
        sb.append(this.LIZ);
        sb.append(", coreInfoQueryResult=");
        sb.append(this.LIZIZ);
        sb.append(", settingInfoQueryResult=");
        sb.append(this.LIZJ);
        sb.append(", unreadSelfMentionedMsgMap=");
        sb.append(this.LIZLLL);
        sb.append(", lastShowMsgMap=");
        sb.append(this.LJ);
        sb.append(", lastHintMsgMap=");
        sb.append(this.LJFF);
        sb.append(", needAllKv=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QueryConversationListParam(List<? extends Conversation> conversationList, ConversationCoreInfoQueryResult conversationCoreInfoQueryResult, ConversationSettingInfoQueryResult conversationSettingInfoQueryResult, Map<String, ? extends List<Message>> map, Map<String, Message> map2, Map<String, Message> map3, boolean z) {
        Intrinsics.checkNotNullParameter(conversationList, "conversationList");
        this.LIZ = conversationList;
        this.LIZIZ = conversationCoreInfoQueryResult;
        this.LIZJ = conversationSettingInfoQueryResult;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = map3;
        this.LJI = z;
    }
}
