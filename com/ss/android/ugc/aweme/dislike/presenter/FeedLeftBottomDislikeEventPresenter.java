package com.ss.android.ugc.aweme.dislike.presenter;

import X.C1320800kMl;
import X.C942450aWW;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedLeftBottomDislikeEventPresenter extends FeedDislikeBasePresenter {
    public static final /* synthetic */ int x = 0;
    public final String v = "dislike_bottom_bar";
    public final int w = R.id.b54;

    @Override // com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter
    public final String LJJJJLL() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.dislike.presenter.FeedDislikeBasePresenter
    public final void LJJJJZ(Aweme aweme) {
        String aid;
        Long l;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!FeedDislikeHelperKt.LIZIZ(aweme)) {
            String str = this.h;
            if (str == null) {
                str = "";
            }
            String str2 = this.v;
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                l = awemeLJJIJLIJ2.authorUserId;
            } else {
                l = null;
            }
            C1320800kMl.LIZJ(str, str2, aid, String.valueOf(l), null, AFLambdaS380S0000000_22.get$arr$(149));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        int iLIZLLL = C942450aWW.LIZ.LIZLLL();
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1) {
                if (iLIZLLL != 2) {
                    return;
                }
            } else {
                getQuery().LJFF(new ACListenerS40S0100000_2(this, 1898));
                return;
            }
        }
        getQuery().LJFF(null);
        getQuery().LJIIJ(this.w).LJFF(new ACListenerS40S0100000_2(this, 1899));
    }
}
