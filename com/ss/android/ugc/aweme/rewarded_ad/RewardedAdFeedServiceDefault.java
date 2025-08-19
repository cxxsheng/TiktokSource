package com.ss.android.ugc.aweme.rewarded_ad;

import X.C146D;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RewardedAdFeedServiceDefault implements IRewardedAdFeedService {
    public static volatile RewardedAdFeedServiceDefault LIZ;

    public static RewardedAdFeedServiceDefault LIZIZ() {
        if (LIZ == null) {
            synchronized (RewardedAdFeedServiceDefault.class) {
                if (LIZ == null) {
                    LIZ = new RewardedAdFeedServiceDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public final void onFeedFetchData(List<? extends Aweme> list) {
    }

    public static IRewardedAdFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRewardedAdFeedService.class, false);
        if (serviceFromMap != null) {
            return (IRewardedAdFeedService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public final BaseAdFeedComponent getFeedAdRewardComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public final BaseAdFeedComponent getFeedRewardComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public final boolean shouldShowFeedAdReward(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public final boolean shouldShowFeedAdRewardPendant(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public final void onEnterWebPage(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }
}
