package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum SimilaritySingScoringMode {
    SING_SCORING_MODE_SPECTRAL_SIMILARITY(0);

    public int value;

    public int value() {
        return this.value;
    }

    public static SimilaritySingScoringMode fromId(int i) {
        for (SimilaritySingScoringMode similaritySingScoringMode : values()) {
            if (similaritySingScoringMode.value == i) {
                return similaritySingScoringMode;
            }
        }
        return null;
    }

    SimilaritySingScoringMode(int i) {
        this.value = i;
    }
}
