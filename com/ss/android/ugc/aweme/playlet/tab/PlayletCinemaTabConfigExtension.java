package com.ss.android.ugc.aweme.playlet.tab;

import X.C1B2H;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class PlayletCinemaTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile PlayletCinemaTabConfigExtension LIZ;

    public static PlayletCinemaTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (PlayletCinemaTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new PlayletCinemaTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1B2H> LIZ() {
        return C1B2H.class;
    }
}
