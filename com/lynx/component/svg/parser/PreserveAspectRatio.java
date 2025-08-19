package com.lynx.component.svg.parser;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public final class PreserveAspectRatio {
    public static final PreserveAspectRatio LIZJ = new PreserveAspectRatio(Alignment.none, null);
    public static final PreserveAspectRatio LIZLLL = new PreserveAspectRatio(Alignment.xMidYMid, Scale.meet);
    public final Alignment LIZ;
    public final Scale LIZIZ;

    public enum Alignment {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    public enum Scale {
        meet,
        slice
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PreserveAspectRatio.class != obj.getClass()) {
            return false;
        }
        PreserveAspectRatio preserveAspectRatio = (PreserveAspectRatio) obj;
        if (this.LIZ == preserveAspectRatio.LIZ && this.LIZIZ == preserveAspectRatio.LIZIZ) {
            return true;
        }
        return false;
    }

    public PreserveAspectRatio(Alignment alignment, Scale scale) {
        this.LIZ = alignment;
        this.LIZIZ = scale;
    }
}
