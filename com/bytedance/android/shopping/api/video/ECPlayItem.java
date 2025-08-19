package com.bytedance.android.shopping.api.video;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECPlayItem {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final CodecType LIZLLL;
    public final List<String> LJ;
    public final long LJFF;
    public final int LJI;
    public final String LJII;
    public final int LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Long.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII, Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECPlayItem) {
            return CheckNpe.checkEqual(((ECPlayItem) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECPlayItem:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public ECPlayItem(String videoKey, String key, int i, CodecType codecType, List<String> urls, long j, int i2, String gearName, int i3) {
        Intrinsics.checkNotNullParameter(videoKey, "videoKey");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(codecType, "codecType");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(gearName, "gearName");
        this.LIZ = videoKey;
        this.LIZIZ = key;
        this.LIZJ = i;
        this.LIZLLL = codecType;
        this.LJ = urls;
        this.LJFF = j;
        this.LJI = i2;
        this.LJII = gearName;
        this.LJIIIIZZ = i3;
    }
}
