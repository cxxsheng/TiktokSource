package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ConvertConvResult {
    public final Conversation LIZ;
    public final List<? extends Member> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConvertConvResult)) {
            return false;
        }
        ConvertConvResult convertConvResult = (ConvertConvResult) obj;
        return Intrinsics.areEqual(this.LIZ, convertConvResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, convertConvResult.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<? extends Member> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvertConvResult(conversation=");
        sb.append(this.LIZ);
        sb.append(", memberList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ConvertConvResult(Conversation conversation, List<? extends Member> list) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ = conversation;
        this.LIZIZ = list;
    }
}
