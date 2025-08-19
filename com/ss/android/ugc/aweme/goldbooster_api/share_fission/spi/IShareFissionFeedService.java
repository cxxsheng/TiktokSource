package com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;

/* loaded from: classes22.dex */
public interface IShareFissionFeedService {
    boolean isFeedShareDecoupleOptEnable();

    boolean isInShareFissionFeedPage(Activity activity, String str);

    boolean isMatchShareFissionRule();

    boolean isShareFissionInnerFeedSchema(String str);

    void mobReflowDialogClose(String str);

    void mobReflowDialogOpen(String str);

    void mobReflowDialogShow(String str);

    void mobRightShareButtonClick();

    void mobSharePanelShow(Activity activity);

    QLiveData<ShareRightButtonData> provideShareRightButtonLiveData(Activity activity);

    Animator provideShareRightIconSwitchAnimator(View view, View view2);

    void reflowDone(String str, String str2, String str3, Integer num, String str4);

    void shareVideo(Activity activity, String str);

    void tryReflowDone(String str);
}
