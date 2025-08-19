package com.ss.android.vesdk;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public final class VERuntimeConfig {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static int LJ = HwEncFallBackMode.HW_ENC_FALLBACK_NONE.getValue();
    public static final Map<String, Long> LJFF = new HashMap();

    public enum HwEncFallBackMode {
        HW_ENC_FALLBACK_NONE(0),
        VIDEO_ENC_INIT_FALLBACK(1),
        AUDIO_ENC_INIT_FALLBACK(2),
        VIDEO_ENC_ENCODING_FALLBACK(3),
        AUDIO_ENC_ENCODING_FALLBACK(4);

        public int mValue;

        public int getValue() {
            return this.mValue;
        }

        HwEncFallBackMode(int i) {
            this.mValue = i;
        }
    }
}
