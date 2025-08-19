package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C20274514Eq;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.preload.LyricPreloadManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MusicCardHelper implements IMusicCardHelper {
    public static volatile MusicCardHelper LIZ;

    public static MusicCardHelper LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicCardHelper.class) {
                if (LIZ == null) {
                    LIZ = new MusicCardHelper();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.music.card.IMusicCardHelper
    public final void LIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LyricPreloadManager.LJ.getValue().LIZJ(new C20274514Eq(aid));
    }
}
