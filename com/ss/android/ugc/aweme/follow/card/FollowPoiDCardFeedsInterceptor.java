package com.ss.android.ugc.aweme.follow.card;

import X.C1007460cDN;
import X.C1011360cJf;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.DCardAsyncInsertIntent;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.ugc.aweme.PoiDcardStruct;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FollowPoiDCardFeedsInterceptor extends C1007460cDN {
    public static FollowPoiDCardFeedsInterceptor LIZIZ() {
        return new FollowPoiDCardFeedsInterceptor();
    }

    @Override // X.C1007460cDN, com.ss.android.ugc.aweme.poi.service.IPoiDCardFeedsInterceptor
    public final boolean LIZ(int i, Aweme dcardAweme, InterfaceC1659530tB6 interfaceC1659530tB6, String eventType) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(dcardAweme, "dcardAweme");
        if (Intrinsics.areEqual(eventType, "homepage_follow")) {
            PoiDcardStruct poiDcardStruct = dcardAweme.poiDcardStruct;
            if (poiDcardStruct != null) {
                str = poiDcardStruct.scene;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "FeedConcern_LifeGoodsSpu")) {
                if (interfaceC1659530tB6 instanceof InterfaceC1659530tB6) {
                    IFeedDataContext iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
                    if (iFeedDataContextFeedDataContext.getAwemePosition(dcardAweme.getAid()) >= 0 && iFeedDataContextFeedDataContext.getItemCount() <= 1) {
                        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                        C1011360cJf c1011360cJf = new C1011360cJf();
                        c1011360cJf.LIZ = "follow_feeds_bad_case_fix";
                        c1011360cJf.LIZJ = "has fallback: false";
                        c1011360cJf.LIZLLL = Integer.valueOf(dcardAweme.getAwemeType());
                        iPoiDCardServiceLJIJ.LJI(c1011360cJf);
                    } else {
                        interfaceC1659530tB6.feedDataContext().LJIIJ(dcardAweme.getAid(), "none");
                        DCardServiceImpl.LJIJ().LJFF(new DCardAsyncInsertIntent(eventType, dcardAweme, i, (Aweme) null, DCardAsyncInsertIntent.FallbackPolicy.INSERT_FALLBACK_IMMEDIATELY, AFLambdaS381S0000000_23.get$arr$(214)));
                        return true;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }
}
