package com.bytedance.ies.ugc.aweme.horizon.presenter.slides;

import X.AbstractC1662070tFC;
import X.C0BRW;
import X.C1659180tAX;
import X.C1660260tCH;
import X.C1660490tCe;
import X.C1660830tDC;
import X.C1662000tF5;
import X.C1662020tF7;
import X.C1662030tF8;
import X.C1662050tFA;
import X.C1662060tFB;
import X.C1664430tJ0;
import X.C1664950tJq;
import X.C1690690tzM;
import X.C21629519e6;
import X.InterfaceC1660360tCR;
import X.InterfaceC1661340tE1;
import X.InterfaceC1661570tEO;
import X.InterfaceC1662160tFL;
import X.InterfaceC20076613aD;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesProgressController extends C1662000tF5 {

    /* renamed from: m, reason: collision with root package name */
    public final CommonHorizonParams f7712m;
    public final CommonHorizonItemViewModel n;
    public final C1662030tF8 o;
    public boolean p;
    public AbstractC1662070tFC q;
    public C1662020tF7 r;
    public C1662060tFB s;

    /* renamed from: t, reason: collision with root package name */
    public final IPlayerManager f7713t;
    public float u;
    public final C1660830tDC v;

    @Override // X.C1662000tF5
    public final boolean LIZJ() {
        return C1664950tJq.LJIIIZ(this.f7712m.getAweme());
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void unBind() {
        super.unBind();
        AbstractC1662070tFC abstractC1662070tFC = this.q;
        if (abstractC1662070tFC != null) {
            abstractC1662070tFC.unbind();
        }
    }

    @Override // X.C1662000tF5
    public final boolean LIZIZ() {
        IPlayerContext playerContext = this.f7712m.getPlayerContext();
        if (playerContext != null && playerContext.isInFastSpeedMode()) {
            return false;
        }
        return !this.p;
    }

    public final void LJ() {
        long jLLIILZL;
        float f;
        Music music;
        int duration;
        AbstractC1662070tFC abstractC1662070tFC = this.q;
        if (abstractC1662070tFC != null && abstractC1662070tFC.LLIIZ()) {
            Aweme aweme = this.f7712m.getAweme();
            if (C1660490tCe.LJIIJJI(aweme) && aweme != null && aweme.isSlidesBeat == 1) {
                AbstractC1662070tFC abstractC1662070tFC2 = this.q;
                if (abstractC1662070tFC2 != null) {
                    jLLIILZL = abstractC1662070tFC2.LLIILZL();
                } else {
                    jLLIILZL = 0;
                }
                Aweme aweme2 = this.f7712m.getAweme();
                if (aweme2 != null && (music = aweme2.getMusic()) != null && (duration = music.getDuration()) > 0) {
                    f = jLLIILZL / (duration * 1000);
                } else {
                    f = 0.0f;
                }
                float f2 = f * 100;
                IPlayerManager iPlayerManager = this.f7713t;
                if (iPlayerManager != null) {
                    iPlayerManager.seek(f2);
                }
            }
        }
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void LLJLL() {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "initProgress");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "seekProgress", Float.valueOf(this.u));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "initialStartTime", Integer.valueOf(this.o.s));
        c1664430tJ0LIZ.LIZLLL();
        if (this.o.s != 0) {
            seek((this.o.s / LIZ(0L, true)) * 100, true);
            return;
        }
        float f = this.u;
        if (f == 0.0f) {
            return;
        }
        this.h.LIZIZ(f, true);
        this.u = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00e9  */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0tFB] */
    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qo() {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.presenter.slides.SlidesProgressController.Qo():void");
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void vi() {
        int clipCount;
        int i;
        IHorizonProgressEnable horizonProgressEnable;
        IHorizonProgressEnable horizonProgressEnable2;
        HorizonView progressCallback;
        InterfaceC1660360tCR interfaceC1660360tCR = this.f7712m.LJJ;
        if (interfaceC1660360tCR != null && (progressCallback = interfaceC1660360tCR.getProgressCallback()) != null) {
            progressCallback.onPlayCompleted(this.n.getCurrentPosition());
        }
        ICommonHorizonView commonHorizonView = this.f7712m.getCommonHorizonView();
        if (commonHorizonView != null) {
            clipCount = commonHorizonView.getClipCount();
        } else {
            clipCount = 0;
        }
        CommonHorizonItemViewModel commonHorizonItemViewModel = this.n;
        HorizonItemViewModel horizonItemViewModel = commonHorizonItemViewModel.h;
        if (horizonItemViewModel != null) {
            i = horizonItemViewModel.c;
        } else {
            i = 0;
        }
        int i2 = i + 1;
        commonHorizonItemViewModel.getClass();
        if (clipCount > 1) {
            InterfaceC1660360tCR interfaceC1660360tCR2 = this.f7712m.LJJ;
            if (interfaceC1660360tCR2 == null || (horizonProgressEnable2 = interfaceC1660360tCR2.getHorizonProgressEnable()) == null || !Intrinsics.areEqual(horizonProgressEnable2.checkNextEnabled(), Boolean.FALSE)) {
                if (LIZLLL(i2, clipCount)) {
                    InterfaceC1660360tCR interfaceC1660360tCR3 = this.f7712m.LJJ;
                    if (interfaceC1660360tCR3 != null && (horizonProgressEnable = interfaceC1660360tCR3.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkRepeatEnabled()) {
                        return;
                    }
                    ICommonHorizonView commonHorizonView2 = this.f7712m.getCommonHorizonView();
                    if (commonHorizonView2 != null) {
                        commonHorizonView2.setCurrentPosition(0, false, 0L);
                    }
                    Aweme aweme = this.f7712m.getAweme();
                    if (aweme == null || !aweme.isAd() || !C21629519e6.LJJJIL(this.f7712m.getAweme())) {
                        return;
                    }
                    FeedRawAdLogServiceImpl.LJLLI().onAdEvent(this.f7712m.getAweme(), "draw_ad", "play", "replay", null);
                    return;
                }
                ICommonHorizonView commonHorizonView3 = this.f7712m.getCommonHorizonView();
                if (commonHorizonView3 == null) {
                    return;
                }
                commonHorizonView3.setCurrentPosition(i2, LIZIZ(), 0L);
            }
        }
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void bind(HorizonModel model) {
        RectListProgressBar rectListProgressBar;
        Intrinsics.checkNotNullParameter(model, "model");
        super.bind(model);
        if (!this.f7712m.LIZIZ().LJJI) {
            return;
        }
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
        if ((interfaceC1661340tE1 instanceof RectListProgressBar) && (rectListProgressBar = (RectListProgressBar) interfaceC1661340tE1) != null) {
            rectListProgressBar.LIZLLL();
        }
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void seek(float f, boolean z) {
        int i;
        super.seek(f, z);
        if (z && (i = this.o.q) != 3 && i != 4) {
            this.u = f;
        }
    }

    @Override // X.C1662000tF5
    public final long LIZ(long j, boolean z) {
        HorizonStruct horizonStructYk1;
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        AbstractC1662070tFC abstractC1662070tFC;
        IPlayerContext playerContext;
        if (!C1660490tCe.LIZLLL(this.n.getCurrentPosition(), this.f7712m.getAweme()) && (abstractC1662070tFC = this.q) != null && abstractC1662070tFC.LLIIZ() && (((playerContext = this.f7712m.getPlayerContext()) != null && playerContext.isPlaying()) || z)) {
            AbstractC1662070tFC abstractC1662070tFC2 = this.q;
            if (abstractC1662070tFC2 != null) {
                return abstractC1662070tFC2.LLIL();
            }
            return j;
        }
        if (!this.n.Yk1()) {
            return j;
        }
        HorizonItemViewModel horizonItemViewModel = this.n.h;
        if (horizonItemViewModel != null && (horizonStructYk1 = horizonItemViewModel.Yk1()) != null && (videoModel = horizonStructYk1.getVideoModel()) != null && (interfaceC20076613aDLIZ = videoModel.LIZ()) != null) {
            return interfaceC20076613aDLIZ.getDuration();
        }
        return 1800L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesProgressController(CommonHorizonParams params, C1662050tFA progressTaskCallback) {
        Object objCreateFailure;
        Object objCreateFailure2;
        InterfaceC1660360tCR interfaceC1660360tCR;
        super(params, progressTaskCallback);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressTaskCallback, "progressTaskCallback");
        this.f7712m = params;
        CommonHorizonItemViewModel commonHorizonItemViewModelLIZ = C1659180tAX.LIZ(this, params);
        if (commonHorizonItemViewModelLIZ == null && ((interfaceC1660360tCR = params.LJJ) == null || (commonHorizonItemViewModelLIZ = interfaceC1660360tCR.LIZJ()) == null)) {
            commonHorizonItemViewModelLIZ = new CommonHorizonItemViewModel();
        }
        this.n = commonHorizonItemViewModelLIZ;
        try {
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strConcat = name.concat(getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strConcat, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strConcat, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.sli.sli30", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.o = c1662030tF8 == null ? new C1662030tF8() : c1662030tF8;
        this.f7713t = C1690690tzM.LIZJ();
        CommonHorizonParams commonHorizonParams = this.f7712m;
        try {
            String name2 = C1660830tDC.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "viewModelClass.java.name");
            String strConcat2 = name2.concat(getUniqueKey());
            C0BRW c0brw2 = new C0BRW();
            LifecycleOwner lifecycleOwner3 = commonHorizonParams.LIZ;
            Fragment fragment2 = (Fragment) (lifecycleOwner3 instanceof Fragment ? lifecycleOwner3 : null);
            if (fragment2 == null || (objCreateFailure2 = ViewModelProviders.of(fragment2, c0brw2).get(strConcat2, (Class<Object>) C1660830tDC.class)) == null) {
                LifecycleOwner lifecycleOwner4 = commonHorizonParams.LIZ;
                FragmentActivity fragmentActivity2 = (FragmentActivity) (lifecycleOwner4 instanceof FragmentActivity ? lifecycleOwner4 : null);
                if (fragmentActivity2 != null) {
                    objCreateFailure2 = ViewModelProviders.of(fragmentActivity2, c0brw2).get(strConcat2, (Class<Object>) C1660830tDC.class);
                } else {
                    objCreateFailure2 = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.hor.pre.sli.sli30", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        this.v = (C1660830tDC) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure2) ? null : objCreateFailure2));
        View rootView = this.f7712m.getRootView();
        RectListProgressBar rectListProgressBar = rootView != null ? (RectListProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kqc) : null;
        if (this.f7712m.LIZIZ().LJJI && rectListProgressBar != null) {
            if (this.f7712m.LIZIZ().LJJJJZ) {
                rectListProgressBar.setClickEnabled(true);
                rectListProgressBar.setOnProgressBarSelected(new ALambdaS917S0100000_33(this, 56));
            }
            rectListProgressBar.LIZLLL();
        }
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void lC(float f, float f2, boolean z, long j, int i) {
        Function0<? extends InterfaceC1661570tEO> function0;
        InterfaceC1661570tEO interfaceC1661570tEOInvoke;
        C1660830tDC c1660830tDC = this.v;
        if (c1660830tDC != null && (function0 = c1660830tDC.a) != null && (interfaceC1661570tEOInvoke = function0.invoke()) != null) {
            this.n.getClass();
            interfaceC1661570tEOInvoke.LIZ(f, z, i, false);
        }
        super.lC(f, f2, z, j, i);
    }
}
