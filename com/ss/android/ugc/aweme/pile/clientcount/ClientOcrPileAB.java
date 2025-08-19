package com.ss.android.ugc.aweme.pile.clientcount;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@ABKey("client_ocr_pile_avoid_ab")
/* loaded from: classes36.dex */
public final class ClientOcrPileAB {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, 2, CollectionsKt__CollectionsKt.emptyList(), false, false, 0.2d, 0.65d);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(735));

    public static final class Config {
        public final boolean TopSafeMatNeedScale;
        public final List<String> bottomBarWhiteList;
        public final double bottomRatio;
        public final boolean enable;
        public final int foldMaxLine;
        public final boolean leftSafeMatNeedFold;
        public final double topRatio;

        public final Config copy(boolean z, int i, List<String> list, boolean z2, boolean z3, double d, double d2) {
            return new Config(z, i, list, z2, z3, d, d2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enable == config.enable && this.foldMaxLine == config.foldMaxLine && Intrinsics.areEqual(this.bottomBarWhiteList, config.bottomBarWhiteList) && this.leftSafeMatNeedFold == config.leftSafeMatNeedFold && this.TopSafeMatNeedScale == config.TopSafeMatNeedScale && Double.compare(this.topRatio, config.topRatio) == 0 && Double.compare(this.bottomRatio, config.bottomRatio) == 0;
        }

        public int hashCode() {
            int i = (((this.enable ? 1231 : 1237) * 31) + this.foldMaxLine) * 31;
            List<String> list = this.bottomBarWhiteList;
            int iHashCode = (((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.leftSafeMatNeedFold ? 1231 : 1237)) * 31) + (this.TopSafeMatNeedScale ? 1231 : 1237)) * 31;
            long jDoubleToLongBits = Double.doubleToLongBits(this.topRatio);
            int i2 = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
            long jDoubleToLongBits2 = Double.doubleToLongBits(this.bottomRatio);
            return i2 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enable=");
            sb.append(this.enable);
            sb.append(", foldMaxLine=");
            sb.append(this.foldMaxLine);
            sb.append(", bottomBarWhiteList=");
            sb.append(this.bottomBarWhiteList);
            sb.append(", leftSafeMatNeedFold=");
            sb.append(this.leftSafeMatNeedFold);
            sb.append(", TopSafeMatNeedScale=");
            sb.append(this.TopSafeMatNeedScale);
            sb.append(", topRatio=");
            sb.append(this.topRatio);
            sb.append(", bottomRatio=");
            sb.append(this.bottomRatio);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<String> getBottomBarWhiteList() {
            return this.bottomBarWhiteList;
        }

        public final double getBottomRatio() {
            return this.bottomRatio;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final int getFoldMaxLine() {
            return this.foldMaxLine;
        }

        public final boolean getLeftSafeMatNeedFold() {
            return this.leftSafeMatNeedFold;
        }

        public final double getTopRatio() {
            return this.topRatio;
        }

        public final boolean getTopSafeMatNeedScale() {
            return this.TopSafeMatNeedScale;
        }

        public Config() {
            this(false, 2, CollectionsKt__CollectionsKt.emptyList(), false, false, 0.2d, 0.65d);
        }

        public Config(boolean z, int i, List<String> list, boolean z2, boolean z3, double d, double d2) {
            this.enable = z;
            this.foldMaxLine = i;
            this.bottomBarWhiteList = list;
            this.leftSafeMatNeedFold = z2;
            this.TopSafeMatNeedScale = z3;
            this.topRatio = d;
            this.bottomRatio = d2;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
