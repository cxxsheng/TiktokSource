package com.ss.android.ugc.aweme.usercenter.model;

import X.C380660EpR;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes54.dex */
public final class UCException extends RuntimeException {
    public static final C380660EpR Companion = new Object() { // from class: X.0EpR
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

    public UCException(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        super(str);
        this.errorCode = i;
    }
}
