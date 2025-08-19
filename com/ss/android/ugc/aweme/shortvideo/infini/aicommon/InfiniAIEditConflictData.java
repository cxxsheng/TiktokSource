package com.ss.android.ugc.aweme.shortvideo.infini.aicommon;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniAIEditConflictData implements Serializable {

    @CCG(draftName = "conflict_extra", owner = "xiongcen")
    public AIEditConflictExtra extra;

    @CCG(draftName = "conflict_type", owner = "xiongcen")
    public final InfiniAIEditConflictType type;

    public final InfiniAIEditConflictData copy(InfiniAIEditConflictType type, AIEditConflictExtra aIEditConflictExtra) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InfiniAIEditConflictData(type, aIEditConflictExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAIEditConflictData)) {
            return false;
        }
        InfiniAIEditConflictData infiniAIEditConflictData = (InfiniAIEditConflictData) obj;
        return this.type == infiniAIEditConflictData.type && Intrinsics.areEqual(this.extra, infiniAIEditConflictData.extra);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        AIEditConflictExtra aIEditConflictExtra = this.extra;
        return iHashCode + (aIEditConflictExtra == null ? 0 : aIEditConflictExtra.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAIEditConflictData(type=");
        sb.append(this.type);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AIEditConflictExtra getExtra() {
        return this.extra;
    }

    public final InfiniAIEditConflictType getType() {
        return this.type;
    }

    public final void setExtra(AIEditConflictExtra aIEditConflictExtra) {
        this.extra = aIEditConflictExtra;
    }

    public InfiniAIEditConflictData(InfiniAIEditConflictType type, AIEditConflictExtra aIEditConflictExtra) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.extra = aIEditConflictExtra;
    }
}
