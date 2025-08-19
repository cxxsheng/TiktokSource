package com.ss.android.ugc.aweme.closefriends.feed.ui;

import X.C1075890dzk;
import X.C1168104aq;
import X.C1655810t56;
import X.C818380Vwn;
import Y.AObserverS259S0100000_29;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FeedCloseFriendsMomentTagPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f8918m;
    public DmtTextView n;
    public IPinchViewModel o;
    public View p;
    public String q;
    public ImageView r;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V() {
        /*
            r15 = this;
            X.0mYG r7 = X.C1404810mYG.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r15.j
            boolean r0 = X.C21629519e6.LJIL(r0)
            if (r0 == 0) goto L8e
            java.lang.String r2 = "photo"
        Lc:
            java.lang.String r8 = "close_friends_tag"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = r15.h
            java.lang.String r0 = "enter_from"
            r3.appendParam(r0, r1)
            java.lang.String r0 = "moment_type"
            r3.appendParam(r0, r2)
            java.lang.String r4 = r15.q
            if (r4 != 0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r15.j
            if (r6 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r0 = r6.getRelationLabel()
            if (r0 == 0) goto L8c
            int r0 = r0.getType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L34:
            java.lang.String r4 = "moments"
            if (r5 == 0) goto L72
            int r1 = r5.intValue()
            r0 = 62
            if (r1 != r0) goto L72
            r15.q = r4
        L42:
            java.lang.String r0 = "type"
            r3.appendParam(r0, r4)
            java.lang.String r1 = "event_type"
            java.lang.String r0 = "show"
            r3.appendParam(r1, r0)
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r15.o
            if (r0 == 0) goto L70
            boolean r0 = r0.Eg1()
            r1 = 1
            if (r0 != r1) goto L70
        L59:
            java.lang.String r0 = "is_pinch_stable_view"
            r3.appendParam(r0, r1)
            java.util.Map r9 = r3.builder()
            java.lang.String r10 = "com.ss.android.ugc.aweme.closefriends.feed.ui.FeedCloseFriendsMomentTagPresenter"
            java.lang.String r11 = "com.ss.android.ugc.aweme.closefriends.feed.ui.FeedCloseFriendsMomentTagPresenter"
            java.lang.String r12 = "logMomentTagEvent"
            java.lang.String r13 = "(Ljava/lang/String;)V"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            return
        L70:
            r1 = 0
            goto L59
        L72:
            java.lang.String r2 = "public_moments"
            if (r5 == 0) goto L82
            int r1 = r5.intValue()
            r0 = 63
            if (r1 != r0) goto L82
            r15.q = r2
            r4 = r2
            goto L42
        L82:
            boolean r0 = r7.LIZ(r6)
            if (r0 == 0) goto L89
            r4 = r2
        L89:
            r15.q = r4
            goto L42
        L8c:
            r5 = 0
            goto L34
        L8e:
            java.lang.String r2 = "video"
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.feed.ui.FeedCloseFriendsMomentTagPresenter.V():void");
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 40));
        }
        this.o = FeedPinchService.INSTANCE.getPinchViewModel(fragment.getActivity(), this.h);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new C1168104aq(new ALambdaS913S0100000_29(this, 125)));
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f8918m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zy3);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rim);
        if (dmtTextView != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            dmtTextView.setText(brandService.getString(R.string.__res_0x7f110012, BrandService.LIZIZ));
        } else {
            dmtTextView = null;
        }
        this.n = dmtTextView;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zxj);
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zyj);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    @Override // X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r15) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.feed.ui.FeedCloseFriendsMomentTagPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
