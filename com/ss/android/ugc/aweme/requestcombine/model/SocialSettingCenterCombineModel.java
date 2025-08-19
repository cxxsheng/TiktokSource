package com.ss.android.ugc.aweme.requestcombine.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.api.data.SocialSettingCenterData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SocialSettingCenterCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public SocialSettingCenterData socialSettingData;

    public final SocialSettingCenterCombineModel copy(SocialSettingCenterData socialSettingCenterData) {
        return new SocialSettingCenterCombineModel(socialSettingCenterData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SocialSettingCenterCombineModel) && Intrinsics.areEqual(this.socialSettingData, ((SocialSettingCenterCombineModel) obj).socialSettingData);
    }

    public int hashCode() {
        SocialSettingCenterData socialSettingCenterData = this.socialSettingData;
        if (socialSettingCenterData == null) {
            return 0;
        }
        return socialSettingCenterData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialSettingCenterCombineModel(socialSettingData=");
        sb.append(this.socialSettingData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SocialSettingCenterData getSocialSettingData() {
        return this.socialSettingData;
    }

    public SocialSettingCenterCombineModel() {
        this(null);
    }

    public final void setSocialSettingData(SocialSettingCenterData socialSettingCenterData) {
        this.socialSettingData = socialSettingCenterData;
    }

    public SocialSettingCenterCombineModel(SocialSettingCenterData socialSettingCenterData) {
        this.socialSettingData = socialSettingCenterData;
    }
}
