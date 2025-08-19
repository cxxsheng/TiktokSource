package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ClickEvaluationParams {
    public final EvaluationContent content;

    public ClickEvaluationParams() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClickEvaluationParams) && Intrinsics.areEqual(this.content, ((ClickEvaluationParams) obj).content);
    }

    public final int hashCode() {
        EvaluationContent evaluationContent = this.content;
        if (evaluationContent == null) {
            return 0;
        }
        return evaluationContent.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickEvaluationParams(content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
