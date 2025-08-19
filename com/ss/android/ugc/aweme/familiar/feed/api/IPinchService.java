package com.ss.android.ugc.aweme.familiar.feed.api;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes28.dex */
public interface IPinchService {
    boolean canPinchSlideAndMoveToNext();

    boolean isAnyViewInStableView();

    boolean isPhotoPinchViewEnable(Aweme aweme);

    boolean isPinchDependentPage(FragmentActivity fragmentActivity);

    boolean isPinchingOrStableView(FragmentActivity fragmentActivity, String str);

    void setPinchStartTime(long j);
}
