package com.bytedance.im.core.internal.link.handler.conversation.member;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConvMemberListResult {
    public final String LIZ;
    public final Conversation LIZIZ;
    public final List<Member> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetConvMemberListResult)) {
            return false;
        }
        GetConvMemberListResult getConvMemberListResult = (GetConvMemberListResult) obj;
        return Intrinsics.areEqual(this.LIZ, getConvMemberListResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, getConvMemberListResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, getConvMemberListResult.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Conversation conversation = this.LIZIZ;
        return ((iHashCode + (conversation == null ? 0 : conversation.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetConvMemberListResult(convId=");
        sb.append(this.LIZ);
        sb.append(", conversation=");
        sb.append(this.LIZIZ);
        sb.append(", memberList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GetConvMemberListResult(String convId, Conversation conversation, List<? extends Member> memberList) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.LIZ = convId;
        this.LIZIZ = conversation;
        this.LIZJ = memberList;
    }
}
