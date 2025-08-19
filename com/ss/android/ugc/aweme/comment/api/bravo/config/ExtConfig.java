package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ExtConfig implements Serializable {
    public boolean anonymousEnabled;
    public boolean customExtensionEnabled;
    public List<CustomExtensionConfig> customExtensions;
    public boolean isAnonymousSelected;
    public boolean isMultiImageDisabled;
    public boolean isMultiSelectDefault;

    public final ExtConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List<CustomExtensionConfig> list) {
        return new ExtConfig(z, z2, z3, z4, z5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtConfig)) {
            return false;
        }
        ExtConfig extConfig = (ExtConfig) obj;
        return this.anonymousEnabled == extConfig.anonymousEnabled && this.isAnonymousSelected == extConfig.isAnonymousSelected && this.customExtensionEnabled == extConfig.customExtensionEnabled && this.isMultiImageDisabled == extConfig.isMultiImageDisabled && this.isMultiSelectDefault == extConfig.isMultiSelectDefault && Intrinsics.areEqual(this.customExtensions, extConfig.customExtensions);
    }

    public int hashCode() {
        int i = (((((((((this.anonymousEnabled ? 1231 : 1237) * 31) + (this.isAnonymousSelected ? 1231 : 1237)) * 31) + (this.customExtensionEnabled ? 1231 : 1237)) * 31) + (this.isMultiImageDisabled ? 1231 : 1237)) * 31) + (this.isMultiSelectDefault ? 1231 : 1237)) * 31;
        List<CustomExtensionConfig> list = this.customExtensions;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtConfig(anonymousEnabled=");
        sb.append(this.anonymousEnabled);
        sb.append(", isAnonymousSelected=");
        sb.append(this.isAnonymousSelected);
        sb.append(", customExtensionEnabled=");
        sb.append(this.customExtensionEnabled);
        sb.append(", isMultiImageDisabled=");
        sb.append(this.isMultiImageDisabled);
        sb.append(", isMultiSelectDefault=");
        sb.append(this.isMultiSelectDefault);
        sb.append(", customExtensions=");
        sb.append(this.customExtensions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAnonymousEnabled() {
        return this.anonymousEnabled;
    }

    public final boolean getCustomExtensionEnabled() {
        return this.customExtensionEnabled;
    }

    public final List<CustomExtensionConfig> getCustomExtensions() {
        return this.customExtensions;
    }

    public final boolean isAnonymousSelected() {
        return this.isAnonymousSelected;
    }

    public final boolean isMultiImageDisabled() {
        return this.isMultiImageDisabled;
    }

    public final boolean isMultiSelectDefault() {
        return this.isMultiSelectDefault;
    }

    public ExtConfig() {
        this(false, false, false, true, false, null);
    }

    public final void setAnonymousEnabled(boolean z) {
        this.anonymousEnabled = z;
    }

    public final void setAnonymousSelected(boolean z) {
        this.isAnonymousSelected = z;
    }

    public final void setCustomExtensionEnabled(boolean z) {
        this.customExtensionEnabled = z;
    }

    public final void setCustomExtensions(List<CustomExtensionConfig> list) {
        this.customExtensions = list;
    }

    public final void setMultiImageDisabled(boolean z) {
        this.isMultiImageDisabled = z;
    }

    public final void setMultiSelectDefault(boolean z) {
        this.isMultiSelectDefault = z;
    }

    public ExtConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List<CustomExtensionConfig> list) {
        this.anonymousEnabled = z;
        this.isAnonymousSelected = z2;
        this.customExtensionEnabled = z3;
        this.isMultiImageDisabled = z4;
        this.isMultiSelectDefault = z5;
        this.customExtensions = list;
    }
}
