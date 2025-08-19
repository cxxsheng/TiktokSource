package com.ss.android.ugc.aweme.playlet.tab;

import X.C1B2I;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class PlayletSingleFeedTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile PlayletSingleFeedTabConfigExtension LIZ;

    public static PlayletSingleFeedTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (PlayletSingleFeedTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new PlayletSingleFeedTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1B2I> LIZ() {
        return C1B2I.class;
    }
}
