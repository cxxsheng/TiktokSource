package com.ss.android.ugc.aweme.playereventreporter.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ErrorInfo {
    public String errorId = "";
    public String errorMsg = "";

    public final String getErrorId() {
        return this.errorId;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorInfo(errorId='");
        sb.append(this.errorId);
        sb.append("', errorMsg='");
        sb.append(this.errorMsg);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setErrorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorId = str;
    }

    public final void setErrorMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMsg = str;
    }
}
