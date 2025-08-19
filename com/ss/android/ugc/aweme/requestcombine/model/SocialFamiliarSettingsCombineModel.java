package com.ss.android.ugc.aweme.requestcombine.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SocialFamiliarSettingsCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public SocialFamiliarSettingData socialFamiliarSettingData;

    public final SocialFamiliarSettingsCombineModel copy(SocialFamiliarSettingData socialFamiliarSettingData) {
        return new SocialFamiliarSettingsCombineModel(socialFamiliarSettingData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SocialFamiliarSettingsCombineModel) && Intrinsics.areEqual(this.socialFamiliarSettingData, ((SocialFamiliarSettingsCombineModel) obj).socialFamiliarSettingData);
    }

    public int hashCode() {
        SocialFamiliarSettingData socialFamiliarSettingData = this.socialFamiliarSettingData;
        if (socialFamiliarSettingData == null) {
            return 0;
        }
        return socialFamiliarSettingData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialFamiliarSettingsCombineModel(socialFamiliarSettingData=");
        sb.append(this.socialFamiliarSettingData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SocialFamiliarSettingData getSocialFamiliarSettingData() {
        return this.socialFamiliarSettingData;
    }

    public SocialFamiliarSettingsCombineModel() {
        this(null);
    }

    public final void setSocialFamiliarSettingData(SocialFamiliarSettingData socialFamiliarSettingData) {
        this.socialFamiliarSettingData = socialFamiliarSettingData;
    }

    public SocialFamiliarSettingsCombineModel(SocialFamiliarSettingData socialFamiliarSettingData) {
        this.socialFamiliarSettingData = socialFamiliarSettingData;
    }
}
