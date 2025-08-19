package com.ss.android.ugc.aweme.social.camera.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCameraConfig implements Serializable {
    public final SocialCameraCreationType creationType;
    public final SocialCameraFeatureType featureType;
    public final SocialCameraFlowType flowType;

    public final SocialCameraConfig copy(SocialCameraCreationType creationType, SocialCameraFeatureType featureType, SocialCameraFlowType flowType) {
        Intrinsics.checkNotNullParameter(creationType, "creationType");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return new SocialCameraConfig(creationType, featureType, flowType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialCameraConfig)) {
            return false;
        }
        SocialCameraConfig socialCameraConfig = (SocialCameraConfig) obj;
        return this.creationType == socialCameraConfig.creationType && this.featureType == socialCameraConfig.featureType && this.flowType == socialCameraConfig.flowType;
    }

    public int hashCode() {
        return (((this.creationType.hashCode() * 31) + this.featureType.hashCode()) * 31) + this.flowType.hashCode();
    }

    public final SocialCameraCreationType getCreationType() {
        return this.creationType;
    }

    public final SocialCameraFeatureType getFeatureType() {
        return this.featureType;
    }

    public final SocialCameraFlowType getFlowType() {
        return this.flowType;
    }

    public SocialCameraConfig() {
        this(SocialCameraCreationType.DEFAULT, SocialCameraFeatureType.DEFAULT, SocialCameraFlowType.DEFAULT);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCameraConfig creationType: ");
        sb.append(this.creationType);
        sb.append(" featureType: ");
        sb.append(this.featureType);
        sb.append(" flowType: ");
        sb.append(this.flowType);
        return StringBuilderCache.release(sb);
    }

    public SocialCameraConfig(SocialCameraCreationType creationType, SocialCameraFeatureType featureType, SocialCameraFlowType flowType) {
        Intrinsics.checkNotNullParameter(creationType, "creationType");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        this.creationType = creationType;
        this.featureType = featureType;
        this.flowType = flowType;
    }
}
