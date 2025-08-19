package com.ss.android.ugc.aweme.juggle.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("feed_horizontal_colouring_opt_ab")
/* loaded from: classes45.dex */
public final class FeedHorizontalColouringOptAB {

    @Group(isDefault = true, value = "feed_colouring_opt_ab_default")
    public static final Config LIZ = new Config(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(640));

    public static final class Config {
        public final boolean enableColorCache;
        public final boolean interceptBlack;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enableColorCache), Boolean.valueOf(this.interceptBlack)};
        }

        public final Config copy(boolean z, boolean z2) {
            return new Config(z, z2);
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
            return CheckNpe.toStringFormat("FeedHorizontalColouringOptAB$Config:%s,%s", getObjects());
        }

        public final boolean getEnableColorCache() {
            return this.enableColorCache;
        }

        public final boolean getInterceptBlack() {
            return this.interceptBlack;
        }

        public Config() {
            this(false, false);
        }

        public Config(boolean z, boolean z2) {
            this.enableColorCache = z;
            this.interceptBlack = z2;
        }
    }
}
