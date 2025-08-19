package com.ss.android.ugc.aweme.profile;

import android.app.Activity;

/* loaded from: classes.dex */
public interface IHubbleProfileOpt {
    boolean checkBackFromSecondPage();

    boolean checkFromHubbleLikeActivity(Activity activity);

    boolean enableShowHubbleNewProfilePage();

    boolean enableShowPostAreaInMyOpt();

    void resetSecondPageSign();
}
