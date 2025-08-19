package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CheckResult {
    public static final Companion Companion = new Companion();
    public final boolean pass;
    public final String reason;

    public static final class Companion {
    }

    public final boolean getPass() {
        return this.pass;
    }

    public final String getReason() {
        return this.reason;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.pass);
        sb.append(", ");
        sb.append(this.reason);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final CheckResult and(CheckResult other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!this.pass) {
            return this;
        }
        return other;
    }

    public final CheckResult or(CheckResult other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.pass) {
            return this;
        }
        return other;
    }

    public CheckResult(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.pass = z;
        this.reason = reason;
    }
}
