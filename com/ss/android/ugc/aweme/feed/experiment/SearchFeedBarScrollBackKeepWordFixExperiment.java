package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("feed_bar_scroll_back_keep_word_fix")
/* loaded from: classes40.dex */
public final class SearchFeedBarScrollBackKeepWordFixExperiment {

    @Group(isDefault = true, value = "默认")
    public static final BarLRUCacheConfig LIZ = new BarLRUCacheConfig(false, false, false, false, false, false, 58, 58);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(517));

    public static final class BarLRUCacheConfig {

        @SerializedName("lru_bar_model_max_cache_cnt")
        public final int lruBarModelCacheMax;

        @SerializedName("lru_cache_fix_enable")
        public final boolean lruCacheFixEnable;

        @SerializedName("lru_cache_key")
        public final boolean lruCacheKey;

        @SerializedName("lru_cache_put_opt")
        public final boolean lruCachePutOpt;

        @SerializedName("lru_multi_bar_cache_fix_enable")
        public final boolean lruMultiBarCacheFixEnable;

        @SerializedName("lru_multi_bar_cache_key")
        public final boolean lruMultiBarCacheKey;

        @SerializedName("lru_multi_bar_cache_put_opt")
        public final boolean lruMultiBarCachePutOpt;

        @SerializedName("lru_multi_bar_model_max_cache_cnt")
        public final int lruMultiBarModelCacheMax;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.lruCacheFixEnable), Boolean.valueOf(this.lruMultiBarCacheFixEnable), Boolean.valueOf(this.lruCacheKey), Boolean.valueOf(this.lruMultiBarCacheKey), Boolean.valueOf(this.lruCachePutOpt), Boolean.valueOf(this.lruMultiBarCachePutOpt), Integer.valueOf(this.lruBarModelCacheMax), Integer.valueOf(this.lruMultiBarModelCacheMax)};
        }

        public final BarLRUCacheConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, int i2) {
            return new BarLRUCacheConfig(z, z2, z3, z4, z5, z6, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BarLRUCacheConfig) {
                return CheckNpe.checkEqual(((BarLRUCacheConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("SearchFeedBarScrollBackKeepWordFixExperiment$BarLRUCacheConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getLruBarModelCacheMax() {
            return this.lruBarModelCacheMax;
        }

        public final boolean getLruCacheFixEnable() {
            return this.lruCacheFixEnable;
        }

        public final boolean getLruCacheKey() {
            return this.lruCacheKey;
        }

        public final boolean getLruCachePutOpt() {
            return this.lruCachePutOpt;
        }

        public final boolean getLruMultiBarCacheFixEnable() {
            return this.lruMultiBarCacheFixEnable;
        }

        public final boolean getLruMultiBarCacheKey() {
            return this.lruMultiBarCacheKey;
        }

        public final boolean getLruMultiBarCachePutOpt() {
            return this.lruMultiBarCachePutOpt;
        }

        public final int getLruMultiBarModelCacheMax() {
            return this.lruMultiBarModelCacheMax;
        }

        public BarLRUCacheConfig() {
            this(false, false, false, false, false, false, 58, 58);
        }

        public BarLRUCacheConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, int i2) {
            this.lruCacheFixEnable = z;
            this.lruMultiBarCacheFixEnable = z2;
            this.lruCacheKey = z3;
            this.lruMultiBarCacheKey = z4;
            this.lruCachePutOpt = z5;
            this.lruMultiBarCachePutOpt = z6;
            this.lruBarModelCacheMax = i;
            this.lruMultiBarModelCacheMax = i2;
        }
    }

    public static BarLRUCacheConfig LIZ() {
        return (BarLRUCacheConfig) LIZIZ.getValue();
    }
}
