package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ClickDescFeedLayerMaskDescPresenter extends FeedKtAsyncPresenter {
    public final Fragment q;
    public final DisplayMetrics r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9943t;

    public final int LJJJJLI() {
        try {
            if (this.r.heightPixels <= 0) {
                getQContext().activity().getWindowManager().getDefaultDisplay().getRealMetrics(this.r);
            }
            return this.r.heightPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des21.q.pre.ClickDescFeedLayerMaskDescPresenter", "getWindowHeight", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public ClickDescFeedLayerMaskDescPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.r = new DisplayMetrics();
        this.f9943t = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 221));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        getQContext().setFragment(this.q);
        getQuery().LJIIJ(R.id.fwx).LJJIJL();
        View view = this.q.getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f6p);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018b  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(android.view.View r19, com.ss.android.ugc.aweme.kiwi.model.QModel r20) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskDescPresenter.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
