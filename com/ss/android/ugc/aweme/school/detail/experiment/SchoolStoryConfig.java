package com.ss.android.ugc.aweme.school.detail.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SchoolStoryConfig implements Serializable {

    @SerializedName("is_enabled")
    public final boolean isEnabled;

    @SerializedName("school_description")
    public final String schoolDescription;

    @SerializedName("shoot_button_bg_color")
    public final int shootButtonBgColor;

    @SerializedName("shoot_button_title")
    public final String shootButtonTitle;

    public final SchoolStoryConfig copy(boolean z, String str, int i, String str2) {
        return new SchoolStoryConfig(z, str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchoolStoryConfig)) {
            return false;
        }
        SchoolStoryConfig schoolStoryConfig = (SchoolStoryConfig) obj;
        return this.isEnabled == schoolStoryConfig.isEnabled && Intrinsics.areEqual(this.schoolDescription, schoolStoryConfig.schoolDescription) && this.shootButtonBgColor == schoolStoryConfig.shootButtonBgColor && Intrinsics.areEqual(this.shootButtonTitle, schoolStoryConfig.shootButtonTitle);
    }

    public int hashCode() {
        int i = (this.isEnabled ? 1231 : 1237) * 31;
        String str = this.schoolDescription;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.shootButtonBgColor) * 31;
        String str2 = this.shootButtonTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchoolStoryConfig(isEnabled=");
        sb.append(this.isEnabled);
        sb.append(", schoolDescription=");
        sb.append(this.schoolDescription);
        sb.append(", shootButtonBgColor=");
        sb.append(this.shootButtonBgColor);
        sb.append(", shootButtonTitle=");
        sb.append(this.shootButtonTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchoolDescription() {
        return this.schoolDescription;
    }

    public final int getShootButtonBgColor() {
        return this.shootButtonBgColor;
    }

    public final String getShootButtonTitle() {
        return this.shootButtonTitle;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public SchoolStoryConfig() {
        this(false, "关于%s的一切都在这里", 0, "发校园圈");
    }

    public SchoolStoryConfig(boolean z, String str, int i, String str2) {
        this.isEnabled = z;
        this.schoolDescription = str;
        this.shootButtonBgColor = i;
        this.shootButtonTitle = str2;
    }
}
