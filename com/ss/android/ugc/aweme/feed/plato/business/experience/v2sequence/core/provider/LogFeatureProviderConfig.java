package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LogFeatureProviderConfig {
    public final String decodeParamType;
    public final String featureKey;
    public final String logEvent;
    public final List<String> logParams;
    public final List<OperatorConfig> mergeOperator;
    public final LogSceneSelectorConfig scene;

    public final LogFeatureProviderConfig copy(LogSceneSelectorConfig logSceneSelectorConfig, String featureKey, String logEvent, List<String> list, String decodeParamType, List<OperatorConfig> list2) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        Intrinsics.checkNotNullParameter(logEvent, "logEvent");
        Intrinsics.checkNotNullParameter(decodeParamType, "decodeParamType");
        return new LogFeatureProviderConfig(logSceneSelectorConfig, featureKey, logEvent, list, decodeParamType, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogFeatureProviderConfig)) {
            return false;
        }
        LogFeatureProviderConfig logFeatureProviderConfig = (LogFeatureProviderConfig) obj;
        return Intrinsics.areEqual(this.scene, logFeatureProviderConfig.scene) && Intrinsics.areEqual(this.featureKey, logFeatureProviderConfig.featureKey) && Intrinsics.areEqual(this.logEvent, logFeatureProviderConfig.logEvent) && Intrinsics.areEqual(this.logParams, logFeatureProviderConfig.logParams) && Intrinsics.areEqual(this.decodeParamType, logFeatureProviderConfig.decodeParamType) && Intrinsics.areEqual(this.mergeOperator, logFeatureProviderConfig.mergeOperator);
    }

    public int hashCode() {
        LogSceneSelectorConfig logSceneSelectorConfig = this.scene;
        int iHashCode = (((((logSceneSelectorConfig == null ? 0 : logSceneSelectorConfig.hashCode()) * 31) + this.featureKey.hashCode()) * 31) + this.logEvent.hashCode()) * 31;
        List<String> list = this.logParams;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.decodeParamType.hashCode()) * 31;
        List<OperatorConfig> list2 = this.mergeOperator;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogFeatureProviderConfig(scene=");
        sb.append(this.scene);
        sb.append(", featureKey=");
        sb.append(this.featureKey);
        sb.append(", logEvent=");
        sb.append(this.logEvent);
        sb.append(", logParams=");
        sb.append(this.logParams);
        sb.append(", decodeParamType=");
        sb.append(this.decodeParamType);
        sb.append(", mergeOperator=");
        sb.append(this.mergeOperator);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDecodeParamType() {
        return this.decodeParamType;
    }

    public final String getFeatureKey() {
        return this.featureKey;
    }

    public final String getLogEvent() {
        return this.logEvent;
    }

    public final List<String> getLogParams() {
        return this.logParams;
    }

    public final List<OperatorConfig> getMergeOperator() {
        return this.mergeOperator;
    }

    public final LogSceneSelectorConfig getScene() {
        return this.scene;
    }

    public LogFeatureProviderConfig(LogSceneSelectorConfig logSceneSelectorConfig, String featureKey, String logEvent, List<String> list, String decodeParamType, List<OperatorConfig> list2) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        Intrinsics.checkNotNullParameter(logEvent, "logEvent");
        Intrinsics.checkNotNullParameter(decodeParamType, "decodeParamType");
        this.scene = logSceneSelectorConfig;
        this.featureKey = featureKey;
        this.logEvent = logEvent;
        this.logParams = list;
        this.decodeParamType = decodeParamType;
        this.mergeOperator = list2;
    }
}
