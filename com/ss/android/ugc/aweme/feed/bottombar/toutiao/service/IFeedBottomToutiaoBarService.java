package com.ss.android.ugc.aweme.feed.bottombar.toutiao.service;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;

/* loaded from: classes40.dex */
public interface IFeedBottomToutiaoBarService {
    void onBarClick(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);

    void onBarShow(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo);
}
