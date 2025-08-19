package com.ss.android.ugc.aweme.forward.comment.helper;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RelatedReviewContent {
    public final String biz;
    public final String content;

    private Object[] getObjects() {
        return new Object[]{this.biz, this.content};
    }

    public final RelatedReviewContent copy(String biz, String content) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(content, "content");
        return new RelatedReviewContent(biz, content);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RelatedReviewContent) {
            return CheckNpe.checkEqual(((RelatedReviewContent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RelatedReviewContent:%s,%s", getObjects());
    }

    public final String getBiz() {
        return this.biz;
    }

    public final String getContent() {
        return this.content;
    }

    public RelatedReviewContent(String biz, String content) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(content, "content");
        this.biz = biz;
        this.content = content;
    }
}
