package com.ss.android.ugc.aweme.interest.alien;

import X.C2266311DgQ;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.IAwemeStatusParamsInjector;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class InterestCardAwemeStatsInjector implements IAwemeStatusParamsInjector {
    public static volatile InterestCardAwemeStatsInjector LIZ;

    public static InterestCardAwemeStatsInjector LIZIZ() {
        if (LIZ == null) {
            synchronized (InterestCardAwemeStatsInjector.class) {
                if (LIZ == null) {
                    LIZ = new InterestCardAwemeStatsInjector();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.IAwemeStatusParamsInjector
    public final void LIZ(C2266311DgQ params) {
        Aweme awemeById;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params.LJJJJI, BusinessIdModel.INTEREST_RECOMMEND.getBusinessId()) && (awemeById = AwemeService.LJIJI().getAwemeById(params.LIZ)) != null && (feedEventCardInfo = awemeById.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.transInfo) != null) {
            params.LJJJJL = str;
        }
    }
}
