package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("inner_banner_display_duration")
/* loaded from: classes41.dex */
public final class InnerPushBannerDisplayDurationSettings {
    public static final InnerPushBannerDisplayDurationSettings INSTANCE = new InnerPushBannerDisplayDurationSettings();

    @Group(isDefault = true)
    public static final Config DEFAULT = new Config(false, 6.0d, null, null, null);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(8));

    public static final class Config {

        /* renamed from: default, reason: not valid java name */
        @SerializedName("default")
        public final double f43default;

        @SerializedName("enabled")
        public final boolean enabled;

        @SerializedName("group_config")
        public final Map<String, Double> groupConfig;

        @SerializedName("template_id_config")
        public final Map<String, Double> idConfig;

        @SerializedName("type_config")
        public final Map<String, Double> typeConfig;

        public final Config copy(boolean z, double d, Map<String, Double> map, Map<String, Double> map2, Map<String, Double> map3) {
            return new Config(z, d, map, map2, map3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enabled == config.enabled && Double.compare(this.f43default, config.f43default) == 0 && Intrinsics.areEqual(this.groupConfig, config.groupConfig) && Intrinsics.areEqual(this.typeConfig, config.typeConfig) && Intrinsics.areEqual(this.idConfig, config.idConfig);
        }

        public int hashCode() {
            int i = (this.enabled ? 1231 : 1237) * 31;
            long jDoubleToLongBits = Double.doubleToLongBits(this.f43default);
            int i2 = (i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
            Map<String, Double> map = this.groupConfig;
            int iHashCode = (i2 + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, Double> map2 = this.typeConfig;
            int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
            Map<String, Double> map3 = this.idConfig;
            return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enabled=");
            sb.append(this.enabled);
            sb.append(", default=");
            sb.append(this.f43default);
            sb.append(", groupConfig=");
            sb.append(this.groupConfig);
            sb.append(", typeConfig=");
            sb.append(this.typeConfig);
            sb.append(", idConfig=");
            sb.append(this.idConfig);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final double getDefault() {
            return this.f43default;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final Map<String, Double> getGroupConfig() {
            return this.groupConfig;
        }

        public final Map<String, Double> getIdConfig() {
            return this.idConfig;
        }

        public final Map<String, Double> getTypeConfig() {
            return this.typeConfig;
        }

        public Config() {
            this(false, 6.0d, null, null, null);
        }

        public Config(boolean z, double d, Map<String, Double> map, Map<String, Double> map2, Map<String, Double> map3) {
            this.enabled = z;
            this.f43default = d;
            this.groupConfig = map;
            this.typeConfig = map2;
            this.idConfig = map3;
        }
    }

    private final Config getConfig() {
        return (Config) config$delegate.getValue();
    }

    @JvmStatic
    public static final Double getDuration(String group, String type, long j) {
        Double d;
        Double d2;
        Double d3;
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(type, "type");
        InnerPushBannerDisplayDurationSettings innerPushBannerDisplayDurationSettings = INSTANCE;
        if (!innerPushBannerDisplayDurationSettings.getConfig().getEnabled()) {
            InnerPushLog2.i(InnerPushModuleTag.DURATION, "Config not enabled", null);
            return null;
        }
        Map<String, Double> idConfig = innerPushBannerDisplayDurationSettings.getConfig().getIdConfig();
        if (idConfig != null && (d3 = idConfig.get(String.valueOf(j))) != null) {
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.DURATION;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Using template_id_config: ");
            sb.append(d3);
            InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
            return d3;
        }
        Map<String, Double> typeConfig = innerPushBannerDisplayDurationSettings.getConfig().getTypeConfig();
        if (typeConfig != null && (d2 = typeConfig.get(type)) != null) {
            InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.DURATION;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Using type_config: ");
            sb2.append(d2);
            InnerPushLog2.i(innerPushModuleTag2, StringBuilderCache.release(sb2), null);
            return d2;
        }
        Map<String, Double> groupConfig = innerPushBannerDisplayDurationSettings.getConfig().getGroupConfig();
        if (groupConfig != null && (d = groupConfig.get(group)) != null) {
            InnerPushModuleTag innerPushModuleTag3 = InnerPushModuleTag.DURATION;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Using group_config: ");
            sb3.append(d);
            InnerPushLog2.i(innerPushModuleTag3, StringBuilderCache.release(sb3), null);
            return d;
        }
        double d4 = innerPushBannerDisplayDurationSettings.getConfig().getDefault();
        InnerPushModuleTag innerPushModuleTag4 = InnerPushModuleTag.DURATION;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Using default: ");
        sb4.append(d4);
        InnerPushLog2.i(innerPushModuleTag4, StringBuilderCache.release(sb4), null);
        return Double.valueOf(d4);
    }
}
