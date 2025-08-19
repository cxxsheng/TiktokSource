package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("recently_use_apps_preload_miniapp")
/* loaded from: classes13.dex */
public final class RecentlyUseAppsPreloadExp {

    @Group(isDefault = true, value = "线上策略，不预加载小程序")
    public static final a LIZ = new a(false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(772));

    public static final class a {

        @SerializedName("enable")
        public final boolean LIZ;

        @SerializedName("initDayUsed")
        public final int LIZIZ;

        public final Object[] LIZJ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return CheckNpe.checkEqual(((a) obj).LIZJ(), LIZJ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZJ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("RecentlyUseAppsPreloadExp$RecentlyUseAppsPreloadConfig:%s,%s", LIZJ());
        }

        public final boolean LIZ() {
            return this.LIZ;
        }

        public final int LIZIZ() {
            return this.LIZIZ;
        }

        public a() {
            this(false, 0);
        }

        public a(boolean z, int i) {
            this.LIZ = z;
            this.LIZIZ = i;
        }
    }
}
