package com.ss.android.ugc.aweme.juggle.ability.cloudpile;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ocr_pile_avoid_ab")
/* loaded from: classes36.dex */
public final class OcrPileAvoidAB {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, 2, CollectionsKt__CollectionsKt.emptyList(), false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(583));

    public static final class Config {
        public final List<String> bottomBarWhiteList;
        public final boolean enable;
        public final int foldMaxLine;
        public final boolean videoAreaEnable;

        public final Config copy(boolean z, int i, List<String> list, boolean z2) {
            return new Config(z, i, list, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enable == config.enable && this.foldMaxLine == config.foldMaxLine && Intrinsics.areEqual(this.bottomBarWhiteList, config.bottomBarWhiteList) && this.videoAreaEnable == config.videoAreaEnable;
        }

        public int hashCode() {
            int i = (((this.enable ? 1231 : 1237) * 31) + this.foldMaxLine) * 31;
            List<String> list = this.bottomBarWhiteList;
            return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.videoAreaEnable ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enable=");
            sb.append(this.enable);
            sb.append(", foldMaxLine=");
            sb.append(this.foldMaxLine);
            sb.append(", bottomBarWhiteList=");
            sb.append(this.bottomBarWhiteList);
            sb.append(", videoAreaEnable=");
            sb.append(this.videoAreaEnable);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<String> getBottomBarWhiteList() {
            return this.bottomBarWhiteList;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final int getFoldMaxLine() {
            return this.foldMaxLine;
        }

        public final boolean getVideoAreaEnable() {
            return this.videoAreaEnable;
        }

        public Config() {
            this(false, 2, CollectionsKt__CollectionsKt.emptyList(), false);
        }

        public Config(boolean z, int i, List<String> list, boolean z2) {
            this.enable = z;
            this.foldMaxLine = i;
            this.bottomBarWhiteList = list;
            this.videoAreaEnable = z2;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
