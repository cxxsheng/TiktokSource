package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("recently_use_apps_preload_minigame")
/* loaded from: classes14.dex */
public final class RecentlyUseGamesPreloadExp {

    @Group(isDefault = true, value = "线上策略，不预加载小游戏")
    public static final a LIZ = new a(false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(487));

    public static final class a {

        @SerializedName("preloadEnable")
        public final boolean LIZ;

        @SerializedName("gameDayUsed")
        public final int LIZIZ;

        public final Object[] LIZIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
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
            return CheckNpe.toStringFormat("RecentlyUseGamesPreloadExp$RecentlyUseGamesPreloadConfig:%s,%s", LIZIZ());
        }

        public final int LIZ() {
            return this.LIZIZ;
        }

        public final boolean LIZJ() {
            return this.LIZ;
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
