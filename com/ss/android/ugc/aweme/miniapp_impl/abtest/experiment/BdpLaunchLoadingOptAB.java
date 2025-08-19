package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("bdp_mgl_launch_loading_opt_ab")
/* loaded from: classes13.dex */
public final class BdpLaunchLoadingOptAB {

    @Group(isDefault = true, value = "default")
    public static final a LIZ = new a(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(770));

    public static final class a {

        @SerializedName("enable")
        public final boolean LIZ;

        public final Object[] LIZIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return CheckNpe.checkEqual(((a) obj).LIZIZ(), LIZIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("BdpLaunchLoadingOptAB$LaunchLoadingOptConfig:%s", LIZIZ());
        }

        public final boolean LIZ() {
            return this.LIZ;
        }

        public a() {
            this(false);
        }

        public a(boolean z) {
            this.LIZ = z;
        }
    }
}
