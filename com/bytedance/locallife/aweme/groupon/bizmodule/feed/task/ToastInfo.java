package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToastInfo {

    @SerializedName("toast_text")
    public String toastText;

    public final ToastInfo copy(String str) {
        return new ToastInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ToastInfo) && Intrinsics.areEqual(this.toastText, ((ToastInfo) obj).toastText);
    }

    public int hashCode() {
        String str = this.toastText;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastInfo(toastText=");
        sb.append(this.toastText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getToastText() {
        return this.toastText;
    }

    public ToastInfo() {
        this(null);
    }

    public final void setToastText(String str) {
        this.toastText = str;
    }

    public ToastInfo(String str) {
        this.toastText = str;
    }
}
