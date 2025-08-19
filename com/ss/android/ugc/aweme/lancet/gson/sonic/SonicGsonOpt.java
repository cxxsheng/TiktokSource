package com.ss.android.ugc.aweme.lancet.gson.sonic;

/* loaded from: classes21.dex */
public final class SonicGsonOpt {
    public static final Companion Companion = new Companion();
    public static boolean isSonicSwitch;

    public static final class Companion {
        public final boolean getSonicEnable() {
            return SonicGsonOpt.isSonicSwitch;
        }

        public final void setSonicEnable(boolean z) {
            SonicGsonOpt.isSonicSwitch = z;
        }
    }
}
