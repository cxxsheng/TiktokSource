package com.ss.android.ugc.aweme.feed.service;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.List;

/* loaded from: classes20.dex */
public interface IDetailFeedRouterService {
    void openDetailFeedRouter(Context context, ISimPlayer iSimPlayer, List<? extends Aweme> list, VideoViewLocationForCommonFeed videoViewLocationForCommonFeed, Bundle bundle);
}
