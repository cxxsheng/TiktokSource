package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import X.C1315850kEm;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRecommend implements Serializable {
    public static final C1315850kEm Companion = new Object() { // from class: X.0kEm
    };
    public static final int ROLE_TYPE_EXPERT = 1;
    public static final int ROLE_TYPE_PARENT = 2;

    @SerializedName("recommend_role_config")
    public final RecommendRoleConfig recommendRoleConfig;

    @SerializedName("role_type")
    public final int roleType;

    @SerializedName("show_long_press_panel_button")
    public final boolean showLongPressPanelButton;

    public final TeenRecommend copy(boolean z, int i, RecommendRoleConfig recommendRoleConfig) {
        return new TeenRecommend(z, i, recommendRoleConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenRecommend)) {
            return false;
        }
        TeenRecommend teenRecommend = (TeenRecommend) obj;
        return this.showLongPressPanelButton == teenRecommend.showLongPressPanelButton && this.roleType == teenRecommend.roleType && Intrinsics.areEqual(this.recommendRoleConfig, teenRecommend.recommendRoleConfig);
    }

    public int hashCode() {
        int i = (((this.showLongPressPanelButton ? 1231 : 1237) * 31) + this.roleType) * 31;
        RecommendRoleConfig recommendRoleConfig = this.recommendRoleConfig;
        return i + (recommendRoleConfig == null ? 0 : recommendRoleConfig.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenRecommend(showLongPressPanelButton=");
        sb.append(this.showLongPressPanelButton);
        sb.append(", roleType=");
        sb.append(this.roleType);
        sb.append(", recommendRoleConfig=");
        sb.append(this.recommendRoleConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RecommendRoleConfig getRecommendRoleConfig() {
        return this.recommendRoleConfig;
    }

    public final int getRoleType() {
        return this.roleType;
    }

    public final boolean getShowLongPressPanelButton() {
        return this.showLongPressPanelButton;
    }

    public TeenRecommend() {
        this(false, 0, null);
    }

    public TeenRecommend(boolean z, int i, RecommendRoleConfig recommendRoleConfig) {
        this.showLongPressPanelButton = z;
        this.roleType = i;
        this.recommendRoleConfig = recommendRoleConfig;
    }
}
