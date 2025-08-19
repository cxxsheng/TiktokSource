package com.ss.android.ugc.aweme.rewarded_ad;

import X.C0UTM;
import X.C1223610hq0;
import X.C146D;
import X.C19AC;
import X.C19AE;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.rewarded_ad.ab.FeedAdRewardConfigAb;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardComponent;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RewardedAdFeedServiceDylite implements IRewardedAdFeedService {
    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public BaseAdFeedComponent getFeedRewardComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedRewardComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public boolean shouldShowFeedAdReward(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C19AE.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public BaseAdFeedComponent getFeedAdRewardComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        FeedAdRewardComponent feedAdRewardComponent = new FeedAdRewardComponent(provider);
        ((ArrayList) FeedAdRewardComponent.I).add(new WeakReference(feedAdRewardComponent));
        return feedAdRewardComponent;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public boolean shouldShowFeedAdRewardPendant(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        InspireInfo inspireInfo;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!shouldShowFeedAdReward(aweme) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (inspireInfo = awemeRawAdLIZIZ.getInspireInfo()) == null || !inspireInfo.isNativePendantStyle()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public void onFeedFetchData(List<? extends Aweme> list) {
        Activity topActivity;
        String templateUrl;
        InspireInfo inspireInfo;
        InspireInfo inspireInfo2;
        InspireInfo inspireInfo3;
        if (((C0UTM) FeedAdRewardConfigAb.LIZIZ.getValue()).LIZ() == 1 && (topActivity = ActivityStack.getTopActivity()) != null && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) obj);
                if (awemeRawAdLIZIZ != null && (inspireInfo3 = awemeRawAdLIZIZ.getInspireInfo()) != null && inspireInfo3.isLynxPendantStyle()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFeedFetchData: preload lynx pendant ");
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                String templateUrl2 = null;
                if (awemeRawAdLIZIZ2 != null && (inspireInfo2 = awemeRawAdLIZIZ2.getInspireInfo()) != null) {
                    templateUrl = inspireInfo2.getTemplateUrl();
                } else {
                    templateUrl = null;
                }
                sb.append(templateUrl);
                StringBuilderCache.release(sb);
                int i = FeedAdRewardLynxPendant.j;
                FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(topActivity, R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
                if (feedAdRewardLynxPendantLIZ != null) {
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ3 != null && (inspireInfo = awemeRawAdLIZIZ3.getInspireInfo()) != null) {
                        templateUrl2 = inspireInfo.getTemplateUrl();
                    }
                    feedAdRewardLynxPendantLIZ.LIZ(templateUrl2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService
    public void onEnterWebPage(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C19AC.LIZ(activity, bundle);
    }
}
