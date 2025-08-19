package com.ss.android.ugc.aweme.pinch.quick.presenter;

import X.AbstractC825070WIc;
import X.C03FG;
import X.C1025120cfr;
import X.C1072590duQ;
import X.C1072620duT;
import X.C14HE;
import X.C1655810t56;
import X.C1656370t60;
import X.C1658410t9I;
import X.C21629519e6;
import X.C2248551Css;
import X.C920003bv;
import X.InterfaceC1658360t9D;
import X.InterfaceC1659530tB6;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pinch.experiment.PinchEnableSlideExp;
import com.ss.android.ugc.aweme.pinch.quick.presenter.StoryProgressCleanModePresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class StoryProgressCleanModePresenter extends AbstractC825070WIc {
    public C1656370t60 A;
    public boolean B;
    public final Lazy C;
    public final AObjectS170S0100000_33 D;
    public final View r;
    public final FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f11579t;
    public final ViewGroup u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public C1658410t9I z;

    public final View Y() {
        return (View) this.x.getValue();
    }

    @Override // X.AbstractC825070WIc, X.C818380Vwn
    public final void unBind() {
        W();
        LineProgressBar lineProgressBar = (LineProgressBar) this.C.getValue();
        if (lineProgressBar != null) {
            lineProgressBar.onDestroyView();
            lineProgressBar.clearAnimation();
        }
    }

    public final boolean a0() {
        if (C21629519e6.LJJJIL(this.j) || C21629519e6.LJIJI(this.j) || C21629519e6.LJJIFFI(this.j)) {
            return false;
        }
        return ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIIL().LIZ;
    }

    public final boolean b0() {
        IFeedViewHolder currentViewHolderP;
        boolean z;
        Aweme originalAweme;
        C1658410t9I c1658410t9I;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.d;
        Aweme aweme = null;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
        } else {
            currentViewHolderP = null;
        }
        if (!PinchEnableSlideExp.LIZ() && (c1658410t9I = this.z) != null && c1658410t9I.Zj()) {
            z = false;
        } else {
            z = true;
        }
        if (currentViewHolderP != null) {
            originalAweme = currentViewHolderP.getOriginalAweme();
        } else {
            originalAweme = null;
        }
        if (originalAweme != this.j) {
            if (currentViewHolderP != null) {
                aweme = currentViewHolderP.getAweme();
            }
            if (aweme != this.j && z) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        int i = C14HE.LJIIL;
        X(C920003bv.LIZ.LJIIIIZZ);
    }

    @Override // X.C818380Vwn
    public final void bind(final VideoItemParams videoItemParams) {
        long j;
        ViewGroup viewGroup = this.u;
        if (viewGroup != null && viewGroup.getChildCount() > 0) {
            j = 0;
        } else {
            j = 300;
        }
        ViewGroup viewGroup2 = this.u;
        if (viewGroup2 != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.0t5V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Aweme aweme;
                    FragmentActivity activity;
                    C1025120cfr c1025120cfr;
                    VideoItemParams videoItemParams2;
                    Aweme aweme2;
                    VideoItemParams videoItemParams3 = videoItemParams;
                    C1658410t9I c1658410t9I = null;
                    if (videoItemParams3 != null) {
                        aweme = videoItemParams3.getAweme();
                    } else {
                        aweme = null;
                    }
                    if (C21629519e6.LJIJI(aweme) || ((videoItemParams2 = videoItemParams) != null && (aweme2 = videoItemParams2.getAweme()) != null && aweme2.isStory())) {
                        StoryProgressCleanModePresenter storyProgressCleanModePresenter = this;
                        storyProgressCleanModePresenter.getClass();
                        if (C2319041FjH.LIZIZ.LJIIJ()) {
                            FrameLayout frameLayout = storyProgressCleanModePresenter.s;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            storyProgressCleanModePresenter.W();
                        }
                    }
                    StoryProgressCleanModePresenter storyProgressCleanModePresenter2 = this;
                    VideoItemParams videoItemParams4 = videoItemParams;
                    if (videoItemParams4 != null && (c1025120cfr = videoItemParams4.feedItemFragment) != null) {
                        activity = c1025120cfr.getActivity();
                    } else {
                        activity = null;
                    }
                    IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(activity, this.h);
                    if (iPinchViewModelLIZ instanceof C1658410t9I) {
                        c1658410t9I = (C1658410t9I) iPinchViewModelLIZ;
                    }
                    storyProgressCleanModePresenter2.z = c1658410t9I;
                    C1658410t9I c1658410t9I2 = this.z;
                    if (c1658410t9I2 != null && c1658410t9I2.Eg1()) {
                        this.Z(0, true, false);
                    } else {
                        if (!C1669410tR2.LIZIZ.LIZ()) {
                            return;
                        }
                        this.Z(1, true, false);
                    }
                }
            }, j);
        }
        this.B = false;
    }

    public StoryProgressCleanModePresenter(View view) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        int i;
        this.r = view;
        ViewGroup viewGroup = null;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tel);
        } else {
            frameLayout = null;
        }
        this.s = frameLayout;
        if (view != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.teh);
        } else {
            frameLayout2 = null;
        }
        this.f11579t = frameLayout2;
        if (view != null) {
            if (C2248551Css.LIZIZ.LJIILL()) {
                i = R.id.iff;
            } else {
                i = R.id.y9_;
            }
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        this.u = viewGroup;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 888));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 887));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 891));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 890));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 889));
        this.D = new AObjectS170S0100000_33(this, 351);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(boolean r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
            if (r0 == 0) goto L47
            boolean r1 = r0.LJIIL()
            r0 = 1
            if (r1 != r0) goto L47
        Lb:
            r3 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r0 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()
            boolean r0 = r0.isPad()
            if (r0 != 0) goto L24
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r0 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L49
        L24:
            android.content.Context r1 = r4.a
            if (r1 == 0) goto L46
            android.widget.FrameLayout r0 = r4.f11579t
            if (r0 == 0) goto L30
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
        L30:
            boolean r0 = r2 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L46
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            if (r2 == 0) goto L46
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r1, r3)
            int r0 = (int) r0
            r2.bottomMargin = r0
            android.widget.FrameLayout r0 = r4.f11579t
            if (r0 == 0) goto L46
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        L46:
            return
        L47:
            r0 = 0
            goto Lb
        L49:
            if (r5 != 0) goto L70
            android.content.Context r1 = r4.a
            if (r1 == 0) goto L6f
            android.widget.FrameLayout r0 = r4.f11579t
            if (r0 == 0) goto L57
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
        L57:
            boolean r0 = r2 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L6f
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            if (r2 == 0) goto L6f
            r0 = 1112276992(0x424c0000, float:51.0)
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r2.bottomMargin = r0
            android.widget.FrameLayout r0 = r4.f11579t
            if (r0 == 0) goto L6f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        L6f:
            return
        L70:
            android.content.Context r1 = r4.a
            if (r1 == 0) goto L6f
            android.widget.FrameLayout r0 = r4.f11579t
            if (r0 == 0) goto L7c
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
        L7c:
            boolean r0 = r2 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L6f
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            if (r2 == 0) goto L6f
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r1, r3)
            int r0 = (int) r0
            r2.bottomMargin = r0
            android.widget.FrameLayout r0 = r4.f11579t
            if (r0 == 0) goto L6f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.quick.presenter.StoryProgressCleanModePresenter.X(boolean):void");
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        MutableLiveData<Boolean> mutableLiveData;
        C1025120cfr c1025120cfr;
        InterfaceC1658360t9D pinchItemViewModel;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C1658410t9I c1658410t9I = (C1658410t9I) C1072620duT.LIZ(activity, this.h);
            this.z = c1658410t9I;
            if (c1658410t9I != null) {
                c1658410t9I.V30(fragment, new AObjectS170S0100000_33(this, 352));
            }
            this.A = C1072590duQ.LIZ(activity, this.h);
            if (ViewLeakFixV3.LIZ()) {
                activity = fragment;
            }
            C1656370t60 c1656370t60 = this.A;
            if (c1656370t60 != null && (mutableLiveData2 = c1656370t60.e) != null) {
                mutableLiveData2.observe(activity, new C03FG(new ALambdaS917S0100000_33(this, 541)));
            }
            C1658410t9I c1658410t9I2 = this.z;
            if (c1658410t9I2 != null) {
                c1658410t9I2.TI0(fragment, new AObjectS170S0100000_33(this, 353));
            }
            C1658410t9I c1658410t9I3 = this.z;
            if (c1658410t9I3 != null) {
                c1658410t9I3.IS(fragment, new AObjectS170S0100000_33(this, 354));
            }
            C1658410t9I c1658410t9I4 = this.z;
            if (c1658410t9I4 != null) {
                c1658410t9I4.Ws(fragment, new AObjectS170S0100000_33(this, 355));
            }
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (pinchItemViewModel = FeedPinchService.INSTANCE.getPinchItemViewModel(c1025120cfr)) != null) {
            pinchItemViewModel.UD(c1025120cfr, new AObjectS170S0100000_33(this, 356));
        }
        C1658410t9I c1658410t9I5 = this.z;
        if (c1658410t9I5 != null && (mutableLiveData = c1658410t9I5.Q) != null) {
            mutableLiveData.observe(fragment, new AObjectS170S0100000_33(this, 357));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.R4) != null) {
            qLiveData3.observe(fragment, this.D);
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData2 = c1655810t56.G) != null) {
            qLiveData2.observe(fragment, this.D);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.U) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 153));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(int r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.quick.presenter.StoryProgressCleanModePresenter.Z(int, boolean, boolean):void");
    }
}
