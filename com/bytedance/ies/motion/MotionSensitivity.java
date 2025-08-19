package com.bytedance.ies.motion;

import X.C1HQZ;

/* loaded from: classes48.dex */
public enum MotionSensitivity {
    MOST_DIFFICULT("most_difficult"),
    MEDIUM("medium"),
    EASY_30("easy_30"),
    EASY_20("easy_20"),
    EASY_10("easy_10"),
    MOST_EASY("most_easy");

    public static final C1HQZ Companion = new Object() { // from class: X.1HQZ
    };
    public final String key;

    public final String getKey() {
        return this.key;
    }

    MotionSensitivity(String str) {
        this.key = str;
    }
}
