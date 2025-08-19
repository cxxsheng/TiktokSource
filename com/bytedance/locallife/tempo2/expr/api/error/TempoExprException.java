package com.bytedance.locallife.tempo2.expr.api.error;

import X.C1896090zKe;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoExprException extends RuntimeException {
    public static final C1896090zKe Companion = new Object() { // from class: X.0zKe
    };
    public final String code;

    public final String getCode() {
        return this.code;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TempoExprException(String code, String msg) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(code);
        sb.append(':');
        sb.append(msg);
        super(StringBuilderCache.release(sb));
        this.code = code;
    }
}
