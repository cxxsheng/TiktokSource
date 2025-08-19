package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ShopOptimizeConfig {

    @SerializedName("enable_optimize")
    public final boolean enableOptimize;

    @SerializedName("only_parallel_lynx")
    public final boolean onlyParallelLynx;

    @SerializedName("parallel_render_card_blacklist")
    public final List<Integer> parallelRenderCardBlacklist;

    public final ShopOptimizeConfig copy(boolean z, List<Integer> list, boolean z2) {
        return new ShopOptimizeConfig(z, list, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopOptimizeConfig)) {
            return false;
        }
        ShopOptimizeConfig shopOptimizeConfig = (ShopOptimizeConfig) obj;
        return this.enableOptimize == shopOptimizeConfig.enableOptimize && Intrinsics.areEqual(this.parallelRenderCardBlacklist, shopOptimizeConfig.parallelRenderCardBlacklist) && this.onlyParallelLynx == shopOptimizeConfig.onlyParallelLynx;
    }

    public int hashCode() {
        int i = (this.enableOptimize ? 1231 : 1237) * 31;
        List<Integer> list = this.parallelRenderCardBlacklist;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.onlyParallelLynx ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopOptimizeConfig(enableOptimize=");
        sb.append(this.enableOptimize);
        sb.append(", parallelRenderCardBlacklist=");
        sb.append(this.parallelRenderCardBlacklist);
        sb.append(", onlyParallelLynx=");
        sb.append(this.onlyParallelLynx);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableOptimize() {
        return this.enableOptimize;
    }

    public final boolean getOnlyParallelLynx() {
        return this.onlyParallelLynx;
    }

    public final List<Integer> getParallelRenderCardBlacklist() {
        return this.parallelRenderCardBlacklist;
    }

    public ShopOptimizeConfig() {
        this(false, new ArrayList(), true);
    }

    public ShopOptimizeConfig(boolean z, List<Integer> list, boolean z2) {
        this.enableOptimize = z;
        this.parallelRenderCardBlacklist = list;
        this.onlyParallelLynx = z2;
    }
}
