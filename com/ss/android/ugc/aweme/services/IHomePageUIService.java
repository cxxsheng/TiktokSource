package com.ss.android.ugc.aweme.services;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes42.dex */
public interface IHomePageUIService {
    void addRootFragment(FragmentActivity fragmentActivity);

    int getBottomTabDividerResId();

    int getCommonTitleBarRedId();

    int getGlobalCommentContainerId();

    int getTitleBarContainerResId();

    int getTitleShadowRedId();

    int getTopLeftEntranceResId();

    void hidePublishView(FragmentActivity fragmentActivity);

    void tryShowPublishView(FragmentActivity fragmentActivity);
}
