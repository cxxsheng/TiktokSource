package com.ss.android.ugc.aweme.task.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ButtonInfo {

    @SerializedName("cancel_text")
    public final String cancelText;

    @SerializedName("confirm_text")
    public final String confirmText;

    @SerializedName("default_text")
    public final String defaultText;

    public final ButtonInfo copy(String str, String str2, String str3) {
        return new ButtonInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonInfo)) {
            return false;
        }
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        return Intrinsics.areEqual(this.defaultText, buttonInfo.defaultText) && Intrinsics.areEqual(this.confirmText, buttonInfo.confirmText) && Intrinsics.areEqual(this.cancelText, buttonInfo.cancelText);
    }

    public int hashCode() {
        String str = this.defaultText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.confirmText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cancelText;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonInfo(defaultText=");
        sb.append(this.defaultText);
        sb.append(", confirmText=");
        sb.append(this.confirmText);
        sb.append(", cancelText=");
        sb.append(this.cancelText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCancelText() {
        return this.cancelText;
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final String getDefaultText() {
        return this.defaultText;
    }

    public ButtonInfo() {
        this(null, null, null);
    }

    public ButtonInfo(String str, String str2, String str3) {
        this.defaultText = str;
        this.confirmText = str2;
        this.cancelText = str3;
    }
}
