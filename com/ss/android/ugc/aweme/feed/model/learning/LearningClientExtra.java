package com.ss.android.ugc.aweme.feed.model.learning;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LearningClientExtra {
    public final int orderPosition;
    public final int reqCnt;
    public final String reqMethod;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LearningClientExtra)) {
            return false;
        }
        LearningClientExtra learningClientExtra = (LearningClientExtra) obj;
        return this.reqCnt == learningClientExtra.reqCnt && this.orderPosition == learningClientExtra.orderPosition && Intrinsics.areEqual(this.reqMethod, learningClientExtra.reqMethod);
    }

    public final int hashCode() {
        int i = ((this.reqCnt * 31) + this.orderPosition) * 31;
        String str = this.reqMethod;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LearningClientExtra(reqCnt=");
        sb.append(this.reqCnt);
        sb.append(", orderPosition=");
        sb.append(this.orderPosition);
        sb.append(", reqMethod=");
        sb.append(this.reqMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.reqCnt;
    }

    public final String LIZIZ() {
        return this.reqMethod;
    }

    public LearningClientExtra() {
        this(-1, -1, null);
    }

    public LearningClientExtra(int i, int i2, String str) {
        this.reqCnt = i;
        this.orderPosition = i2;
        this.reqMethod = str;
    }
}
