package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CustomExtensionConfig implements Serializable {
    public boolean isSelected;
    public String title;

    public final CustomExtensionConfig copy(String str, boolean z) {
        return new CustomExtensionConfig(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomExtensionConfig)) {
            return false;
        }
        CustomExtensionConfig customExtensionConfig = (CustomExtensionConfig) obj;
        return Intrinsics.areEqual(this.title, customExtensionConfig.title) && this.isSelected == customExtensionConfig.isSelected;
    }

    public int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.isSelected ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomExtensionConfig(title=");
        sb.append(this.title);
        sb.append(", isSelected=");
        sb.append(this.isSelected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public CustomExtensionConfig(String str, boolean z) {
        this.title = str;
        this.isSelected = z;
    }
}
