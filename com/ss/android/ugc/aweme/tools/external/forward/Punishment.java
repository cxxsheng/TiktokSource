package com.ss.android.ugc.aweme.tools.external.forward;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Punishment {
    public final RelatedReviewContent[] related_review_content;

    public final Punishment copy(RelatedReviewContent[] related_review_content) {
        Intrinsics.checkNotNullParameter(related_review_content, "related_review_content");
        return new Punishment(related_review_content);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Punishment) && Intrinsics.areEqual(this.related_review_content, ((Punishment) obj).related_review_content);
    }

    public int hashCode() {
        return Arrays.hashCode(this.related_review_content);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Punishment(related_review_content=");
        sb.append(Arrays.toString(this.related_review_content));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RelatedReviewContent[] getRelated_review_content() {
        return this.related_review_content;
    }

    public Punishment(RelatedReviewContent[] related_review_content) {
        Intrinsics.checkNotNullParameter(related_review_content, "related_review_content");
        this.related_review_content = related_review_content;
    }
}
