package com.ss.android.ugc.aweme.search.abtest.experiment;

import android.content.Context;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_back_gesture_opt_edge_config_ab")
/* loaded from: classes13.dex */
public final class SearchBackGestureOptEdgeConfigAB {

    @Group(isDefault = true, value = "线上对照")
    public static final EdgeConfig LIZ = new EdgeConfig(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(852));

    public static final class EdgeConfig {

        @SerializedName("edge_dp")
        public final Integer edgeDp;

        @SerializedName("edge_screen_ratio")
        public final Float edgeScreenRatio;

        public final EdgeConfig copy(Integer num, Float f) {
            return new EdgeConfig(num, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EdgeConfig)) {
                return false;
            }
            EdgeConfig edgeConfig = (EdgeConfig) obj;
            return Intrinsics.areEqual(this.edgeDp, edgeConfig.edgeDp) && Intrinsics.areEqual((Object) this.edgeScreenRatio, (Object) edgeConfig.edgeScreenRatio);
        }

        public int hashCode() {
            Integer num = this.edgeDp;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Float f = this.edgeScreenRatio;
            return iHashCode + (f != null ? f.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EdgeConfig(edgeDp=");
            sb.append(this.edgeDp);
            sb.append(", edgeScreenRatio=");
            sb.append(this.edgeScreenRatio);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getEdgeDp() {
            return this.edgeDp;
        }

        public final Float getEdgeScreenRatio() {
            return this.edgeScreenRatio;
        }

        public EdgeConfig() {
            this(null, null);
        }

        public final boolean isValid() {
            if (this.edgeDp == null && this.edgeScreenRatio == null) {
                return false;
            }
            return true;
        }

        public EdgeConfig(Integer num, Float f) {
            this.edgeDp = num;
            this.edgeScreenRatio = f;
        }
    }

    @JvmStatic
    public static final Integer LIZ(Context context) {
        Integer numValueOf;
        Integer numValueOf2;
        if (context == null) {
            return null;
        }
        if (SearchBackGestureOptimize.LIZLLL()) {
            return Integer.valueOf(ScreenUtils.getScreenWidth2(context));
        }
        Lazy lazy = LIZIZ;
        if (((EdgeConfig) lazy.getValue()).getEdgeDp() != null) {
            numValueOf = Integer.valueOf(UIUtils.INSTANCE.dp2px(context, r0.intValue()));
        } else {
            numValueOf = null;
        }
        Float edgeScreenRatio = ((EdgeConfig) lazy.getValue()).getEdgeScreenRatio();
        if (edgeScreenRatio != null) {
            numValueOf2 = Integer.valueOf((int) (edgeScreenRatio.floatValue() * ScreenUtils.getScreenWidth2(context)));
        } else {
            numValueOf2 = null;
        }
        if (numValueOf != null) {
            if (numValueOf2 != null) {
                return Integer.valueOf(Math.min(numValueOf.intValue(), numValueOf2.intValue()));
            }
            return numValueOf;
        }
        if (numValueOf2 == null) {
            return null;
        }
        return numValueOf2;
    }
}
