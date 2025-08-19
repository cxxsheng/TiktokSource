package com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DraftOperationCode {

    @SerializedName("code")
    public final String code;

    public final DraftOperationCode copy(String str) {
        return new DraftOperationCode(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DraftOperationCode) && Intrinsics.areEqual(this.code, ((DraftOperationCode) obj).code);
    }

    public int hashCode() {
        String str = this.code;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftOperationCode(code=");
        sb.append(this.code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCode() {
        return this.code;
    }

    public DraftOperationCode() {
        this("");
    }

    public DraftOperationCode(String str) {
        this.code = str;
    }
}
