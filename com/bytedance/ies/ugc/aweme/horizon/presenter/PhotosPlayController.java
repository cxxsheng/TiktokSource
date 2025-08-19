package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.AbstractC1660530tCi;
import X.C0BRW;
import X.C1659180tAX;
import X.C1660260tCH;
import X.C1660540tCj;
import X.C1660830tDC;
import X.C1664430tJ0;
import X.C1IUN;
import X.InterfaceC1659940tBl;
import X.InterfaceC1660360tCR;
import X.InterfaceC1660960tDP;
import X.InterfaceC1661570tEO;
import X.InterfaceC1662040tF9;
import X.InterfaceC1662160tFL;
import X.InterfaceC20076613aD;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosPlayController extends DefaultPlayController {
    public boolean A;
    public final Function0<Boolean> B;
    public final CommonHorizonParams w;
    public final PhotosProgressController x;
    public final CommonHorizonItemViewModel y;
    public final C1660830tDC z;

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, X.InterfaceC1660310tCM
    public final String getTag() {
        return "PhotosPlayController";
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
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.pause();
        }
        super.pauseLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void restartLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.start(false);
        }
        super.restartLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void resumeLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.start(false);
        }
        super.resumeLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void startSingleLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.start(false);
        }
        super.startSingleLoop();
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void stopLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.pause();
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

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final boolean LJIILJJIL() {
        if (LJI() && this.d.dl1()) {
            return true;
        }
        return false;
    }

    public final InterfaceC1661570tEO LJIIZILJ() {
        Function0<? extends InterfaceC1661570tEO> function0;
        C1660830tDC c1660830tDC = this.z;
        if (c1660830tDC != null && (function0 = c1660830tDC.a) != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final boolean LIZIZ() {
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660360tCR interfaceC1660360tCR = this.w.LJJ;
        if (interfaceC1660360tCR != null && (horizonProgressEnable = interfaceC1660360tCR.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkTaskEnable()) {
            return false;
        }
        if (LJIIIIZZ() || !this.d.al1()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final boolean LIZJ() {
        IPlayerContext playerContext;
        AbstractC1660530tCi abstractC1660530tCi;
        if (this.w.getAweme() == null) {
            return true;
        }
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = this.w.LIZ("shouldFillEmptyProgress");
        if ((!(interfaceC1659940tBlLIZ instanceof C1660540tCj) || (abstractC1660530tCi = (AbstractC1660530tCi) interfaceC1659940tBlLIZ) == null || ((Boolean) abstractC1660530tCi.LIZ).booleanValue()) && (playerContext = this.w.getPlayerContext()) != null && !playerContext.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, com.bytedance.android.horizon.base.IPlayController
    public final void initialLoop() {
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.LIZJ(this.y.getCurrentPosition(), 100.0f);
        }
        this.x.lC(100.0f, 100.0f, false, 300L, this.d.getCurrentPosition());
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final boolean LIZ() {
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660360tCR interfaceC1660360tCR = this.w.LJJ;
        if ((interfaceC1660360tCR != null && (horizonProgressEnable = interfaceC1660360tCR.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkTaskEnable()) || FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator(this.w.getFragment()) || this.d.dl1() || !this.x.h.LJI || this.y.d) {
            return false;
        }
        return this.d.f;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final void LJIIJJI(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        if (!this.A) {
            super.LJIIJJI(videoId);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController
    public final void LJIIL(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        if (!this.A) {
            super.LJIIL(videoId);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, X.InterfaceC1660580tCn
    public final void onSelected(boolean z) {
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.select(z);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, X.InterfaceC1660580tCn
    public final void bind(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.bind(model);
        this.x.Qo();
        this.d.f = this.w.LIZIZ().LJII;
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
        InterfaceC1661570tEO interfaceC1661570tEOLJIIZILJ = LJIIZILJ();
        if (interfaceC1661570tEOLJIIZILJ != null) {
            interfaceC1661570tEOLJIIZILJ.start(z);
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
    public PhotosPlayController(CommonHorizonParams params) {
        Object objCreateFailure;
        InterfaceC1660360tCR interfaceC1660360tCR;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.w = params;
        this.x = new PhotosProgressController(params, this.g);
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
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.pho59", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.z = (C1660830tDC) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.B = new ALambdaS864S0100000_33(this, 67);
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        float f;
        long jLIZLLL;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onPageSelected");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "checkVideoClipPlayable", Boolean.valueOf(LIZIZ()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "checkPhotoClipPlayable", Boolean.valueOf(LIZ()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "isStopByDrag", Boolean.valueOf(this.d.dl1()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "progressController.isPaused", Boolean.valueOf(this.x.h.LJII));
        c1664430tJ0LIZ.LIZLLL();
        if (LJI()) {
            if (LIZIZ()) {
                if (this.d.dl1()) {
                    this.x.lC(0.0f, 0.0f, this.d.dl1(), 300L, getCurrentPosition());
                }
                LJIILL(0L, false, true, true);
            } else {
                if (this.d.dl1()) {
                    this.x.stop(true);
                }
                this.x.lC(100.0f, 0.0f, this.d.dl1(), 300L, getCurrentPosition());
            }
            this.y.d = false;
            return;
        }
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
                LJIILL(jLIZLLL, false, true, true);
            }
        } else {
            if (this.d.dl1()) {
                this.x.stop(true);
            }
            PhotosProgressController photosProgressController = this.x;
            int currentPosition = getCurrentPosition();
            if (LIZJ()) {
                f = 0.0f;
            } else {
                f = 100.0f;
            }
            photosProgressController.lC(100.0f, f, this.d.dl1(), 300L, currentPosition);
        }
        this.y.d = false;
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
        String key;
        HorizonPagerAdapter.Holder currentViewHolder;
        HorizonStruct horizonStructYk1;
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        if (LJI()) {
            boolean z4 = true;
            if (!FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator(this.w.getFragment())) {
                z4 = true ^ this.d.f;
            }
            this.A = z4;
            if (z4) {
                this.x.lC(100.0f, 100.0f, false, 300L, getCurrentPosition());
            }
            HorizonItemViewModel horizonItemViewModel = this.y.h;
            if (horizonItemViewModel == null || (horizonStructYk1 = horizonItemViewModel.Yk1()) == null || (videoModel = horizonStructYk1.getVideoModel()) == null || (interfaceC20076613aDLIZ = videoModel.LIZ()) == null || (key = interfaceC20076613aDLIZ.getKey()) == null) {
                key = "";
            }
            this.i = key;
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
