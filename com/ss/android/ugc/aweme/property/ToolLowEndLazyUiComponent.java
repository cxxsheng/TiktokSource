package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("tool_low_end_lazy_ui_components")
/* loaded from: classes9.dex */
public final class ToolLowEndLazyUiComponent {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(372));
    public static boolean LIZJ = true;

    public static final class Config {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("lazy_time")
        public final long lazyTime;

        @SerializedName("only_hot_lazy")
        public final boolean onlyHotLazy;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.onlyHotLazy), Long.valueOf(this.lazyTime)};
        }

        public final Config copy(boolean z, boolean z2, long j) {
            return new Config(z, z2, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ToolLowEndLazyUiComponent$Config:%s,%s,%s", getObjects());
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final long getLazyTime() {
            return this.lazyTime;
        }

        public final boolean getOnlyHotLazy() {
            return this.onlyHotLazy;
        }

        public Config() {
            this(false, false, 0L);
        }

        public Config(boolean z, boolean z2, long j) {
            this.enable = z;
            this.onlyHotLazy = z2;
            this.lazyTime = j;
        }
    }
}
