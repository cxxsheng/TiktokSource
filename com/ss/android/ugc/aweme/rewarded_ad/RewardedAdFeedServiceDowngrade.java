package com.ss.android.ugc.aweme.rewarded_ad;

import X.C146D;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RewardedAdFeedServiceDowngrade implements IRewardedAdFeedService {
    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public void onFeedFetchData(List<? extends Aweme> list) {
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public BaseAdFeedComponent getFeedAdRewardComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public BaseAdFeedComponent getFeedRewardComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public boolean shouldShowFeedAdReward(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public boolean shouldShowFeedAdRewardPendant(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public void onEnterWebPage(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }
}
