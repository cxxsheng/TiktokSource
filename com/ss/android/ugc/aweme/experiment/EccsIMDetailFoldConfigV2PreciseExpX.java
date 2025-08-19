package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "eccs_im_detail_fold_config_v2")
/* loaded from: classes.dex */
public final class EccsIMDetailFoldConfigV2PreciseExpX {
    public static final EccsIMDetailFoldConfigV2PreciseExpX INSTANCE = new EccsIMDetailFoldConfigV2PreciseExpX();

    @Group(isDefault = true, value = "对照组：线上")
    public static final Bean LIZ = new Bean(0, null, MapsKt__MapsKt.emptyMap());

    public static final class Bean {

        @SerializedName("feature_enable")
        public final Integer featureEnable;

        @SerializedName("fold_group_config")
        public final Map<String, FoldGroupConfig> foldGroupConfig;

        @SerializedName("is_in_experiment")
        public final Integer isInExperiment;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bean)) {
                return false;
            }
            Bean bean = (Bean) obj;
            return Intrinsics.areEqual(this.featureEnable, bean.featureEnable) && Intrinsics.areEqual(this.isInExperiment, bean.isInExperiment) && Intrinsics.areEqual(this.foldGroupConfig, bean.foldGroupConfig);
        }

        public final int hashCode() {
            Integer num = this.featureEnable;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.isInExperiment;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Map<String, FoldGroupConfig> map = this.foldGroupConfig;
            return iHashCode2 + (map != null ? map.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bean(featureEnable=");
            sb.append(this.featureEnable);
            sb.append(", isInExperiment=");
            sb.append(this.isInExperiment);
            sb.append(", foldGroupConfig=");
            sb.append(this.foldGroupConfig);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getFeatureEnable() {
            return this.featureEnable;
        }

        public final Map<String, FoldGroupConfig> getFoldGroupConfig() {
            return this.foldGroupConfig;
        }

        public final Integer isInExperiment() {
            return this.isInExperiment;
        }

        public Bean() {
            this(null, null, MapsKt__MapsKt.emptyMap());
        }

        public Bean(Integer num, Integer num2, Map<String, FoldGroupConfig> map) {
            this.featureEnable = num;
            this.isInExperiment = num2;
            this.foldGroupConfig = map;
        }
    }

    public static final class FoldGroupConfig {

        @SerializedName("fold_disable")
        public final Integer LIZ;

        @SerializedName("fold_enable")
        public final Integer foldEnable;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FoldGroupConfig)) {
                return false;
            }
            FoldGroupConfig foldGroupConfig = (FoldGroupConfig) obj;
            return Intrinsics.areEqual(this.LIZ, foldGroupConfig.LIZ) && Intrinsics.areEqual(this.foldEnable, foldGroupConfig.foldEnable);
        }

        public final int hashCode() {
            Integer num = this.LIZ;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.foldEnable;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FoldGroupConfig(foldDisable=");
            sb.append(this.LIZ);
            sb.append(", foldEnable=");
            sb.append(this.foldEnable);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getFoldEnable() {
            return this.foldEnable;
        }

        public FoldGroupConfig() {
            this(0, 0);
        }

        public FoldGroupConfig(Integer num, Integer num2) {
            this.LIZ = num;
            this.foldEnable = num2;
        }
    }

    public final Bean expFlag() {
        return (Bean) ABManager.getInstance().getValueSafely(true, "eccs_im_detail_fold_config_v2", 31744, Bean.class, LIZ);
    }

    static {
        new Bean(1, null, MapsKt__MapsKt.mapOf(TuplesKt.to("fold_default_config", new FoldGroupConfig(0, 0)), TuplesKt.to("MemberMarketing", new FoldGroupConfig(0, 1))));
    }
}
