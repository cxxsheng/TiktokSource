package com.ss.android.ugc.aweme.feed.experiment;

import X.C02TQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("video_play_safe_check_cache")
/* loaded from: classes36.dex */
public final class VideoPlaySafeCheckCache {

    @Group(isDefault = true, value = "默认无缓存")
    public static final VideoPlySafeCheckConfig LIZ = new VideoPlySafeCheckConfig(true, 100, ReportExperiment.MASK_REPORT, 1, 6);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(410));

    public static final class VideoPlySafeCheckConfig {

        @SerializedName("cache_expire_duration")
        public final int cacheExpireDuration;

        @SerializedName("enable_cache")
        public final boolean enableCache;

        @SerializedName("lru_cache_size")
        public final int lruCacheSize;

        @SerializedName("safe_check_pack_size")
        public final int safeCheckPackSize;

        @SerializedName("safe_check_threshold")
        public final int safeCheckThreshold;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enableCache), Integer.valueOf(this.lruCacheSize), Integer.valueOf(this.cacheExpireDuration), Integer.valueOf(this.safeCheckThreshold), Integer.valueOf(this.safeCheckPackSize)};
        }

        public final VideoPlySafeCheckConfig copy(boolean z, int i, int i2, int i3, int i4) {
            return new VideoPlySafeCheckConfig(z, i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoPlySafeCheckConfig) {
                return CheckNpe.checkEqual(((VideoPlySafeCheckConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public Class getGsonSetClass() {
            return VideoPlySafeCheckConfig.class;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -1577544201:
                    if (str.equals("cache_expire_duration")) {
                        this.cacheExpireDuration = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case -1359820346:
                    if (str.equals("enable_cache")) {
                        this.enableCache = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case -1190449346:
                    if (str.equals("safe_check_pack_size")) {
                        this.safeCheckPackSize = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case -241535678:
                    if (str.equals("safe_check_threshold")) {
                        this.safeCheckThreshold = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 1186212142:
                    if (str.equals("lru_cache_size")) {
                        this.lruCacheSize = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
            }
        }

        public String toString() {
            return CheckNpe.toStringFormat("VideoPlaySafeCheckCache$VideoPlySafeCheckConfig:%s,%s,%s,%s,%s", getObjects());
        }

        public final int getCacheExpireDuration() {
            return this.cacheExpireDuration;
        }

        public final boolean getEnableCache() {
            return this.enableCache;
        }

        public final int getLruCacheSize() {
            return this.lruCacheSize;
        }

        public final int getSafeCheckPackSize() {
            return this.safeCheckPackSize;
        }

        public final int getSafeCheckThreshold() {
            return this.safeCheckThreshold;
        }

        public VideoPlySafeCheckConfig() {
            this(false, 100, 300, 2, 6);
        }

        public VideoPlySafeCheckConfig(boolean z, int i, int i2, int i3, int i4) {
            this.enableCache = z;
            this.lruCacheSize = i;
            this.cacheExpireDuration = i2;
            this.safeCheckThreshold = i3;
            this.safeCheckPackSize = i4;
        }
    }
}
