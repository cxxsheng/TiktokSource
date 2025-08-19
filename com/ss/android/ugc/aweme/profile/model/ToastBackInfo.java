package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ToastBackInfo {
    public static final Companion Companion = new Companion();

    @SerializedName("back")
    public final boolean back;

    @SerializedName("commit_status")
    public final int commit_status;

    @SerializedName("toast_msg")
    public final String toast_msg;

    public static final class Companion {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToastBackInfo)) {
            return false;
        }
        ToastBackInfo toastBackInfo = (ToastBackInfo) obj;
        return this.commit_status == toastBackInfo.commit_status && Intrinsics.areEqual(this.toast_msg, toastBackInfo.toast_msg) && this.back == toastBackInfo.back;
    }

    public final int hashCode() {
        int i = this.commit_status * 31;
        String str = this.toast_msg;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.back ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastBackInfo(commit_status=");
        sb.append(this.commit_status);
        sb.append(", toast_msg=");
        sb.append(this.toast_msg);
        sb.append(", back=");
        sb.append(this.back);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.back;
    }

    public final int LIZIZ() {
        return this.commit_status;
    }

    public final String LIZJ() {
        return this.toast_msg;
    }

    public ToastBackInfo() {
        this(0, "", false);
    }

    public ToastBackInfo(int i, String str, boolean z) {
        this.commit_status = i;
        this.toast_msg = str;
        this.back = z;
    }
}
