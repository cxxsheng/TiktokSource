package com.ss.android.ugc.aweme.bridge;

import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;

/* loaded from: classes40.dex */
public interface IMusicDependService {
    AVMusicWaveBean LIZ(float[] fArr, int i);

    AVMusicWaveBean LIZIZ(int i, String str);

    int getAudioFileInfo(String str, int[] iArr);
}
