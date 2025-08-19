package com.ss.android.ugc.aweme.feed.anchor.framework.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_anchor_framework_desc_opt_v2")
/* loaded from: classes13.dex */
public final class FeedAnchorFrameworkDescOptV2 {

    @Group(isDefault = true, value = "实验组1,默认,开启log + 关闭修复")
    public static final Config LIZ;
    public static final Lazy LIZIZ;

    public static final class Config {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("fix")
        public final boolean fix;

        @SerializedName("log")
        public final boolean log;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.log), Boolean.valueOf(this.fix)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3) {
            return new Config(z, z2, z3);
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
            return CheckNpe.toStringFormat("FeedAnchorFrameworkDescOptV2$Config:%s,%s,%s", getObjects());
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getFix() {
            return this.fix;
        }

        public final boolean getLog() {
            return this.log;
        }

        public Config() {
            this(false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3) {
            this.enable = z;
            this.log = z2;
            this.fix = z3;
        }
    }

    static {
        new Config(false, false, false);
        LIZ = new Config(true, true, false);
        new Config(true, true, true);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(524));
    }
}
