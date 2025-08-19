package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.service;

import com.ss.android.ugc.aweme.feed.feedplayerctrl.IFeedPlayerCtrlService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;

/* loaded from: classes12.dex */
public final class FeedPlayerCtrlServiceImpl implements IFeedPlayerCtrlService {
    public static volatile FeedPlayerCtrlServiceImpl LIZIZ;

    public static FeedPlayerCtrlServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FeedPlayerCtrlServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedPlayerCtrlServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.feedplayerctrl.IFeedPlayerCtrlService
    public final boolean LIZ(Aweme aweme, String str) {
        return FeedVideoPlayerCtrlModeManager.LJ(aweme, str);
    }
}
