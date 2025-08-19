package com.ss.android.ugc.aweme.usercenter.internal.model;

import X.C379180En3;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes54.dex */
public final class UCInnerException extends RuntimeException {
    public static final C379180En3 Companion = new Object() { // from class: X.0En3
    };
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        sb.append(this.errorCode);
        sb.append(", message:");
        sb.append(getMessage());
        return StringBuilderCache.release(sb);
    }

    public UCInnerException(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        super(str);
        this.errorCode = i;
    }
}
