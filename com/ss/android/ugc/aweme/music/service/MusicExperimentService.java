package com.ss.android.ugc.aweme.music.service;

import X.C1336800kmZ;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailPageStyleOptimized;

/* loaded from: classes22.dex */
public final class MusicExperimentService implements IMusicExperimentService {
    public static volatile MusicExperimentService LIZ;

    public static MusicExperimentService LIZLLL() {
        if (LIZ == null) {
            synchronized (MusicExperimentService.class) {
                if (LIZ == null) {
                    LIZ = new MusicExperimentService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicExperimentService
    public final boolean LIZIZ() {
        return !MusicDetailPageStyleOptimized.LIZLLL();
    }

    public static IMusicExperimentService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicExperimentService.class, false);
        if (serviceFromMap != null) {
            return (IMusicExperimentService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicExperimentService
    public final boolean LIZ(Music music) {
        return C1336800kmZ.LJIIIIZZ();
    }
}
