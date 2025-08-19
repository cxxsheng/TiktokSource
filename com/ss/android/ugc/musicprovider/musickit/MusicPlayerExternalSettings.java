package com.ss.android.ugc.musicprovider.musickit;

import com.ss.android.ugc.aweme.music.expect.IMusicPlayerExternalSettings;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;

/* loaded from: classes36.dex */
public final class MusicPlayerExternalSettings implements IMusicPlayerExternalSettings {
    public static volatile MusicPlayerExternalSettings LIZ;

    public static MusicPlayerExternalSettings LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicPlayerExternalSettings.class) {
                if (LIZ == null) {
                    LIZ = new MusicPlayerExternalSettings();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicPlayerExternalSettings
    public final float LIZ() {
        return SimPlayerConfigCenter.instance().LIZ().getVolLoudUnity();
    }
}
