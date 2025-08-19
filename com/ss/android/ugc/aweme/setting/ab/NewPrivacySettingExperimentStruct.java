package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NewPrivacySettingExperimentStruct {

    @SerializedName("privacy_setting_new_style")
    public Boolean isPrivacySettingNewStyle;

    @SerializedName("sliding_view_new_setting_text")
    public Boolean isSlidingViewNewSettingText;

    public final NewPrivacySettingExperimentStruct copy(Boolean bool, Boolean bool2) {
        return new NewPrivacySettingExperimentStruct(bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewPrivacySettingExperimentStruct)) {
            return false;
        }
        NewPrivacySettingExperimentStruct newPrivacySettingExperimentStruct = (NewPrivacySettingExperimentStruct) obj;
        return Intrinsics.areEqual(this.isSlidingViewNewSettingText, newPrivacySettingExperimentStruct.isSlidingViewNewSettingText) && Intrinsics.areEqual(this.isPrivacySettingNewStyle, newPrivacySettingExperimentStruct.isPrivacySettingNewStyle);
    }

    public int hashCode() {
        Boolean bool = this.isSlidingViewNewSettingText;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isPrivacySettingNewStyle;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewPrivacySettingExperimentStruct(isSlidingViewNewSettingText=");
        sb.append(this.isSlidingViewNewSettingText);
        sb.append(", isPrivacySettingNewStyle=");
        sb.append(this.isPrivacySettingNewStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean isPrivacySettingNewStyle() {
        return this.isPrivacySettingNewStyle;
    }

    public final Boolean isSlidingViewNewSettingText() {
        return this.isSlidingViewNewSettingText;
    }

    public NewPrivacySettingExperimentStruct() {
        this(Boolean.FALSE, Boolean.TRUE);
    }

    public final void setPrivacySettingNewStyle(Boolean bool) {
        this.isPrivacySettingNewStyle = bool;
    }

    public final void setSlidingViewNewSettingText(Boolean bool) {
        this.isSlidingViewNewSettingText = bool;
    }

    public NewPrivacySettingExperimentStruct(Boolean bool, Boolean bool2) {
        this.isSlidingViewNewSettingText = bool;
        this.isPrivacySettingNewStyle = bool2;
    }
}
