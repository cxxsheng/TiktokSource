package com.bytedance.ies.ugc.aweme.horizon.presenter.slides;

import X.C0BRW;
import X.C145500aI;
import X.C1659180tAX;
import X.C1660260tCH;
import X.C1660490tCe;
import X.C1660830tDC;
import X.C1662030tF8;
import X.C1664430tJ0;
import X.C1IUN;
import X.InterfaceC1660360tCR;
import X.InterfaceC1660960tDP;
import X.InterfaceC1661570tEO;
import X.InterfaceC1662040tF9;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public class SlidesPlayController extends DefaultPlayController {
    public final C1662030tF8 A;
    public final Function0<Boolean> B;
    public final Lazy C;
    public final CommonHorizonParams w;
    public final SlidesProgressController x;
    public final CommonHorizonItemViewModel y;
    public final C1660830tDC z;

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, X.InterfaceC1660310tCM
    public final String getTag() {
        return "SlidesPlayController";
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final InterfaceC1662040tF9 LJ() {
        return this.x;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final Function0<Boolean> LJII() {
        return this.B;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, X.InterfaceC1660580tCn
    public final long MA() {
        return this.w.LIZIZ().LJIILIIL;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void pauseLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
        if (interfaceC1661570tEOLJIJ != null) {
            interfaceC1661570tEOLJIJ.pause();
        }
        super.pauseLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void resumeLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
        if (interfaceC1661570tEOLJIJ != null) {
            interfaceC1661570tEOLJIJ.start(false);
        }
        super.resumeLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void startSingleLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
        if (interfaceC1661570tEOLJIJ != null) {
            interfaceC1661570tEOLJIJ.start(false);
        }
        super.startSingleLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void stopLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
        if (interfaceC1661570tEOLJIJ != null) {
            interfaceC1661570tEOLJIJ.pause();
        }
        super.stopLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final long LJFF() {
        IPlayerContext playerContext = this.w.getPlayerContext();
        if (playerContext != null && playerContext.isInFastSpeedMode()) {
            return 0L;
        }
        return super.LJFF();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final boolean LJIIIIZZ() {
        IPlayerContext playerContext = this.w.getPlayerContext();
        if (playerContext == null || !playerContext.isPlaying()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIZILJ() {
        if (FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator(this.w.getFragment())) {
            return true;
        }
        return !this.d.f;
    }

    public final InterfaceC1661570tEO LJIJ() {
        Function0<? extends InterfaceC1661570tEO> function0;
        C1660830tDC c1660830tDC = this.z;
        if (c1660830tDC != null && (function0 = c1660830tDC.a) != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void restartLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
        if (interfaceC1661570tEOLJIJ != null) {
            interfaceC1661570tEOLJIJ.start(false);
        }
        super.restartLoop();
        if (this.d.f) {
            this.x.LJ();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final boolean LIZ() {
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660360tCR interfaceC1660360tCR = this.w.LJJ;
        if ((interfaceC1660360tCR != null && (horizonProgressEnable = interfaceC1660360tCR.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkTaskEnable()) || FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator(this.w.getFragment()) || this.d.dl1() || this.y.d) {
            return false;
        }
        return this.d.f;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final boolean LIZIZ() {
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660360tCR interfaceC1660360tCR = this.w.LJJ;
        if (interfaceC1660360tCR != null && (horizonProgressEnable = interfaceC1660360tCR.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkTaskEnable()) {
            return false;
        }
        if (LJIIIIZZ()) {
            return true;
        }
        IPinchViewModel iPinchViewModel = (IPinchViewModel) this.C.getValue();
        if ((iPinchViewModel != null && iPinchViewModel.s30()) || !this.d.al1()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final long LIZLLL() {
        return (long) (((long) (ABManager.getInstance().getFloatValue(true, "familiar_slides_auto_slide_duration", 31744, 1.8f) * 1000)) / RangesKt___RangesKt.coerceAtLeast(this.c, 1.0f));
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void initialLoop() {
        C1660260tCH.LIZ(this, "initialLoop").LIZLLL();
        if (C1660490tCe.LJIIL(this.w.getAweme(), this.y.getCurrentPosition())) {
            InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
            if (interfaceC1661570tEOLJIJ != null) {
                interfaceC1661570tEOLJIJ.LIZJ(this.y.getCurrentPosition(), 0.0f);
            }
            if (this.e.s == 0) {
                this.x.lC(0.0f, 0.0f, false, 300L, this.d.getCurrentPosition());
                return;
            }
            this.x.mQ((this.e.s / this.x.LIZ(0L, true)) * 100, this.d.getCurrentPosition());
            return;
        }
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ2 = LJIJ();
        if (interfaceC1661570tEOLJIJ2 != null) {
            interfaceC1661570tEOLJIJ2.LIZJ(this.y.getCurrentPosition(), 100.0f);
        }
        this.x.lC(100.0f, 100.0f, false, 300L, this.d.getCurrentPosition());
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final void LJIIIZ(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        super.LJIIIZ(videoId);
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final void LJIIL(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        if (LJIIZILJ()) {
            return;
        }
        super.LJIIL(videoId);
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, X.InterfaceC1660580tCn
    public final void onSelected(boolean z) {
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
        if (interfaceC1661570tEOLJIJ != null) {
            interfaceC1661570tEOLJIJ.select(z);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, X.InterfaceC1660580tCn
    public final void bind(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.bind(model);
        this.d.f = true;
        this.x.Qo();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public void LJIIJJI(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        if (LJIIZILJ()) {
            return;
        }
        C1662030tF8 c1662030tF8 = this.A;
        if (c1662030tF8 != null && c1662030tF8.q == 5 && Intrinsics.areEqual(this.i, videoId) && LJI() && Intrinsics.areEqual(this.A.h.getValue(), videoId) && C145500aI.LIZ) {
            this.x.stop(false);
        }
        super.LJIIJJI(videoId);
        if (Intrinsics.areEqual(this.i, videoId)) {
            LJI();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void startLoop(boolean z) {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "startLoop");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "reset", Boolean.valueOf(z));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "auto_play_enable", Boolean.valueOf(this.d.f));
        c1664430tJ0LIZ.LIZLLL();
        if (z) {
            IPlayController.DefaultImpls.reset$default(this, 0, 0L, 2, null);
        }
        InterfaceC1661570tEO interfaceC1661570tEOLJIJ = LJIJ();
        if (interfaceC1661570tEOLJIJ != null) {
            interfaceC1661570tEOLJIJ.start(z);
        }
        if (LJI()) {
            this.d.fl1(false);
            LJIILL(LIZLLL(), true, false, false);
            return;
        }
        HorizonItemViewModel horizonItemViewModel = this.d;
        if (horizonItemViewModel.f) {
            horizonItemViewModel.fl1(false);
            LJIILL(LIZLLL(), true, true, false);
        } else {
            this.x.lC(100.0f, 100.0f, false, 300L, horizonItemViewModel.getCurrentPosition());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesPlayController(CommonHorizonParams params) {
        Object objCreateFailure;
        Object objCreateFailure2;
        InterfaceC1660360tCR interfaceC1660360tCR;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.w = params;
        this.x = new SlidesProgressController(params, this.g);
        CommonHorizonItemViewModel commonHorizonItemViewModelLIZ = C1659180tAX.LIZ(this, params);
        if (commonHorizonItemViewModelLIZ == null && ((interfaceC1660360tCR = params.LJJ) == null || (commonHorizonItemViewModelLIZ = interfaceC1660360tCR.LIZJ()) == null)) {
            commonHorizonItemViewModelLIZ = new CommonHorizonItemViewModel();
        }
        this.y = commonHorizonItemViewModelLIZ;
        try {
            String name = C1660830tDC.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strConcat = name.concat(getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strConcat, (Class<Object>) C1660830tDC.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strConcat, (Class<Object>) C1660830tDC.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.sli.sli37", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.z = (C1660830tDC) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        CommonHorizonParams commonHorizonParams = this.w;
        try {
            String name2 = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "viewModelClass.java.name");
            String strConcat2 = name2.concat(getUniqueKey());
            C0BRW c0brw2 = new C0BRW();
            LifecycleOwner lifecycleOwner3 = commonHorizonParams.LIZ;
            Fragment fragment2 = (Fragment) (lifecycleOwner3 instanceof Fragment ? lifecycleOwner3 : null);
            if (fragment2 == null || (objCreateFailure2 = ViewModelProviders.of(fragment2, c0brw2).get(strConcat2, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner4 = commonHorizonParams.LIZ;
                FragmentActivity fragmentActivity2 = (FragmentActivity) (lifecycleOwner4 instanceof FragmentActivity ? lifecycleOwner4 : null);
                if (fragmentActivity2 != null) {
                    objCreateFailure2 = ViewModelProviders.of(fragmentActivity2, c0brw2).get(strConcat2, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure2 = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.hor.pre.sli.sli37", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        this.A = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure2) ? null : objCreateFailure2));
        this.B = new ALambdaS864S0100000_33(this, 69);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 70));
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        float f;
        long jLIZLLL;
        if (this.d.f && !this.y.d && getCurrentPosition() == 0) {
            this.x.LJ();
        }
        if (LJI()) {
            C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onPageSelected");
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "checkVideoClipPlayable", Boolean.valueOf(LIZIZ()));
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "isStopByDrag", Boolean.valueOf(this.d.dl1()));
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "progressController.isPaused", Boolean.valueOf(this.x.h.LJII));
            c1664430tJ0LIZ.LIZLLL();
            if (LIZIZ()) {
                if (this.d.al1()) {
                    this.x.stop(false);
                    if (this.e.s == 0) {
                        this.x.lC(0.0f, 1.0f, this.d.dl1(), 0L, getCurrentPosition());
                    }
                }
                ALog.i("horizon_video", "slidesPlayController handleDynamicClipOnPageSelected startPlay() call");
                LJIILL(0L, false, true, true);
            } else {
                if (this.d.al1()) {
                    this.x.stop(false);
                }
                if (this.e.s == 0) {
                    this.x.lC(100.0f, 1.0f, this.d.dl1(), 300L, getCurrentPosition());
                }
            }
            this.e.r = false;
            this.y.d = false;
            return;
        }
        C1664430tJ0 c1664430tJ0LIZ2 = C1660260tCH.LIZ(this, "onPageSelected");
        C1664430tJ0.LIZ(c1664430tJ0LIZ2, "checkVideoClipPlayable", Boolean.valueOf(LIZIZ()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ2, "isStopByDrag", Boolean.valueOf(this.d.dl1()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ2, "progressController.isPaused", Boolean.valueOf(this.x.h.LJII));
        c1664430tJ0LIZ2.LJ(ChainLogScopeType.BEGIN);
        if (LIZ()) {
            if (this.x.h.LJII && (this.w.LIZIZ().LJIJJ || !LJIIIIZZ())) {
                this.x.reset();
                this.x.lC(0.0f, 0.0f, false, 300L, getCurrentPosition());
            } else {
                if (getCurrentPosition() != 0) {
                    this.d.getClass();
                    jLIZLLL = LIZLLL() + LJFF();
                } else {
                    jLIZLLL = LIZLLL();
                }
                this.d.fl1(false);
                ALog.i("horizon_video", "slidesPlayController handlePhotoClipOnPageSelected startPlay() call");
                LJIILL(jLIZLLL, false, true, true);
            }
        } else {
            if (this.d.dl1()) {
                this.x.stop(false);
            }
            SlidesProgressController slidesProgressController = this.x;
            int currentPosition = getCurrentPosition();
            if (LIZJ()) {
                f = 0.0f;
            } else {
                f = 100.0f;
            }
            slidesProgressController.lC(100.0f, f, this.d.dl1(), 300L, currentPosition);
        }
        this.e.r = false;
        this.y.d = false;
        c1664430tJ0LIZ2.LIZJ();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void seek(float f, boolean z) {
        super.seek(f, z);
        this.e.o.LJI(Float.valueOf(f));
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final void LJIIJ(float f, long j, float f2) {
        ICommonHorizonViewPresenter iCommonHorizonViewPresenter;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            this.x.lC(f, f2, false, j, getCurrentPosition());
            if (f == 100.0f) {
                InterfaceC1660360tCR interfaceC1660360tCR = this.w.LJJ;
                IHorizonViewPresenter iHorizonViewPresenterLJFF = null;
                if (interfaceC1660360tCR != null) {
                    iHorizonViewPresenterLJFF = interfaceC1660360tCR.LJFF();
                }
                if ((iHorizonViewPresenterLJFF instanceof ICommonHorizonViewPresenter) && (iCommonHorizonViewPresenter = (ICommonHorizonViewPresenter) iHorizonViewPresenterLJFF) != null) {
                    iCommonHorizonViewPresenter.onClipProgressFull(getCurrentPosition());
                }
                if (!LJIILJJIL() && this.g.checkTaskEnable()) {
                    InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
                    if (interfaceC1660960tDPLJIILIIL != null) {
                        interfaceC1660960tDPLJIILIIL.LIZLLL();
                    }
                    this.x.vi();
                } else if (LJIILJJIL()) {
                    this.x.ky();
                }
            }
        } finally {
            C1IUN.LIZJ.LLLIL(this.w.getFragment(), SystemClock.uptimeMillis() - jUptimeMillis, jUptimeMillis);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final void LJIILL(long j, boolean z, boolean z2, boolean z3) {
        HorizonPagerAdapter.Holder currentViewHolder;
        if (LJI()) {
            if (LJIIZILJ()) {
                this.x.lC(100.0f, 100.0f, false, 300L, getCurrentPosition());
            }
            String strZk1 = this.d.Zk1();
            Intrinsics.checkNotNullParameter(strZk1, "<set-?>");
            this.i = strZk1;
            InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
            if (interfaceC1660960tDPLJIILIIL != null) {
                ICommonHorizonView commonHorizonView = this.w.getCommonHorizonView();
                if (commonHorizonView != null) {
                    currentViewHolder = commonHorizonView.getCurrentViewHolder();
                } else {
                    currentViewHolder = null;
                }
                interfaceC1660960tDPLJIILIIL.LJIILL(currentViewHolder);
                return;
            }
            return;
        }
        this.x.vu(true, j, z, z2, false, 0.0f);
    }
}
