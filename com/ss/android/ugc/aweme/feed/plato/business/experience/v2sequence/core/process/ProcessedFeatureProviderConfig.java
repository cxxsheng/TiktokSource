package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProcessedFeatureProviderConfig {
    public final String featureKey;
    public final List<OperatorConfig> featureOperator;
    public final String fromFeatureKey;
    public final List<OperatorConfig> mergeOperator;
    public final SceneSelectConfig sceneConfig;

    public final ProcessedFeatureProviderConfig copy(String fromFeatureKey, String featureKey, SceneSelectConfig sceneSelectConfig, List<OperatorConfig> list, List<OperatorConfig> list2) {
        Intrinsics.checkNotNullParameter(fromFeatureKey, "fromFeatureKey");
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        return new ProcessedFeatureProviderConfig(fromFeatureKey, featureKey, sceneSelectConfig, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessedFeatureProviderConfig)) {
            return false;
        }
        ProcessedFeatureProviderConfig processedFeatureProviderConfig = (ProcessedFeatureProviderConfig) obj;
        return Intrinsics.areEqual(this.fromFeatureKey, processedFeatureProviderConfig.fromFeatureKey) && Intrinsics.areEqual(this.featureKey, processedFeatureProviderConfig.featureKey) && Intrinsics.areEqual(this.sceneConfig, processedFeatureProviderConfig.sceneConfig) && Intrinsics.areEqual(this.mergeOperator, processedFeatureProviderConfig.mergeOperator) && Intrinsics.areEqual(this.featureOperator, processedFeatureProviderConfig.featureOperator);
    }

    public int hashCode() {
        int iHashCode = ((this.fromFeatureKey.hashCode() * 31) + this.featureKey.hashCode()) * 31;
        SceneSelectConfig sceneSelectConfig = this.sceneConfig;
        int iHashCode2 = (iHashCode + (sceneSelectConfig == null ? 0 : sceneSelectConfig.hashCode())) * 31;
        List<OperatorConfig> list = this.mergeOperator;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<OperatorConfig> list2 = this.featureOperator;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessedFeatureProviderConfig(fromFeatureKey=");
        sb.append(this.fromFeatureKey);
        sb.append(", featureKey=");
        sb.append(this.featureKey);
        sb.append(", sceneConfig=");
        sb.append(this.sceneConfig);
        sb.append(", mergeOperator=");
        sb.append(this.mergeOperator);
        sb.append(", featureOperator=");
        sb.append(this.featureOperator);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeatureKey() {
        return this.featureKey;
    }

    public final List<OperatorConfig> getFeatureOperator() {
        return this.featureOperator;
    }

    public final String getFromFeatureKey() {
        return this.fromFeatureKey;
    }

    public final List<OperatorConfig> getMergeOperator() {
        return this.mergeOperator;
    }

    public final SceneSelectConfig getSceneConfig() {
        return this.sceneConfig;
    }

    public ProcessedFeatureProviderConfig(String fromFeatureKey, String featureKey, SceneSelectConfig sceneSelectConfig, List<OperatorConfig> list, List<OperatorConfig> list2) {
        Intrinsics.checkNotNullParameter(fromFeatureKey, "fromFeatureKey");
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        this.fromFeatureKey = fromFeatureKey;
        this.featureKey = featureKey;
        this.sceneConfig = sceneSelectConfig;
        this.mergeOperator = list;
        this.featureOperator = list2;
    }
}
