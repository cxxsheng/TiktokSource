package com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AwemeToolFeedbackECode {
    public final String code;
    public final String stage;

    public final AwemeToolFeedbackECode copy(String code, String str) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new AwemeToolFeedbackECode(code, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeToolFeedbackECode)) {
            return false;
        }
        AwemeToolFeedbackECode awemeToolFeedbackECode = (AwemeToolFeedbackECode) obj;
        return Intrinsics.areEqual(this.code, awemeToolFeedbackECode.code) && Intrinsics.areEqual(this.stage, awemeToolFeedbackECode.stage);
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        String str = this.stage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeToolFeedbackECode(code=");
        sb.append(this.code);
        sb.append(", stage=");
        sb.append(this.stage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getStage() {
        return this.stage;
    }

    public AwemeToolFeedbackECode() {
        this("", null);
    }

    public AwemeToolFeedbackECode(String code, String str) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.stage = str;
    }
}
