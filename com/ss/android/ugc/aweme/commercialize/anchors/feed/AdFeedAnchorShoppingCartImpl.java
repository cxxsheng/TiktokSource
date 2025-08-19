package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import X.C19818112Zc;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFeedAnchorShoppingCartImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorShoppingCartImpl c;

    public static AdFeedAnchorShoppingCartImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorShoppingCartImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorShoppingCartImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10026;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor
    public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        super.LIZLLL(anchorView, videoItemParams, anchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        Integer numValueOf5 = null;
        if (awemeRawAdLIZIZ != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getRit());
        } else {
            numValueOf = null;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "shopping_click", null);
        c19818112ZcLJ.LIZJ(numValueOf, "ad_rit");
        if (awemeRawAdLIZIZ != null) {
            numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ.getSystemOrigin());
        } else {
            numValueOf2 = null;
        }
        c19818112ZcLJ.LIZJ(numValueOf2, "system_origin");
        if (awemeRawAdLIZIZ != null) {
            numValueOf3 = Integer.valueOf(awemeRawAdLIZIZ.pricingType);
        } else {
            numValueOf3 = null;
        }
        c19818112ZcLJ.LIZJ(numValueOf3, "pricing_type");
        c19818112ZcLJ.LIZJ("dou_ad", "business_type");
        c19818112ZcLJ.LJIIIZ();
        C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "click_cart", null);
        c19818112ZcLJ2.LIZJ(numValueOf, "ad_rit");
        if (awemeRawAdLIZIZ != null) {
            numValueOf4 = Integer.valueOf(awemeRawAdLIZIZ.getSystemOrigin());
        } else {
            numValueOf4 = null;
        }
        c19818112ZcLJ2.LIZJ(numValueOf4, "system_origin");
        if (awemeRawAdLIZIZ != null) {
            numValueOf5 = Integer.valueOf(awemeRawAdLIZIZ.pricingType);
        }
        c19818112ZcLJ2.LIZJ(numValueOf5, "pricing_type");
        c19818112ZcLJ2.LIZJ("dou_ad", "business_type");
        c19818112ZcLJ2.LJIIIZ();
    }
}
