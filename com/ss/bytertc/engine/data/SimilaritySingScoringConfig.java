package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public class SimilaritySingScoringConfig {
    public int calculateIntervalMs;
    public SimilaritySingScoringMode mode;
    public RemoteStreamKey refStream;

    public SimilaritySingScoringConfig() {
        this.mode = SimilaritySingScoringMode.SING_SCORING_MODE_SPECTRAL_SIMILARITY;
        this.calculateIntervalMs = 10000;
    }

    public SimilaritySingScoringConfig(int i, SimilaritySingScoringMode similaritySingScoringMode, RemoteStreamKey remoteStreamKey) {
        this.calculateIntervalMs = i;
        this.mode = similaritySingScoringMode;
        this.refStream = remoteStreamKey;
    }
}
