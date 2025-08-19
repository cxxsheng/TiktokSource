package com.bytedance.android.uicomponent;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes46.dex */
public final class FlavorUtils {
    public static final Companion Companion = new Companion();
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    public static final class Companion {
        public final boolean isDouyin() {
            return FlavorUtils.LIZ;
        }

        public final boolean isDouyinOnly() {
            return FlavorUtils.LIZLLL;
        }

        public final boolean isDylite() {
            return FlavorUtils.LIZJ;
        }

        public final boolean isHuoshan() {
            return FlavorUtils.LIZIZ;
        }
    }

    static {
        boolean z;
        boolean z2 = LiveFlavorUtils.isDouyin;
        LIZ = z2;
        LIZIZ = LiveFlavorUtils.isHuoshan;
        boolean z3 = LiveFlavorUtils.isDylite;
        LIZJ = z3;
        if (z2 && !z3) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
    }
}
