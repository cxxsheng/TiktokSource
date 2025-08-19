package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C16DV;
import X.C21577819Px;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.SpuAnchorReviewStatus;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedBottomPoiTradeGoodsAnchorReviewModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomPoiTradeGoodsAnchorReviewModule";
    }

    public FeedBottomPoiTradeGoodsAnchorReviewModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0Vz6
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                String message;
                PoiBizStruct poiBizStruct;
                SpuAnchorReviewStatus anchorReviewStatus;
                Intrinsics.checkNotNullParameter(view, "view");
                if (LJJIJLIJ() == null) {
                    return;
                }
                super.LJJJIL(view, qModel);
                getQuery().LJIL(R.id.kj8, AFLambdaS377S0000000_19.get$arr$(335));
                getQuery().LJIIJ(R.id.z0k).LJJIJLIJ(8);
                C16DV c16dv = C16DV.LIZ;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                Intrinsics.checkNotNull(awemeLJJIJLIJ);
                c16dv.getClass();
                if (C16DV.LIZJ(awemeLJJIJLIJ)) {
                    AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 == null || (poiBizStruct = awemeLJJIJLIJ2.getPoiBizStruct()) == null || (anchorReviewStatus = poiBizStruct.getAnchorReviewStatus()) == null || (message = anchorReviewStatus.getMessage()) == null) {
                        message = "";
                    }
                    asyncQueryLJIIJ.LJJIII(message);
                }
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV.LIZ.getClass();
        if (C16DV.LIZJ(aweme) && Intrinsics.areEqual(eventType, "personal_homepage")) {
            return 0;
        }
        return 8;
    }
}
