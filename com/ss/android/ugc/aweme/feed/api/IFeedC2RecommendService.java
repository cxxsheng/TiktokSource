package com.ss.android.ugc.aweme.feed.api;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes42.dex */
public interface IFeedC2RecommendService {
    void c2EnterVideoDetail(FragmentActivity fragmentActivity, Aweme aweme, View view, Long l);

    boolean c2PreloadContainer();

    boolean c2RecommendLiveIsDetailPageExp();

    Class<?> getC2HomePageControllerDoubleRadioBoxComponent();

    float getDoubleColumnPreloadDelayTime();

    Fragment getFragmentCommonImpl();

    int getInnerSlierDownGuide();

    boolean isPinchEntranceShowMobed();

    boolean isPinchingQuitC2Feed();

    boolean isPinchingToC2Feed();

    boolean pinchToC2FeedEnable();

    boolean pullRefreshVibration();

    void setIsPinchingQuitC2Feed(boolean z);

    void setIsPinchingToC2Feed(boolean z);

    void setPinchEntranceShowMobed(boolean z);

    boolean showBottomEntrance();

    boolean showEntrance();

    boolean showEntranceExceptBottom();

    void switchToC2(boolean z);
}
