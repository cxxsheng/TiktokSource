package com.ss.android.ugc.aweme.closefriends.audio.wave.ui;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AudioWaveViewConfig {
    public final AudioWaveConfig LIZ;
    public final AudioWaveIndicatorConfig LIZIZ;
    public int[] LIZJ;
    public final Integer LIZLLL;

    public AudioWaveViewConfig(AudioWaveConfig waveConfig, AudioWaveIndicatorConfig audioWaveIndicatorConfig, int[] padding, Integer num) {
        Intrinsics.checkNotNullParameter(waveConfig, "waveConfig");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.LIZ = waveConfig;
        this.LIZIZ = audioWaveIndicatorConfig;
        this.LIZJ = padding;
        this.LIZLLL = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AudioWaveViewConfig(AudioWaveConfig audioWaveConfig, AudioWaveIndicatorConfig audioWaveIndicatorConfig, int[] iArr, int i) {
        audioWaveIndicatorConfig = (i & 2) != 0 ? null : audioWaveIndicatorConfig;
        if ((i & 4) != 0) {
            iArr = new int[4];
            int i2 = 0;
            do {
                iArr[i2] = 0;
                i2++;
            } while (i2 < 4);
        }
        this(audioWaveConfig, audioWaveIndicatorConfig, iArr, (Integer) null);
    }
}
