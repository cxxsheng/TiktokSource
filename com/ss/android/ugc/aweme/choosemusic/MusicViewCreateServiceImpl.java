package com.ss.android.ugc.aweme.choosemusic;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.service.IMusicViewCreateService;
import com.ss.android.ugc.aweme.music.uipack.panel.VerticalMusicPanelNewStructureView;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;

/* loaded from: classes10.dex */
public final class MusicViewCreateServiceImpl implements IMusicViewCreateService {
    public static volatile MusicViewCreateServiceImpl LIZ;

    public static MusicViewCreateServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (MusicViewCreateServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicViewCreateServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicViewCreateService
    public final MusicTrimPanelView LIZ() {
        return new MusicTrimPanelView();
    }

    public static IMusicViewCreateService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicViewCreateService.class, false);
        if (serviceFromMap != null) {
            return (IMusicViewCreateService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicViewCreateService
    public final VerticalMusicPanelNewStructureView LIZIZ(MutableLiveData mutableLiveData, boolean z, boolean z2, boolean z3) {
        return new VerticalMusicPanelNewStructureView(mutableLiveData, z, z2, z3);
    }
}
