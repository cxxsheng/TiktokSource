package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

@ABKey("tool_opt_effect_delay")
/* loaded from: classes9.dex */
public final class ToolOptEffectDelay {

    @Group(isDefault = true, value = "默认：线上")
    public static final Config LIZ = new Config(0, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(375));

    public static final class Config {

        @SerializedName("enable_strategy")
        public final int enableStrategy;

        @SerializedName("shootway_list")
        public final List<String> shootWayList;

        public final Config copy(int i, List<String> list) {
            return new Config(i, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enableStrategy == config.enableStrategy && Intrinsics.areEqual(this.shootWayList, config.shootWayList);
        }

        public int hashCode() {
            int i = this.enableStrategy * 31;
            List<String> list = this.shootWayList;
            return i + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enableStrategy=");
            sb.append(this.enableStrategy);
            sb.append(", shootWayList=");
            sb.append(this.shootWayList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getEnableStrategy() {
            return this.enableStrategy;
        }

        public final List<String> getShootWayList() {
            return this.shootWayList;
        }

        public Config() {
            this(0, null);
        }

        public Config(int i, List<String> list) {
            this.enableStrategy = i;
            this.shootWayList = list;
        }
    }
}
