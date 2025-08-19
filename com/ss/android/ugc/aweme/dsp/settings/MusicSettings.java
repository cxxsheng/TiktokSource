package com.ss.android.ugc.aweme.dsp.settings;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.settings.IMusicSettings;

/* loaded from: classes15.dex */
public final class MusicSettings implements IMusicSettings {
    public static MusicSettings LIZJ() {
        return new MusicSettings();
    }

    @Override // com.ss.android.ugc.aweme.settings.IMusicSettings
    public final int LIZ() {
        return ((Number) MusicSearchResultShowDurationSettings.LIZ.getValue()).intValue();
    }

    public static IMusicSettings LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicSettings.class, false);
        if (serviceFromMap != null) {
            return (IMusicSettings) serviceFromMap;
        }
        return new MusicSettings();
    }
}
