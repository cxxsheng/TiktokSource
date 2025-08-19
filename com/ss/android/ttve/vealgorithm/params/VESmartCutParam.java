package com.ss.android.ttve.vealgorithm.params;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class VESmartCutParam extends VEAlgorithmParam {
    public VESmartCutParamAudioBeats audioBeatParam;
    public int frameCountPerStep;
    public ArrayList<String> paths;
    public int stepDurationMs;
    public int threadNum;
    public int threadNumOfSW;

    public VESmartCutParam() {
        this.threadNum = 1;
        this.stepDurationMs = 1000;
        this.frameCountPerStep = 2;
        this.type = VEAlgorithmType.VEAlgorithmTypeSmartCut;
        this.threadNum = 1;
        this.stepDurationMs = 1000;
        this.frameCountPerStep = 2;
        this.audioBeatParam = new VESmartCutParamAudioBeats();
    }

    public class VESmartCutParamAudioBeats {
        public String downBeatsPath;
        public float duration_ms;
        public String manMadePath;
        public String noStrengthBeatsPath;
        public String onlineBeatsPath;
        public float start_time_ms;
        public String veBeatsPath;
        public float crop_rate = 0.6f;
        public int mode = VESmartCutBeatMode.VESmartCutModeSelective.value;
        public int type = VESmartCutBeatType.VESmartCutBeatTypeDownBeats.value;

        public VESmartCutParamAudioBeats() {
        }
    }

    public enum VESmartCutBeatMode {
        VESmartCutModeSequential(1),
        VESmartCutModeSelective(2);

        public int value;

        VESmartCutBeatMode(int i) {
            this.value = i;
        }
    }

    public enum VESmartCutBeatType {
        VESmartCutBeatTypeDownBeats(1),
        VESmartCutBeatTypeVeBeats(2),
        VESmartCutBeatTypeManMade(3);

        public int value;

        VESmartCutBeatType(int i) {
            this.value = i;
        }
    }
}
