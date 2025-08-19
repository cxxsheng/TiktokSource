package com.ss.android.ugc.aweme.rewarded_ad.api;

import X.C146D;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes16.dex */
public interface IRewardedAdFeedService {
    BaseAdFeedComponent getFeedAdRewardComponent(C146D c146d);

    BaseAdFeedComponent getFeedRewardComponent(C146D c146d);

    void onEnterWebPage(Activity activity, Bundle bundle);

    void onFeedFetchData(List<? extends Aweme> list);

    boolean shouldShowFeedAdReward(Aweme aweme);

    boolean shouldShowFeedAdRewardPendant(Aweme aweme);
}
