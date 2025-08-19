package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.emptystatus;

import X.C1168304as;
import X.C1401650mTA;
import X.C1402530mUa;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentEmptyStatusPresenter extends MomentSyncPresenter {
    public final View n;
    public C1402530mUa o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentEmptyStatusPresenter(View rootView) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = rootView;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C1402530mUa c1402530mUa = new C1402530mUa(rootView);
        View view = c1402530mUa.e;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._19w_res_0x7f0ab763)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 169));
        }
        this.o = c1402530mUa;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null) {
            c1401650mTA.Zk1(ViewCompat.MEASURED_STATE_MASK);
        }
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null && (qArchLiveData = c1401650mTA2.a) != null) {
            qArchLiveData.observe(fragment, new C1168304as(new ALambdaS913S0100000_29(this, 199)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r7) {
        /*
            r6 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.bind(r7)
            X.0mRU r0 = r6.a
            X.0mRc r2 = r0.LJI
            X.0mUg r0 = X.C1402590mUg.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r1 = 0
            r4 = 1
            if (r0 != 0) goto L84
            X.0mUh r0 = X.C1402600mUh.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L7a
            r5 = 2
        L1f:
            X.0tB6 r0 = r7.mFeedContext
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            if (r0 == 0) goto L78
            int r0 = r0.getItemCount()
            if (r0 <= r4) goto L78
            r3 = 0
        L30:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r7.LJJ()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam
            if (r0 == 0) goto L64
            X.0mUc r2 = new X.0mUc
            r2.<init>(r4, r4)
        L3d:
            X.0mUa r1 = r6.o
            if (r1 == 0) goto L50
            r0 = r3 ^ 1
            r1.c = r2
            if (r5 == 0) goto L5c
            if (r5 == r4) goto L51
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r1.a
            if (r0 == 0) goto L50
            r0.showError()
        L50:
            return
        L51:
            r1.i2(r0)
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r1.a
            if (r0 == 0) goto L50
            r0.showEmpty()
            return
        L5c:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r1.a
            if (r0 == 0) goto L50
            r0.showLoading()
            return
        L64:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r7.LJJ()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.detail.param.DetailFeedParam
            if (r0 == 0) goto L72
            X.0mUc r2 = new X.0mUc
            r2.<init>(r1, r1)
            goto L3d
        L72:
            X.0mUc r2 = new X.0mUc
            r2.<init>(r4, r4)
            goto L3d
        L78:
            r3 = 1
            goto L30
        L7a:
            X.0mUi r0 = X.C1402610mUi.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L84
            r5 = 0
            goto L1f
        L84:
            r5 = 1
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.emptystatus.MomentEmptyStatusPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
