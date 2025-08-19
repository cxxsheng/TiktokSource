package com.bytedance.ies.motion;

import X.C1HQY;

/* loaded from: classes48.dex */
public enum MotionAlgorithm {
    Acceleration("acceleration"),
    UTurn("uturn");

    public static final C1HQY Companion = new Object() { // from class: X.1HQY
    };
    public final String key;

    public final String getKey() {
        return this.key;
    }

    MotionAlgorithm(String str) {
        this.key = str;
    }
}
