package com.bytedance.android.shopping.api.mall.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class ECMallFeedImagePrefetchConfig {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECMallFeedImagePrefetchConfig) {
            return CheckNpe.checkEqual(((ECMallFeedImagePrefetchConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECMallFeedImagePrefetchConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public ECMallFeedImagePrefetchConfig(boolean z, int i, boolean z2, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
