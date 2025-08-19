package com.ss.android.ugc.aweme.familiar.feed.api;

import X.C1655700t4v;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes28.dex */
public interface IPIPService {
    String getPIPWindowEnterMethod(FragmentActivity fragmentActivity);

    boolean isEnteringPIPMode(FragmentActivity fragmentActivity);

    boolean isFeedPIPEnable();

    boolean isInPIPMode(Activity activity);

    boolean isPIPFeatEnable();

    Boolean isSlidesPausedFromPIP(FragmentActivity fragmentActivity);

    void obsStoryEvent(Activity activity, Observer<C1655700t4v> observer);

    void saveFeedPIPSwitch(boolean z);

    void setIsSlidesPausedFromPIP(FragmentActivity fragmentActivity, boolean z);

    Boolean shouldSkipMob(String str, FragmentActivity fragmentActivity);

    void tryPausePinchPiPPlay();

    void tryPausePinchSoundPlay();

    void unObsStoryEvent(Activity activity, Observer<C1655700t4v> observer);
}
