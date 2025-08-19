package com.ss.android.ugc.aweme.video.simkit.picker;

import X.C13MU;
import com.ss.android.ugc.aweme.video.volume.IAudioLiveLoudness;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* loaded from: classes16.dex */
public final class AudioLiveLoudnessHelperDefaultImpl implements AudioLiveLoudnessHelper, IAudioLiveLoudness {
    public static volatile AudioLiveLoudnessHelperDefaultImpl LIZIZ;
    public final C13MU LIZ = PlayerSettingCenter.getAudioLoudnessFilterConfig();

    public static AudioLiveLoudnessHelperDefaultImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (AudioLiveLoudnessHelperDefaultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AudioLiveLoudnessHelperDefaultImpl();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0170  */
    @Override // com.ss.android.ugc.aweme.video.volume.IAudioLiveLoudness
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void calculateLoudness(X.C13MT r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simkit.picker.AudioLiveLoudnessHelperDefaultImpl.calculateLoudness(X.13MT):void");
    }
}
