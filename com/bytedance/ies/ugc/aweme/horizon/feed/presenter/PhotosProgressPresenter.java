package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import X.AnonymousClass0127;
import X.C0G0D;
import X.C1348690l5k;
import X.C1655810t56;
import X.C1656620t6P;
import X.C1657820t8L;
import X.C1657890t8S;
import X.C1658100t8n;
import X.C1658120t8p;
import X.C1659340tAn;
import X.C1660490tCe;
import X.C1664950tJq;
import X.C1690660tzJ;
import X.C21629519e6;
import X.C818380Vwn;
import X.InterfaceC1076330e0S;
import X.InterfaceC1658140t8r;
import X.InterfaceC1658150t8s;
import X.InterfaceC1658160t8t;
import X.InterfaceC1659530tB6;
import X.InterfaceC1681720tkt;
import X.InterfaceC285530B0y;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter;
import com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.PhotosSeekBarLongPressExperiment;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public class PhotosProgressPresenter extends C818380Vwn implements InterfaceC1076330e0S, WeakHandler.IHandler, InterfaceC1658160t8t, InterfaceC1658150t8s {
    public int A;

    /* renamed from: m, reason: collision with root package name */
    public FeedListProgressBar f7699m;
    public C1659340tAn n;
    public InterfaceC1658140t8r o;
    public IPinchViewModel q;
    public C1657890t8S r;
    public boolean s;
    public boolean u;
    public boolean v;
    public boolean w;
    public MotionEvent x;
    public float y;
    public float z;
    public int p = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7700t = true;
    public final C1658100t8n B = new InterfaceC1681720tkt() { // from class: X.0t8n
        @Override // X.InterfaceC1681720tkt
        public final void LJ() {
            if (((Boolean) PhotosSeekBarLongPressExperiment.LIZ.getValue()).booleanValue()) {
                this.a.V();
                this.a.w = false;
            }
            this.a.x = null;
        }

        @Override // X.InterfaceC1681720tkt
        public final void LJIIIIZZ() {
            if (((Boolean) PhotosSeekBarLongPressExperiment.LIZ.getValue()).booleanValue()) {
                PhotosProgressPresenter photosProgressPresenter = this.a;
                photosProgressPresenter.w = true;
                photosProgressPresenter.Y(photosProgressPresenter.x);
            }
        }

        @Override // X.InterfaceC1681720tkt
        public final Rect getDelegateBound() {
            ViewGroup viewGroup;
            InterfaceC1688750twE interfaceC1688750twE;
            IBaseListFragmentPanel iBaseListFragmentPanelR2;
            C140Z c140z;
            BaseListFragmentPanel baseListFragmentPanelHV;
            Integer numValueOf;
            List<ImageUrlStruct> list;
            Rect rect = new Rect();
            PhotosProgressPresenter photosProgressPresenter = this.a;
            if (!photosProgressPresenter.f7700t) {
                return rect;
            }
            boolean z = C018E.LIZ;
            Object obj = null;
            if (C018E.LIZ) {
                Aweme aweme = photosProgressPresenter.j;
                if (aweme != null && (list = aweme.images) != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                int iLJI = C0G0D.LJI(numValueOf);
                boolean z2 = AnonymousClass0127.LIZ;
                if (AnonymousClass0127.LIZ && iLJI == 1) {
                    return null;
                }
            }
            View view = this.a.b;
            if (view != null) {
                View rootView = view.getRootView();
                Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
                for (ViewParent parent = view.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView); parent = parent.getParent()) {
                    if (parent instanceof InterfaceC285530B0y) {
                        obj = parent;
                    }
                }
                obj = (InterfaceC285530B0y) obj;
            }
            if ((obj instanceof ViewGroup) && (viewGroup = (ViewGroup) obj) != null) {
                FeedListProgressBar feedListProgressBarZ = this.a.Z();
                feedListProgressBarZ.getRealView();
                C847350X5u.LIZIZ(viewGroup, feedListProgressBarZ, rect);
                Fragment fragment = this.a.c;
                if ((fragment instanceof C140Z) && (c140z = (C140Z) fragment) != null && (baseListFragmentPanelHV = c140z.HV()) != null && baseListFragmentPanelHV.disableExpandSeekbarArea()) {
                    return rect;
                }
                ActivityResultCaller activityResultCaller = this.a.c;
                if ((activityResultCaller instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) activityResultCaller) != null && (iBaseListFragmentPanelR2 = interfaceC1688750twE.r2()) != null && iBaseListFragmentPanelR2.disableExpandSeekbarArea()) {
                    return rect;
                }
                rect.set(rect.left, rect.top - UnitUtils.sp2px(40.0d), rect.right, rect.bottom + UnitUtils.dp2px(29.0d));
                return rect;
            }
            return new Rect();
        }

        @Override // X.InterfaceC1681720tkt
        public final boolean LIZ(String enterMethod, MotionEvent motionEvent) {
            IPinchViewModel iPinchViewModel;
            Aweme aweme;
            List<ImageUrlStruct> list;
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            IPinchViewModel iPinchViewModel2 = this.a.q;
            if ((iPinchViewModel2 != null && iPinchViewModel2.Eg1()) || ((iPinchViewModel = this.a.q) != null && iPinchViewModel.YM0())) {
                boolean z = C018E.LIZ;
                if (C018E.LIZ) {
                    boolean z2 = AnonymousClass0127.LIZ;
                    if (AnonymousClass0127.LIZ && (aweme = this.a.j) != null && (list = aweme.images) != null && list.size() == 1) {
                        return false;
                    }
                }
            }
            if (motionEvent == null) {
                return false;
            }
            FeedListProgressBar feedListProgressBarZ = this.a.Z();
            feedListProgressBarZ.getClass();
            return feedListProgressBarZ.dispatchTouchEvent(motionEvent);
        }
    };

    @Override // X.InterfaceC1658160t8t
    public final void LJI() {
    }

    @Override // X.InterfaceC1076310e0Q
    public boolean LJLI() {
        return true;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onLongPress() {
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        Z().reset();
    }

    public final FeedListProgressBar Z() {
        FeedListProgressBar feedListProgressBar = this.f7699m;
        if (feedListProgressBar != null) {
            return feedListProgressBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
        return null;
    }

    public final void V() {
        QLiveData<Boolean> qLiveData;
        if (W(this.j)) {
            return;
        }
        b0();
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.Y5) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        this.p = -1;
        this.o = null;
    }

    public final void b0() {
        ViewGroup viewGroup;
        Set<Integer> exposureItemSet;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        String aid = null;
        if (iFeedSlidesPhotosVM != null) {
            C1659340tAn c1659340tAn = this.n;
            if (c1659340tAn != null) {
                exposureItemSet = c1659340tAn.getExposureItemSet();
            } else {
                exposureItemSet = null;
            }
            iFeedSlidesPhotosVM.EW0(exposureItemSet, false);
        }
        C1659340tAn c1659340tAn2 = this.n;
        if (c1659340tAn2 != null) {
            c1659340tAn2.LJ();
        }
        C1659340tAn c1659340tAn3 = this.n;
        if (c1659340tAn3 != null) {
            c1659340tAn3.setVisibility(8);
        }
        C1659340tAn c1659340tAn4 = this.n;
        if (c1659340tAn4 != null) {
            ViewParent parent = c1659340tAn4.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.n);
            }
        }
        X(false);
        Z().requestDisallowInterceptTouchEvent(false);
        Z().setIsTouchable(true);
        Z().setVisibilityProx(0);
        IPinchViewModel iPinchViewModel = this.q;
        if (iPinchViewModel != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            iPinchViewModel.NR(aid, false);
        }
    }

    @Override // X.InterfaceC1076310e0Q
    public void onMove(MotionEvent motionEvent) {
        Y(motionEvent);
    }

    @Override // X.InterfaceC1076310e0Q
    public void LJIILIIL(MotionEvent motionEvent) {
        if (!this.w) {
            V();
        }
        this.x = null;
    }

    @Override // X.InterfaceC1658150t8s
    public final int LJJIII(int i) {
        if (C21629519e6.LJJJLL(this.j) && C1660490tCe.LJIIL(this.j, i)) {
            return 0;
        }
        return 1;
    }

    @Override // X.InterfaceC1076310e0Q
    public void onDown(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.y = ev.getRawX();
        this.z = ev.getRawY();
        this.x = ev;
    }

    public final boolean W(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (aweme == null) {
            return true;
        }
        if ((aweme.getAwemeType() == 134 && (list = aweme.images) != null && list.size() > 1) || CommonAdDataBaseUtils.LJL(aweme)) {
            return true;
        }
        if (C21629519e6.LJJJLIIL(aweme) && !AwemeUtilKt.isFromNotes(aweme)) {
            boolean z = AnonymousClass0127.LIZ;
            if (!AnonymousClass0127.LIZ || this.u) {
                return true;
            }
            return false;
        }
        return !C21629519e6.LJJJJI(aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.v
            if (r0 != r7) goto L5
            return
        L5:
            r6.v = r7
            androidx.fragment.app.Fragment r1 = r6.c
            boolean r0 = r1 instanceof X.C148R
            r4 = 0
            if (r0 == 0) goto L5e
            if (r1 == 0) goto L11
            goto L13
        L11:
            r2 = r4
            goto L2d
        L13:
            androidx.fragment.app.FragmentActivity r0 = r1.getActivity()     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L11
            android.view.WindowManager r0 = r0.getWindowManager()     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L11
            android.view.Display r0 = r0.getDefaultDisplay()     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L11
            int r0 = r0.getRotation()     // Catch: java.lang.Throwable -> L31
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L31
        L2d:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L31
            goto L44
        L31:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.hor.f.pre.pho71"
            java.lang.String r0 = "encle1mod1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r2)
        L44:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L4b
            r2 = r4
        L4b:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L5e
            int r1 = r2.intValue()
            r0 = 3
            if (r0 == r1) goto L5d
            int r1 = r2.intValue()
            r0 = 1
            if (r0 != r1) goto L5e
        L5d:
            return
        L5e:
            com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService r3 = com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService.INSTANCE
            androidx.fragment.app.Fragment r0 = r6.c
            if (r0 == 0) goto L68
            androidx.fragment.app.FragmentActivity r4 = r0.getActivity()
        L68:
            java.lang.String r2 = r6.h
            com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand r1 = new com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand
            java.lang.String r0 = "slides_gallery"
            r1.<init>(r7, r0)
            r3.toggleCleanMode(r4, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter.X(boolean):void");
    }

    public void a0(int i) {
        C1657820t8L c1657820t8LNK0;
        if ((this.s && !C1660490tCe.LJIIL(this.j, i)) || C1664950tJq.LJIIIZ(this.j)) {
            Z().LJ(i, 1.0f, 300L, true);
        }
        if (this.s && C1660490tCe.LJIIL(this.j, i)) {
            Z().LJ(i, 0.0f, 300L, true);
        }
        boolean zAreEqual = false;
        this.s = false;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LNK0 = iFeedSlidesPhotosVM.NK0()) != null) {
            zAreEqual = Intrinsics.areEqual(c1657820t8LNK0.getValue(), Boolean.TRUE);
        }
        Aweme aweme = this.j;
        if (aweme != null) {
            aweme.getAid();
        }
        EventBusWrapper.post(new C1658120t8p(i, zAreEqual));
    }

    @Override // X.C818380Vwn
    public void initView(View rootView) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.progress_bar);
        FeedListProgressBar feedListProgressBar = (FeedListProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.A = feedListProgressBar.getLayoutParams().height;
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "also(...)");
        this.f7699m = feedListProgressBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2l);
        FeedListProgressBar feedListProgressBarZ = Z();
        if (feedListProgressBarZ != null) {
            feedListProgressBarZ.setMaskView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        Z().setMusicCoverView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.rqu));
        Z().setOnProgressBarSelected(new ALambdaS917S0100000_33(this, 40));
        Z().setClickEnabled(true);
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        Fragment fragment = this.c;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        this.q = feedPinchService.getPinchViewModel(activity, this.h);
        Z().setProgressBarGestureListener(this);
    }

    @Override // X.C818380Vwn
    public void bind(VideoItemParams videoItemParams) {
        Integer numValueOf;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        User author;
        List<ImageUrlStruct> list;
        Aweme aweme = this.j;
        String nickname = null;
        if (aweme != null && (list = aweme.images) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        if (AnonymousClass0127.LIZ && iLJI == 1) {
            FeedListProgressBar feedListProgressBarZ = Z();
            feedListProgressBarZ.getRealView();
            IMExtKt.setHeight(feedListProgressBarZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            FeedListProgressBar feedListProgressBarZ2 = Z();
            feedListProgressBarZ2.getRealView();
            IMExtKt.setHeight(feedListProgressBarZ2, this.A);
        }
        Z().LJII(iLJI);
        FeedListProgressBar feedListProgressBarZ3 = Z();
        int childCount = feedListProgressBarZ3.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = feedListProgressBarZ3.getChildAt(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("图片");
            i++;
            sb.append(i);
            sb.append("，按钮");
            childAt.setContentDescription(StringBuilderCache.release(sb));
        }
        FeedListProgressBar feedListProgressBarZ4 = Z();
        Aweme aweme2 = this.j;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        feedListProgressBarZ4.setTagProx(nickname);
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null && videoItemParams.LJIJ() == iFeedDataContextFeedDataContext.getCurrentPosition()) {
            this.f7700t = true;
            C1657890t8S c1657890t8S = this.r;
            if (c1657890t8S != null) {
                c1657890t8S.Yk1(this.B);
            }
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        QLiveData<C1690660tzJ> qLiveData3;
        QLiveData<Integer> qLiveData4;
        QLiveData<C1348690l5k> qLiveData5;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Fragment fragmentP;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        VideoItemParams videoItemParams = this.videoItemParams;
        C1657890t8S c1657890t8S = null;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null && fragmentP.isAdded() && fragmentP.getActivity() != null) {
            c1657890t8S = (C1657890t8S) ViewModelProviders.of(fragmentP).get(C1657890t8S.class);
        }
        this.r = c1657890t8S;
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData5 = c1655810t56.B) != null) {
            qLiveData5.observe(fragment, new AObjectS170S0100000_33(this, 11));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null && (qLiveData4 = c1655810t562.z) != null) {
            qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, 36));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.L4) != null) {
            qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 37));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.K4) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 38));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.b) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 39));
        }
        IPinchViewModel iPinchViewModel = this.q;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(fragment, new AObjectS170S0100000_33(this, 12));
        }
    }

    public final void Y(MotionEvent motionEvent) {
        float rawX;
        C1659340tAn c1659340tAn;
        String aid;
        QLiveData<Boolean> qLiveData;
        C1659340tAn c1659340tAn2;
        C1659340tAn c1659340tAn3;
        Fragment fragment;
        FragmentActivity activity;
        ViewGroup viewGroup;
        if (W(this.j)) {
            return;
        }
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        float f = rawX - this.y;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        }
        if (Math.abs(rawY - this.z) > Math.abs(f)) {
            return;
        }
        View view = this.b;
        if (view != null && this.n == null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1659340tAn c1659340tAn4 = new C1659340tAn(context);
            this.n = c1659340tAn4;
            c1659340tAn4.setVisibility(8);
            c1659340tAn4.d.setVisibility(8);
            c1659340tAn4.g.setVisibility(8);
            c1659340tAn4.setGalleryLayoutListener(this);
            c1659340tAn4.setPreviewDataCallback(this);
        }
        C1659340tAn c1659340tAn5 = this.n;
        Integer numValueOf = null;
        if (c1659340tAn5 != null && c1659340tAn5.getParent() == null) {
            FeedListProgressBar feedListProgressBarZ = Z();
            feedListProgressBarZ.getRealView();
            View rootView = feedListProgressBarZ.getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
            Object obj = null;
            for (ViewParent parent = feedListProgressBarZ.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView); parent = parent.getParent()) {
                if (parent instanceof InterfaceC285530B0y) {
                    obj = parent;
                }
            }
            Object obj2 = (InterfaceC285530B0y) obj;
            if (obj2 != null && (obj2 instanceof ViewGroup) && (viewGroup = (ViewGroup) obj2) != null) {
                viewGroup.addView(this.n);
            }
        }
        C1659340tAn c1659340tAn6 = this.n;
        if (c1659340tAn6 != null && c1659340tAn6.getVisibility() == 8) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            String str = this.h;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
                numValueOf = Integer.valueOf(activity.hashCode());
            }
            EventBusWrapper.post(new C1656620t6P(aid, str, numValueOf, true));
            if ((IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) && this.n != null) {
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0t8y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1659340tAn c1659340tAn7;
                        ViewGroup.LayoutParams layoutParams;
                        ViewGroup.LayoutParams layoutParams2;
                        FragmentActivity activity2;
                        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII;
                        C1681970tlI value;
                        Fragment fragment2 = this.a.c;
                        int i = -1;
                        if (fragment2 != null && (activity2 = fragment2.getActivity()) != null) {
                            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                            if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(activity2) && (mutableLiveDataLJJIII = iPadMultiScreenDelegate.LJJIII(activity2)) != null && (value = mutableLiveDataLJJIII.getValue()) != null) {
                                i = value.LIZIZ;
                            }
                        }
                        C1659340tAn c1659340tAn8 = this.a.n;
                        if (c1659340tAn8 != null && c1659340tAn8.getLayoutParams() != null) {
                            C1659340tAn c1659340tAn9 = this.a.n;
                            if ((c1659340tAn9 != null && (layoutParams2 = c1659340tAn9.getLayoutParams()) != null && layoutParams2.width == i) || (c1659340tAn7 = this.a.n) == null || (layoutParams = c1659340tAn7.getLayoutParams()) == null) {
                                return;
                            }
                            layoutParams.width = i;
                        }
                    }
                });
            }
            C1659340tAn c1659340tAn7 = this.n;
            if (c1659340tAn7 != null) {
                c1659340tAn7.setVisibility(0);
            }
            LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
            List<ImageUrlStruct> listLJFF = HorizonPhotoUrlSelector.LJFF(this.j);
            if (listLJFF != null && (c1659340tAn3 = this.n) != null) {
                c1659340tAn3.setData(listLJFF);
            }
            if (motionEvent != null && (c1659340tAn2 = this.n) != null) {
                c1659340tAn2.LIZJ(Z().getPosition(), motionEvent);
            }
            if (!this.w) {
                Z().requestDisallowInterceptTouchEvent(true);
            } else {
                X(true);
            }
            FeedItemFragmentVM feedItemFragmentVM = this.e;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.Y5) != null) {
                qLiveData.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (motionEvent == null || (c1659340tAn = this.n) == null) {
            return;
        }
        c1659340tAn.LJIIIZ(new ALambdaS917S0100000_33(this, 39), motionEvent.getRawX(), motionEvent.getRawY());
    }
}
