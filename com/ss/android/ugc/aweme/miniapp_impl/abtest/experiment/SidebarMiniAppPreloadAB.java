package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

@ABKey("sidebar_miniapp_preload_config")
/* loaded from: classes14.dex */
public final class SidebarMiniAppPreloadAB {

    @Group(isDefault = true, value = "打开侧边栏后进行小程序预加载的策略配置")
    public static final a LIZ = new a(0, false, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(488));

    public static final class a {

        @SerializedName("preloadLevel")
        public final int LIZ;

        @SerializedName("isTimeOpt")
        public final boolean LIZIZ;

        @SerializedName("whiteList")
        public final List<String> LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.LIZ == aVar.LIZ && this.LIZIZ == aVar.LIZIZ && Intrinsics.areEqual(this.LIZJ, aVar.LIZJ);
        }

        public final int hashCode() {
            int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
            List<String> list = this.LIZJ;
            return i + (list == null ? 0 : list.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(preloadLevel=");
            sb.append(this.LIZ);
            sb.append(", isTimeOpt=");
            sb.append(this.LIZIZ);
            sb.append(", whiteList=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int LIZ() {
            return this.LIZ;
        }

        public final List<String> LIZIZ() {
            return this.LIZJ;
        }

        public final boolean LIZJ() {
            return this.LIZIZ;
        }

        public a() {
            this(0, false, null);
        }

        public a(int i, boolean z, List<String> list) {
            this.LIZ = i;
            this.LIZIZ = z;
            this.LIZJ = list;
        }
    }
}
