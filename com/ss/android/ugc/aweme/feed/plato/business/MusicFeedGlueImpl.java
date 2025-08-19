package com.ss.android.ugc.aweme.feed.plato.business;

import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.IMusicFeedGlueApi;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.music.FeedMusicCollectModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes12.dex */
public final class MusicFeedGlueImpl implements IMusicFeedGlueApi {
    public static volatile MusicFeedGlueImpl LIZ;

    public static MusicFeedGlueImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicFeedGlueImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicFeedGlueImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IMusicFeedGlueApi
    public final QUIModule LIZ() {
        return (QUIModule) NunkiKt.LJ(new FeedMusicCollectModule(), "FeedMusicCollectModule");
    }
}
