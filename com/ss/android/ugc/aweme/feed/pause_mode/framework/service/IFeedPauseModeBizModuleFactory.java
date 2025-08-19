package com.ss.android.ugc.aweme.feed.pause_mode.framework.service;

import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt;

/* loaded from: classes12.dex */
public interface IFeedPauseModeBizModuleFactory extends IFeedExt {
    boolean LJJII(FeedParam feedParam);

    IFeedPauseModeBizModule createModule();
}
