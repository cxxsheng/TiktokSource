package com.larus.business.markdown.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BlockQuoteConfig {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlockQuoteConfig)) {
            return false;
        }
        BlockQuoteConfig blockQuoteConfig = (BlockQuoteConfig) obj;
        return Intrinsics.areEqual(this.LIZ, blockQuoteConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, blockQuoteConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, blockQuoteConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, blockQuoteConfig.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockQuoteConfig(blockQuoteWidth=");
        sb.append(this.LIZ);
        sb.append(", blockQuoteColor=");
        sb.append(this.LIZIZ);
        sb.append(", lineCornerRadius=");
        sb.append(this.LIZJ);
        sb.append(", blockMargin=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BlockQuoteConfig() {
        this(null, null, null, null);
    }

    public BlockQuoteConfig(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
