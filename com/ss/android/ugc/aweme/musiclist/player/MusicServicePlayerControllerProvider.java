package com.ss.android.ugc.aweme.musiclist.player;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.player.def.DefaultMusicPlayerController;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController;

/* loaded from: classes42.dex */
public final class MusicServicePlayerControllerProvider implements IMusicListPlayerControllerProvider {
    public static MusicServicePlayerControllerProvider LJ() {
        return new MusicServicePlayerControllerProvider();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider
    public final DefaultMusicPlayerController LIZ() {
        return new DefaultMusicPlayerController();
    }

    public static IMusicListPlayerControllerProvider LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicListPlayerControllerProvider.class, false);
        if (serviceFromMap != null) {
            return (IMusicListPlayerControllerProvider) serviceFromMap;
        }
        return new MusicServicePlayerControllerProvider();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider
    public final MusicPlayerServiceController LIZJ(boolean z, boolean z2) {
        return new MusicPlayerServiceController(false, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider
    public final MusicPlayerServiceController LIZIZ(boolean z, boolean z2, boolean z3) {
        return new MusicPlayerServiceController(z, z2, z3);
    }
}
