package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.api.data.SocialSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SocialSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public SocialSettings socialSetting;

    private Object[] getObjects() {
        return new Object[]{this.socialSetting};
    }

    public final SocialSettingCombineModel copy(SocialSettings socialSetting) {
        Intrinsics.checkNotNullParameter(socialSetting, "socialSetting");
        return new SocialSettingCombineModel(socialSetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SocialSettingCombineModel) {
            return CheckNpe.checkEqual(((SocialSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SocialSettingCombineModel:%s", getObjects());
    }

    public final SocialSettings getSocialSetting() {
        return this.socialSetting;
    }

    public final void setSocialSetting(SocialSettings socialSettings) {
        Intrinsics.checkNotNullParameter(socialSettings, "<set-?>");
        this.socialSetting = socialSettings;
    }

    public SocialSettingCombineModel(SocialSettings socialSetting) {
        Intrinsics.checkNotNullParameter(socialSetting, "socialSetting");
        this.socialSetting = socialSetting;
    }
}
