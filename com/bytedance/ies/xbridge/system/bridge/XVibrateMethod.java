package com.bytedance.ies.xbridge.system.bridge;

import X.AbstractC1500350p2M;
import X.C1500370p2O;

/* loaded from: classes26.dex */
public final class XVibrateMethod extends AbstractC1500350p2M {
    public final String c = "XVibrateMethod";

    public enum VibrationStyle {
        LIGHT(50),
        MEDIUM(125),
        HEAVY(255),
        UNKNOWN(0);

        public static final C1500370p2O Companion = new Object() { // from class: X.0p2O
        };
        public final int amplitude;

        public final int getAmplitude() {
            return this.amplitude;
        }

        VibrationStyle(int i) {
            this.amplitude = i;
        }
    }
}
