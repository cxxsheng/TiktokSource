package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C792910Uwo;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedPoiRatingInfoModule extends QUIModule {
    public final C792910Uwo a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiRatingInfoModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Uwo] */
    public FeedPoiRatingInfoModule() {
        super(-1, null);
        this.a = new FeedKtAsyncPresenter() { // from class: X.0Uwo
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJ() {
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) throws Resources.NotFoundException {
                VideoItemParams videoItemParams;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(view, "view");
                if (qModel == null) {
                    return;
                }
                String rateScore = null;
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
                    rateScore = aweme.getRateScore();
                }
                getQuery().LJIL(R.id.yxo, new ALambdaS70S1000000_19(rateScore, 39));
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.vew);
                String string = getQContext().appContext().getResources().getString(R.string.__res_0x7f116a85);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{rateScore}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                asyncQueryLJIIJ.LJJIII(str);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[ORIG_RETURN, RETURN] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r3 = 0
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r5
            if (r5 == 0) goto L4a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L4a
            java.lang.String r0 = r0.getRateScore()
        L13:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4c
            if (r5 == 0) goto L47
            java.lang.String r2 = r5.getEventType()
        L1f:
            java.lang.String r0 = "poi_rate_list"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            r1 = 0
            if (r0 != 0) goto L46
            java.lang.String r0 = "homestay_reservation_detail"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 != 0) goto L46
            java.lang.String r0 = "poi_page"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L4c
            if (r5 == 0) goto L3e
            java.lang.String r3 = r5.LJJIIZ()
        L3e:
            java.lang.String r0 = "rate"
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto L4c
        L46:
            return r1
        L47:
            r2 = r3
            goto L1f
        L49:
            r5 = r3
        L4a:
            r0 = r3
            goto L13
        L4c:
            r0 = 8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiRatingInfoModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            View view = ((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d0892);
            Intrinsics.checkNotNull(view);
            return view;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.p.fee248", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0892, new FrameLayout(context), false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }
}
