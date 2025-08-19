package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GuideConfig implements Serializable {

    @SerializedName("homepage_guide")
    public final GuideEntity homepageGuide;

    @SerializedName("info_guide")
    public final GuideEntity infoGuide;

    public final GuideConfig copy(GuideEntity guideEntity, GuideEntity guideEntity2) {
        return new GuideConfig(guideEntity, guideEntity2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideConfig)) {
            return false;
        }
        GuideConfig guideConfig = (GuideConfig) obj;
        return Intrinsics.areEqual(this.infoGuide, guideConfig.infoGuide) && Intrinsics.areEqual(this.homepageGuide, guideConfig.homepageGuide);
    }

    public int hashCode() {
        GuideEntity guideEntity = this.infoGuide;
        int iHashCode = (guideEntity == null ? 0 : guideEntity.hashCode()) * 31;
        GuideEntity guideEntity2 = this.homepageGuide;
        return iHashCode + (guideEntity2 != null ? guideEntity2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideConfig(infoGuide=");
        sb.append(this.infoGuide);
        sb.append(", homepageGuide=");
        sb.append(this.homepageGuide);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GuideEntity getHomepageGuide() {
        return this.homepageGuide;
    }

    public final GuideEntity getInfoGuide() {
        return this.infoGuide;
    }

    public GuideConfig() {
        this(null, null);
    }

    public GuideConfig(GuideEntity guideEntity, GuideEntity guideEntity2) {
        this.infoGuide = guideEntity;
        this.homepageGuide = guideEntity2;
    }
}
