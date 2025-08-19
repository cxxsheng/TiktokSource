package com.ss.android.ugc.aweme.ad.feed.bottombar.presenter;

import X.C1025120cfr;
import X.C1566330qkm;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C951700alR;
import Y.AObjectS144S0100000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.AdActivityInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeedBottomActivityBarPresenter extends FeedKtAsyncPresenter {
    public AdActivityInfo q;
    public C1673740tY1 r;
    public C951700alR s;

    /* renamed from: t, reason: collision with root package name */
    public C1025120cfr f8473t;
    public final FeedBottomActivityBarPresenter$bottomBarShowEvent$1 u = new Observer() { // from class: com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomActivityBarPresenter$bottomBarShowEvent$1
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            FeedBottomActivityBarPresenter feedBottomActivityBarPresenter = this.a;
            MapModeKtxKt.runOnUiThread(feedBottomActivityBarPresenter, 0L, new ALambdaS835S0100000_4(feedBottomActivityBarPresenter, 126));
        }
    };
    public final AObjectS144S0100000_4 v = new AObjectS144S0100000_4(this, 22);

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Object> c1673830tYA2;
        if (this.f8473t != null) {
            C951700alR c951700alR = this.s;
            if (c951700alR != null && (c1673830tYA2 = c951700alR.d) != null) {
                c1673830tYA2.removeObserver(this.u);
            }
            C1673740tY1 c1673740tY1 = this.r;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
                c1673830tYA.removeObserver(this.v);
            }
        }
    }

    public final void LJJJJLL() {
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        int iIntValue;
        Integer promotionType;
        JSONObject jSONObject = new JSONObject();
        try {
            AdActivityInfo adActivityInfo = this.q;
            if (adActivityInfo != null && (promotionType = adActivityInfo.getPromotionType()) != null) {
                iIntValue = promotionType.intValue();
            } else {
                iIntValue = 0;
            }
            Result.m1866constructorimpl(jSONObject.put("promotion_type", iIntValue));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.bo.pre.fee330", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1566330qkm c1566330qkm = new C1566330qkm("draw_ad", "bottom_bar", false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ)) != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
        }
        AdOpenUtilsService.LIZ().LJJIJIIJIL(getQContext().context(), LJJIJLIJ(), null, CommonAdDataBaseUtils.LIZLLL(openUrl, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "draw_ad_bottom_bar"))), null, null, null, 78, c1566330qkm, 1, null, null);
        LJJJJLI("realtime_click");
        LJJJJLI("otherclick");
    }

    public final void LJJJJLI(String str) {
        int iIntValue;
        Integer promotionType;
        C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("draw_ad", str, AwemeRawAdExtensions.LIZIZ(LJJIJLIJ()), "bottom_bar");
        AdActivityInfo adActivityInfo = this.q;
        if (adActivityInfo != null && (promotionType = adActivityInfo.getPromotionType()) != null) {
            iIntValue = promotionType.intValue();
        } else {
            iIntValue = 0;
        }
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(iIntValue), "promotion_type");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0129  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomActivityBarPresenter.LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
