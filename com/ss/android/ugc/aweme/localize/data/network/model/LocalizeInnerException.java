package com.ss.android.ugc.aweme.localize.data.network.model;

import X.C377130Ejk;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes54.dex */
public final class LocalizeInnerException extends RuntimeException {
    public static final C377130Ejk Companion = new Object() { // from class: X.0Ejk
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

    public LocalizeInnerException(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        super(str);
        this.errorCode = i;
    }
}
