package com.ss.android.ugc.aweme.musiclist;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class MusicListContext implements IMusicListContext {
    public static MusicListContext LIZLLL() {
        return new MusicListContext();
    }

    public static IMusicListContext LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicListContext.class, false);
        if (serviceFromMap != null) {
            return (IMusicListContext) serviceFromMap;
        }
        return new MusicListContext();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListContext
    public final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "music_tab_content_optimization", 31744, 0) == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListContext
    public final boolean LIZIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "music_tab_content_optimization", 31744, 0);
        if (intValue == 2 || intValue == 0) {
            return true;
        }
        return false;
    }
}
