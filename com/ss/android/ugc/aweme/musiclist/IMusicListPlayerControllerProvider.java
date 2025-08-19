package com.ss.android.ugc.aweme.musiclist;

import com.ss.android.ugc.aweme.musiclist.player.def.DefaultMusicPlayerController;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController;

/* loaded from: classes42.dex */
public interface IMusicListPlayerControllerProvider {
    DefaultMusicPlayerController LIZ();

    MusicPlayerServiceController LIZIZ(boolean z, boolean z2, boolean z3);

    MusicPlayerServiceController LIZJ(boolean z, boolean z2);

    public static final class DefaultImpls {
        public static /* synthetic */ IMusicListPlayerController createMusicServiceImpl$default(IMusicListPlayerControllerProvider iMusicListPlayerControllerProvider, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                if ((i & 2) != 0) {
                    z2 = true;
                }
                return iMusicListPlayerControllerProvider.LIZJ(z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMusicServiceImpl");
        }
    }
}
