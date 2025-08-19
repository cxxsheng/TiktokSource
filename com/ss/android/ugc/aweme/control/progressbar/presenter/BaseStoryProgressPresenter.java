package com.ss.android.ugc.aweme.control.progressbar.presenter;

import X.AnonymousClass1454;
import X.C09CC;
import X.C0W7K;
import X.C1025110cfq;
import X.C1028270ckw;
import X.C14HE;
import X.C1655780t53;
import X.C1655810t56;
import X.C1656890t6q;
import X.C1657890t8S;
import X.C1657960t8Z;
import X.C1658110t8o;
import X.C1659250tAe;
import X.C1660490tCe;
import X.C1681930tlE;
import X.C1690660tzJ;
import X.C21629519e6;
import X.C2278708pa;
import X.C2319041FjH;
import X.C2337008yz;
import X.C2337208z1;
import X.C920003bv;
import X.InterfaceC1076330e0S;
import X.InterfaceC1399020mOv;
import X.InterfaceC1657860t8P;
import X.InterfaceC1657900t8T;
import X.InterfaceC1657920t8V;
import X.InterfaceC1657930t8W;
import X.InterfaceC1659330tAm;
import X.InterfaceC1659530tB6;
import X.InterfaceC1681720tkt;
import Y.AObjectS166S0100000_29;
import Y.AObjectS170S0100000_33;
import Y.AObserverS249S0100000_19;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.ISlidesService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchScaleServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes28.dex */
public abstract class BaseStoryProgressPresenter extends FamiliarProgressPresenter implements InterfaceC1659330tAm, InterfaceC1076330e0S, InterfaceC1657930t8W {
    public boolean E;
    public boolean F;
    public InterfaceC1657900t8T G;
    public C1657890t8S H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public long f9277J;
    public final C1658110t8o K = new InterfaceC1681720tkt() { // from class: X.0t8o
        @Override // X.InterfaceC1681720tkt
        public final void LJ() {
        }

        @Override // X.InterfaceC1681720tkt
        public final void LJIIIIZZ() {
        }

        @Override // X.InterfaceC1681720tkt
        public final Rect getDelegateBound() {
            ViewGroup viewGroup;
            Rect rect = new Rect();
            BaseStoryProgressPresenter baseStoryProgressPresenter = this.a;
            if (!baseStoryProgressPresenter.y) {
                ALog.e("StoryProgressPtr", "getDelegateBound: holder not resumed, return 0 bound");
                return rect;
            }
            View view = baseStoryProgressPresenter.b;
            Object obj = null;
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
                C847350X5u.LIZIZ(viewGroup, this.a.f9278m, rect);
                int i = rect.left;
                int iSp2px = rect.top - UnitUtils.sp2px(40.0d);
                int i2 = rect.right;
                int iDp2px = rect.bottom + (UnitUtils.dp2px(37) - 37);
                int i3 = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                Context context = viewGroup.getContext();
                c14he.getClass();
                rect.set(i, iSp2px, i2, iDp2px + UnitUtils.dp2px(C14HE.LJIIJ(context)));
                return rect;
            }
            return new Rect();
        }

        @Override // X.InterfaceC1681720tkt
        public final boolean LIZ(String enterMethod, MotionEvent motionEvent) {
            StoryListProgressBar storyListProgressBar;
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            if (motionEvent == null || (storyListProgressBar = this.a.f9278m) == null) {
                return false;
            }
            return storyListProgressBar.dispatchTouchEvent(motionEvent);
        }
    };

    @Override // X.InterfaceC1659330tAm
    public final void LJI() {
    }

    @Override // X.C818380Vwn
    public final boolean U() {
        return true;
    }

    public void i0(C1028270ckw event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public final boolean V() {
        return this.z;
    }

    public boolean LJLI() {
        if (VideoPinchScaleServiceImpl.LIZLLL().LIZJ()) {
            if (!this.E && !this.F) {
                return true;
            }
            return false;
        }
        if (!this.E) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public final void W() {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.W();
        InterfaceC1657920t8V interfaceC1657920t8VLJ = C1025110cfq.LJ();
        if (interfaceC1657920t8VLJ != null) {
            interfaceC1657920t8VLJ.wI0(true);
        }
        if (this.G != null && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.Y5) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        this.G = null;
        InterfaceC1657860t8P interfaceC1657860t8P = this.o;
        if (interfaceC1657860t8P != null) {
            interfaceC1657860t8P.C01(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public final boolean c0() {
        boolean z;
        int iQY;
        String storyWrappedAwemeId;
        Aweme aweme;
        IPinchViewModel iPinchViewModel = this.A;
        boolean z2 = false;
        if (iPinchViewModel != null && iPinchViewModel.Eg1() && (aweme = this.j) != null && aweme.isMixAweme()) {
            z = true;
        } else {
            z = false;
        }
        ISlidesService iSlidesServiceLJJJ = PhotosService.LIZIZ.LJJJ();
        Aweme aweme2 = this.j;
        InterfaceC1657860t8P interfaceC1657860t8P = this.o;
        if (interfaceC1657860t8P != null) {
            if (aweme2 != null) {
                storyWrappedAwemeId = aweme2.getStoryWrappedAwemeId();
            } else {
                storyWrappedAwemeId = null;
            }
            iQY = interfaceC1657860t8P.QY(storyWrappedAwemeId);
        } else {
            iQY = 0;
        }
        if (iSlidesServiceLJJJ.awemeValidForGalleryProgress(aweme2, iQY) && !z) {
            z2 = true;
        }
        return !z2;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter, X.C818380Vwn
    public void unBind() throws JSONException {
        C1681930tlE c1681930tlE = this.r;
        if (c1681930tlE != null) {
            EventBusWrapper.unregister(c1681930tlE);
            c1681930tlE.LIZ.unbind(OSeekbarContainerUIModule.class);
        }
        C1681930tlE c1681930tlE2 = this.r;
        if (c1681930tlE2 != null) {
            EventBusWrapper.unregister(c1681930tlE2);
            c1681930tlE2.LIZ.unbind(OSeekbarContainerUIModule.class);
        }
        StoryListProgressBar storyListProgressBar = this.f9278m;
        if (storyListProgressBar != null) {
            storyListProgressBar.reset();
        }
    }

    public final long e0() {
        String eventType;
        Video video;
        int duration;
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<Long> nextLiveData;
        Long value;
        Video video2;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!anonymousClass1454.LJIIJJI(this.j, eventType)) {
            C1656890t6q c1656890t6q = C1656890t6q.LIZ;
            Aweme aweme = this.j;
            a0();
            if (C21629519e6.LJJJIL(aweme)) {
                return c1656890t6q.LIZIZ(aweme);
            }
            if (aweme == null || (video2 = aweme.getVideo()) == null) {
                return 0L;
            }
            duration = video2.getDuration();
        } else {
            C1681930tlE c1681930tlE = this.r;
            if (c1681930tlE != null && (c2337208z1LIZIZ = c1681930tlE.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.f1308m) != null && (value = nextLiveData.getValue()) != null) {
                return value.longValue();
            }
            C1656890t6q c1656890t6q2 = C1656890t6q.LIZ;
            Aweme aweme2 = this.j;
            a0();
            if (C21629519e6.LJJJIL(aweme2)) {
                return c1656890t6q2.LIZIZ(aweme2);
            }
            if (aweme2 == null || (video = aweme2.getVideo()) == null) {
                return 0L;
            }
            duration = video.getDuration();
        }
        return duration;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public final int getCurrentPosition() {
        String eventType;
        long jDuration;
        C1657960t8Z c1657960t8Z;
        OISeekbarModel oISeekbarModel;
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<Long> nextLiveData;
        Long value;
        C1657960t8Z c1657960t8Z2;
        OISeekbarModel oISeekbarModel2;
        QLiveData<Float> qLiveData;
        Float value2;
        Pair<Integer, Float> pairRU;
        float fFloatValue = 0.0f;
        if (C21629519e6.LJJJLIIL(this.j)) {
            InterfaceC1657860t8P interfaceC1657860t8P = this.o;
            if (interfaceC1657860t8P != null && (pairRU = interfaceC1657860t8P.rU()) != null) {
                fFloatValue = pairRU.getSecond().floatValue();
            }
            jDuration = C1656890t6q.LIZ.LIZIZ(this.j);
        } else {
            FeedItemFragmentVM feedItemFragmentVM = this.e;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.u2) != null && (value2 = qLiveData.getValue()) != null) {
                fFloatValue = value2.floatValue();
            }
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            boolean zLJIIJJI = anonymousClass1454.LJIIJJI(this.j, eventType);
            jDuration = 1;
            if (!zLJIIJJI) {
                C1681930tlE c1681930tlE = this.r;
                if (c1681930tlE != null && (c1657960t8Z2 = c1681930tlE.LIZIZ) != null && (oISeekbarModel2 = c1657960t8Z2.a) != null) {
                    jDuration = oISeekbarModel2.duration();
                }
            } else {
                C1681930tlE c1681930tlE2 = this.r;
                if (c1681930tlE2 != null && (c2337208z1LIZIZ = c1681930tlE2.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.f1308m) != null && (value = nextLiveData.getValue()) != null) {
                    jDuration = value.longValue();
                } else {
                    C1681930tlE c1681930tlE3 = this.r;
                    if (c1681930tlE3 != null && (c1657960t8Z = c1681930tlE3.LIZIZ) != null && (oISeekbarModel = c1657960t8Z.a) != null) {
                        jDuration = oISeekbarModel.duration();
                    }
                }
            }
        }
        return (int) ((jDuration * fFloatValue) / 100.0f);
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter, X.InterfaceC1076310e0Q
    public final void onMove(MotionEvent motionEvent) {
        IPinchViewModel iPinchViewModel = this.A;
        if (iPinchViewModel != null && iPinchViewModel.XA0()) {
            return;
        }
        super.onMove(motionEvent);
    }

    public final C1655780t53 d0(int i) {
        InterfaceC1657860t8P interfaceC1657860t8P;
        C1655780t53 c1655780t53X50;
        Aweme aweme = this.k;
        if (aweme == null || (interfaceC1657860t8P = this.o) == null || (c1655780t53X50 = interfaceC1657860t8P.X50(i, aweme)) == null) {
            return new C1655780t53();
        }
        return c1655780t53X50;
    }

    public void m0(boolean z) {
        if (z) {
            this.I = true;
        } else {
            QExecutor.INSTANCE.main().postDelayed(new Runnable() { // from class: X.0t8Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.I = false;
                }
            }, 150L);
        }
    }

    @Override // X.InterfaceC1657930t8W
    public final int LJJIII(int i) {
        InterfaceC1657860t8P interfaceC1657860t8P;
        List<Aweme> listMG;
        int i2 = d0(i).LIZ;
        int i3 = d0(i).LIZIZ;
        Aweme aweme = this.k;
        if (aweme == null || (interfaceC1657860t8P = this.o) == null || (listMG = interfaceC1657860t8P.MG(aweme)) == null || i2 < 0 || i2 >= listMG.size()) {
            return 1;
        }
        Aweme aweme2 = listMG.get(i2);
        if (C21629519e6.LJJJIL(aweme2) && !C1660490tCe.LJIIL(aweme2, i3)) {
            return 1;
        }
        return 0;
    }

    @Override // X.C818380Vwn
    public final void T(VideoItemParams videoItemParams) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Fragment fragmentP;
        super.T(videoItemParams);
        C1657890t8S c1657890t8S = null;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null && fragmentP.isAdded() && fragmentP.getActivity() != null) {
            c1657890t8S = (C1657890t8S) ViewModelProviders.of(fragmentP).get(C1657890t8S.class);
        }
        this.H = c1657890t8S;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public final void Y(boolean z) {
        FragmentActivity activity;
        if (this.v == z) {
            return;
        }
        this.v = z;
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "slides_gallery");
        if (this.z) {
            cleanModeCommand.LIZ();
            cleanModeCommand.LIZLLL();
            cleanModeCommand.LJII |= 16;
        }
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        Fragment fragment = this.c;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        cleanModeService.toggleCleanMode(activity, this.h, cleanModeCommand);
    }

    @Override // X.C818380Vwn
    public void bind(VideoItemParams videoItemParams) throws JSONException {
        C09CC c09cc = new C09CC() { // from class: X.0mPO
            @Override // X.C09CC
            public final InterfaceC1399020mOv getSeekbarPlayerModel() {
                return this.a.videoItemParams.getSeekbarPlayerModel();
            }

            @Override // X.C09CC
            public final OISeekbarModel getSeekbarModel() {
                if (C21629519e6.LJJJIL(this.a.videoItemParams.getAweme())) {
                    final BaseStoryProgressPresenter baseStoryProgressPresenter = this.a;
                    return new OISeekbarModel() { // from class: X.0mPN
                        @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
                        public final C2327008xN LIZJ() {
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
                        public final boolean LJFF() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
                        public final boolean LJI() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
                        public final String getSourceId() {
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
                        public final Pair<Integer, Integer> LIZ() {
                            return OISeekbarModel.DefaultImpls.videoThumbSize(this);
                        }

                        @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
                        public final long duration() {
                            return C1656890t6q.LIZ.LIZIZ(baseStoryProgressPresenter.videoItemParams.getAweme());
                        }
                    };
                }
                OISeekbarModel seekbarModel = this.a.videoItemParams.getSeekbarModel();
                Intrinsics.checkNotNullExpressionValue(seekbarModel, "getSeekbarModel(...)");
                return seekbarModel;
            }
        };
        C1681930tlE c1681930tlE = this.r;
        if (c1681930tlE != null) {
            OISeekbarModel model = c09cc.getSeekbarModel();
            InterfaceC1399020mOv seekbarPlayerModel = c09cc.getSeekbarPlayerModel();
            Intrinsics.checkNotNullParameter(model, "model");
            EventBusWrapper.register(c1681930tlE);
            c1681930tlE.LIZIZ = new C1657960t8Z(model, seekbarPlayerModel);
            c1681930tlE.LIZ.unbind(OSeekbarContainerUIModule.class);
            c1681930tlE.LIZ.bind(OSeekbarContainerUIModule.class, c1681930tlE.LIZIZ);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStopTrackingTouchEvent(C1028270ckw event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = event.LIZIZ;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (!TextUtils.equals(aid, aid2)) {
            return;
        }
        i0(event);
    }

    public final void f0(C1028270ckw stopTrackEvent) {
        Intrinsics.checkNotNullParameter(stopTrackEvent, "stopTrackEvent");
        if (C21629519e6.LJJJIL(this.j)) {
            String aid = null;
            if (!PhotosService.LIZIZ.LJIJ(this.j, true)) {
                InterfaceC1657860t8P interfaceC1657860t8P = this.o;
                if (interfaceC1657860t8P != null) {
                    Aweme aweme = this.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    interfaceC1657860t8P.Rm0((float) stopTrackEvent.LIZ, -1, aid);
                    return;
                }
                return;
            }
            int iLIZ = C1656890t6q.LIZ(C1656890t6q.LIZ, this.j);
            float f = 100.0f / iLIZ;
            int iFloor = (int) Math.floor(stopTrackEvent.LIZ / f);
            float f2 = ((((int) stopTrackEvent.LIZ) - (iFloor * f)) / f) * 100.0f;
            if (iFloor == iLIZ) {
                iFloor--;
                f2 = 99.0f;
            }
            InterfaceC1657860t8P interfaceC1657860t8P2 = this.o;
            if (interfaceC1657860t8P2 == null) {
                return;
            }
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            interfaceC1657860t8P2.Rm0(f2, iFloor, aid);
        }
    }

    @Override // X.C818380Vwn
    public void initView(View rootView) {
        FragmentActivity activity;
        C1681930tlE c1681930tlE;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f9278m = (StoryListProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.progress_bar);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        StoryListProgressBar storyListProgressBar = this.f9278m;
        if (storyListProgressBar != null) {
            storyListProgressBar.setMaskView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        Fragment fragment = this.c;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        this.A = feedPinchService.getPinchViewModel(activity, this.h);
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1659250tAe c1659250tAe = new C1659250tAe(context);
        this.n = c1659250tAe;
        c1659250tAe.setVisibility(8);
        C1659250tAe c1659250tAe2 = this.n;
        if (c1659250tAe2 != null) {
            c1659250tAe2.d.setVisibility(8);
            c1659250tAe2.g.setVisibility(8);
        }
        C1659250tAe c1659250tAe3 = this.n;
        if (c1659250tAe3 != null) {
            c1659250tAe3.setGalleryLayoutListener(this);
        }
        C1659250tAe c1659250tAe4 = this.n;
        if (c1659250tAe4 != null) {
            c1659250tAe4.setPreviewDataCallback(this);
        }
        StoryListProgressBar storyListProgressBar2 = this.f9278m;
        if (storyListProgressBar2 != null) {
            storyListProgressBar2.setProgressBarGestureListener((InterfaceC1076330e0S) this);
        }
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.y91);
        int i = C14HE.LJIIL;
        X(Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ));
        Context context2 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0W7K c0w7k = new C0W7K(context2);
        this.q = c0w7k;
        if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
            c1681930tlE = new C1681930tlE(c0w7k, this.h, 2);
        } else {
            c1681930tlE = new C1681930tlE(c0w7k, null, 6);
        }
        this.r = c1681930tlE;
        C0W7K c0w7k2 = this.q;
        if (c0w7k2 != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0w7k2, layoutParams);
        }
        C0W7K c0w7k3 = this.q;
        if (c0w7k3 != null) {
            c0w7k3.setVisibility(8);
        }
        C0W7K c0w7k4 = this.q;
        if (c0w7k4 != null) {
            c0w7k4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0EeG
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFocusChangeListener: hasFocus ");
                    sb.append(z);
                    sb.append(' ');
                    sb.append(view);
                    ALog.e("StoryProgressPtr", StringBuilderCache.release(sb));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n0(com.ss.android.ugc.aweme.feed.model.VideoItemParams r10) {
        /*
            r9 = this;
            X.0t8P r0 = r9.o
            r8 = 0
            if (r0 != 0) goto L19
            if (r10 == 0) goto Ld3
            androidx.fragment.app.Fragment r2 = r10.fragment
            if (r2 == 0) goto Ld3
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r1 = r0.getFamiliarStoryService()
            java.lang.String r0 = r9.h
            X.0t8P r0 = r1.LJIIL(r2, r2, r0)
        L17:
            r9.o = r0
        L19:
            if (r10 == 0) goto L81
            java.lang.String r7 = r9.h
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r10.getAweme()
            X.0t8P r6 = r9.o
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r5 = r9.A
            boolean r0 = X.C0LPM.LIZIZ(r1)
            r2 = 1
            java.lang.String r3 = "FamiliarFeed"
            r4 = 0
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            boolean r0 = r0.isFeedMixAggregatedEnabled(r7, r1)
            if (r0 == 0) goto L82
            if (r6 == 0) goto L46
            if (r1 == 0) goto L3f
            java.lang.String r8 = r1.getStoryWrappedAwemeId()
        L3f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.Y01(r8)
            if (r0 == 0) goto L46
            r4 = 1
        L46:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " check MultiProgressBarMode isMix: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r3, r0)
        L59:
            if (r4 == 0) goto L81
        L5b:
            X.0tB6 r0 = r10.mFeedContext
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            if (r0 == 0) goto L81
            int r1 = r10.LJIJ()
            int r0 = r0.getCurrentPosition()
            if (r1 != r0) goto L81
            java.lang.String r1 = "StoryProgressPtr"
            java.lang.String r0 = " onBind Current, set Seekbar"
            com.ss.android.agilelogger.ALog.e(r1, r0)
            r9.y = r2
            X.0t8S r1 = r9.H
            if (r1 == 0) goto L81
            X.0t8o r0 = r9.K
            r1.Yk1(r0)
        L81:
            return
        L82:
            if (r6 == 0) goto L90
            if (r1 == 0) goto L8a
            java.lang.String r8 = r1.getStoryWrappedAwemeId()
        L8a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.Y01(r8)
            if (r0 != 0) goto L9e
        L90:
            if (r1 == 0) goto La4
            boolean r0 = r1.isStory()
            if (r0 != r2) goto La4
            boolean r0 = X.C21629519e6.LJJJIL(r1)
            if (r0 != 0) goto La4
        L9e:
            java.lang.String r0 = " check MultiProgerssBarMode isStory: true"
            com.ss.android.agilelogger.ALog.e(r3, r0)
            goto L5b
        La4:
            if (r5 == 0) goto Lbf
            boolean r0 = r5.Eg1()
            if (r0 == r2) goto Lb2
            boolean r0 = r5.XA0()
            if (r0 != r2) goto Lbf
        Lb2:
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r0 = r0.getFamiliarStoryService()
            boolean r0 = r0.showStoryProgressStyleInPinchView(r1)
            if (r0 == 0) goto Lbf
            r4 = 1
        Lbf:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " check MultiProgerssBarMode isPinch: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r3, r0)
            goto L59
        Ld3:
            r0 = r8
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter.n0(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter, X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        IPinchViewModel iPinchViewModel;
        IPinchViewModel iPinchViewModel2;
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<C2337008yz> nextLiveData;
        QLiveData<String> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Integer> qLiveData3;
        QLiveData<C1690660tzJ> qLiveData4;
        QLiveData<C1690660tzJ> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData6 = feedItemFragmentVM.R4) != null) {
            qLiveData6.observe(fragment, new AObjectS166S0100000_29(this, 109));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData5 = feedItemFragmentVM2.L4) != null) {
            qLiveData5.observe(fragment, new AObserverS263S0100000_33(this, 82));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData4 = feedItemFragmentVM3.K4) != null) {
            qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, 83));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData3 = c1655810t56.z) != null) {
            qLiveData3.observe(fragment, new AObserverS249S0100000_19(this, 15));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null && (qLiveData2 = c1655810t562.x) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 84));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.e;
        if (feedItemFragmentVM4 != null && (qLiveData = feedItemFragmentVM4.k) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 85));
        }
        C1681930tlE c1681930tlE = this.r;
        if (c1681930tlE != null && (c2337208z1LIZIZ = c1681930tlE.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.a) != null) {
            nextLiveData.observe(fragment, new C2278708pa(new ALambdaS506S0200000_33(this, fragment, 14)));
        }
        if (C2319041FjH.LIZIZ.LJIILL(null, this.j) && (iPinchViewModel2 = this.A) != null) {
            iPinchViewModel2.TI0(fragment, new AObjectS170S0100000_33(this, 118));
        }
        if (VideoPinchScaleServiceImpl.LIZLLL().LIZJ() && (iPinchViewModel = this.A) != null) {
            iPinchViewModel.kk1(fragment, new AObjectS166S0100000_29(this, 110));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x014d  */
    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter.Z(android.view.MotionEvent):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:0|2|(1:84)(1:10)|11|(1:13)(1:83)|14|(1:16)(1:82)|17|(1:19)(1:81)|20|(1:22)(1:80)|23|(1:25)(1:79)|26|(8:28|(1:32)|33|(1:35)|36|(1:40)|41|(1:45))|46|(3:48|(1:50)(1:77)|51)(1:78)|52|(1:54)(1:76)|55|(12:73|(0)|67|(1:71)|72|94|85|(1:87)|88|91|92|93)(1:59)|60|(1:66)|67|(2:69|71)|72|94|85|(0)|88|91|92|93) */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01bd, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01be, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.con7.pro35.pre.fam29", "gseap", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k0(X.C1681930tlE r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter.k0(X.0tlE):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0(float r11, int r12, boolean r13) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.j
            r3 = 0
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto L32
            int r0 = r0.getDuration()
            long r1 = (long) r0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L32
            long r3 = r10.f9277J
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.j
            long r7 = X.C1659560tB9.LIZ(r0)
            r10.f9277J = r1
        L23:
            com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar r4 = r10.f9278m
            if (r4 == 0) goto L31
            double r2 = (double) r11
            r0 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r2 = r2 / r0
            float r6 = (float) r2
            r9 = r13
            r5 = r12
            r4.LJ(r5, r6, r7, r9)
        L31:
            return
        L32:
            r7 = 300(0x12c, double:1.48E-321)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter.o0(float, int, boolean):void");
    }
}
