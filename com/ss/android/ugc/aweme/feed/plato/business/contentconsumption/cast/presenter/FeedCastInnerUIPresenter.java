package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.presenter;

import X.C094F;
import X.C094H;
import X.C1025120cfr;
import X.C1178904ca;
import X.C1671140tTp;
import X.C20848816bT;
import X.C2264901De9;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedCastInnerUIPresenter extends QPresenter {
    public final View a;
    public C1025120cfr b;
    public C094H c;
    public C094F d;
    public VideoItemParams e;
    public View f;

    public FeedCastInnerUIPresenter(View containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.a = containerView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        VideoItemParams videoItemParams;
        C20848816bT c20848816bTLIZJ;
        ViewGroup viewGroup;
        Aweme aweme = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.e = videoItemParams;
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                this.b = c1025120cfr;
                ICastInnerService.Companion companion = ICastInnerService.LIZ;
                this.c = companion.getInstance().LJIIIIZZ();
                this.d = ICastService.LIZ.getInstance().getViewModel();
                C1025120cfr c1025120cfr2 = this.b;
                if (c1025120cfr2 == null) {
                    return;
                }
                VideoItemParams videoItemParams2 = this.e;
                if (videoItemParams2 != null) {
                    aweme = videoItemParams2.getAweme();
                }
                C2264901De9 c2264901De9LIZ = C1671140tTp.LIZ(aweme, new ALambdaS932S0100000_48(this, 109));
                if (this.f == null) {
                    View viewLJIIIZ = companion.getInstance().LJIIIZ(c2264901De9LIZ);
                    this.f = viewLJIIIZ;
                    if (viewLJIIIZ != null) {
                        View view = this.a;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        View view2 = getView();
                        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                            viewGroup.addView(viewLJIIIZ);
                        }
                    }
                } else {
                    companion.getInstance().LJFF(c2264901De9LIZ, this.f);
                }
                C094H c094h = this.c;
                if (c094h != null && (c20848816bTLIZJ = c094h.LIZJ()) != null) {
                    c20848816bTLIZJ.observe(c1025120cfr2, new C1178904ca(new ALambdaS888S0100000_4(this, 219)));
                }
            }
        }
    }
}
