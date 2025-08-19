package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("AWEPhotosSharp")
/* loaded from: classes28.dex */
public final class PhotosSharpAB {

    @Group(isDefault = true, value = "线上")
    public static final Config LIZ = new Config(false, CollectionsKt__CollectionsKt.emptyList(), 0, false, 0.0f, 0.0f, true, true, -1.0f, -1.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(442));
    public static final boolean LIZJ = LIZ().getEnable();

    public static final class Config {

        @SerializedName("app_memory_threshold")
        public final float appMemoryThreshold;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("enable_others")
        public final boolean enableOthers;

        @SerializedName("enable_self")
        public final boolean enableSelf;

        @SerializedName("fresco_memory_threshold")
        public final float frescoMemoryThreshold;

        @SerializedName("is_preload_sharp")
        public final boolean isPreloadSharp;

        @SerializedName("limit_length_max")
        public final float limitLengthMax;

        @SerializedName("limit_length_min")
        public final float limitLengthMin;

        @SerializedName("server_sr_url")
        public final List<String> serverSrUrl;

        @SerializedName("sharp_template_level")
        public final int sharpTemplateLevel;

        public final Config copy(boolean z, List<String> list, int i, boolean z2, float f, float f2, boolean z3, boolean z4, float f3, float f4) {
            return new Config(z, list, i, z2, f, f2, z3, z4, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enable == config.enable && Intrinsics.areEqual(this.serverSrUrl, config.serverSrUrl) && this.sharpTemplateLevel == config.sharpTemplateLevel && this.isPreloadSharp == config.isPreloadSharp && Float.compare(this.limitLengthMin, config.limitLengthMin) == 0 && Float.compare(this.limitLengthMax, config.limitLengthMax) == 0 && this.enableSelf == config.enableSelf && this.enableOthers == config.enableOthers && Float.compare(this.appMemoryThreshold, config.appMemoryThreshold) == 0 && Float.compare(this.frescoMemoryThreshold, config.frescoMemoryThreshold) == 0;
        }

        public int hashCode() {
            int i = (this.enable ? 1231 : 1237) * 31;
            List<String> list = this.serverSrUrl;
            return ((((((((((((((((i + (list == null ? 0 : list.hashCode())) * 31) + this.sharpTemplateLevel) * 31) + (this.isPreloadSharp ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.limitLengthMin)) * 31) + Float.floatToIntBits(this.limitLengthMax)) * 31) + (this.enableSelf ? 1231 : 1237)) * 31) + (this.enableOthers ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.appMemoryThreshold)) * 31) + Float.floatToIntBits(this.frescoMemoryThreshold);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enable=");
            sb.append(this.enable);
            sb.append(", serverSrUrl=");
            sb.append(this.serverSrUrl);
            sb.append(", sharpTemplateLevel=");
            sb.append(this.sharpTemplateLevel);
            sb.append(", isPreloadSharp=");
            sb.append(this.isPreloadSharp);
            sb.append(", limitLengthMin=");
            sb.append(this.limitLengthMin);
            sb.append(", limitLengthMax=");
            sb.append(this.limitLengthMax);
            sb.append(", enableSelf=");
            sb.append(this.enableSelf);
            sb.append(", enableOthers=");
            sb.append(this.enableOthers);
            sb.append(", appMemoryThreshold=");
            sb.append(this.appMemoryThreshold);
            sb.append(", frescoMemoryThreshold=");
            sb.append(this.frescoMemoryThreshold);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final float getAppMemoryThreshold() {
            return this.appMemoryThreshold;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getEnableOthers() {
            return this.enableOthers;
        }

        public final boolean getEnableSelf() {
            return this.enableSelf;
        }

        public final float getFrescoMemoryThreshold() {
            return this.frescoMemoryThreshold;
        }

        public final float getLimitLengthMax() {
            return this.limitLengthMax;
        }

        public final float getLimitLengthMin() {
            return this.limitLengthMin;
        }

        public final List<String> getServerSrUrl() {
            return this.serverSrUrl;
        }

        public final int getSharpTemplateLevel() {
            return this.sharpTemplateLevel;
        }

        public final boolean isPreloadSharp() {
            return this.isPreloadSharp;
        }

        public Config() {
            this(false, CollectionsKt__CollectionsKt.emptyList(), 0, false, 0.0f, 0.0f, true, true, -1.0f, -1.0f);
        }

        public Config(boolean z, List<String> list, int i, boolean z2, float f, float f2, boolean z3, boolean z4, float f3, float f4) {
            this.enable = z;
            this.serverSrUrl = list;
            this.sharpTemplateLevel = i;
            this.isPreloadSharp = z2;
            this.limitLengthMin = f;
            this.limitLengthMax = f2;
            this.enableSelf = z3;
            this.enableOthers = z4;
            this.appMemoryThreshold = f3;
            this.frescoMemoryThreshold = f4;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
