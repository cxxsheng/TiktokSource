package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.C0BRW;
import X.C1659180tAX;
import X.C1660260tCH;
import X.C1660490tCe;
import X.C1660830tDC;
import X.C1662000tF5;
import X.C1662050tFA;
import X.C1664430tJ0;
import X.C1664950tJq;
import X.C21629519e6;
import X.InterfaceC1660360tCR;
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
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosProgressController extends C1662000tF5 {

    /* renamed from: m, reason: collision with root package name */
    public final CommonHorizonParams f7707m;
    public final CommonHorizonItemViewModel n;
    public boolean o;
    public final PhotosMusicBeatsDriver p;
    public final C1660830tDC q;

    @Override // X.C1662000tF5, X.InterfaceC1660310tCM
    public final String getTag() {
        return "PhotosProgressController";
    }

    @Override // X.C1662000tF5
    public final boolean LIZJ() {
        return C1664950tJq.LJIIIZ(this.f7707m.getAweme());
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void unBind() {
        super.unBind();
        this.p.unbind();
    }

    @Override // X.C1662000tF5
    public final boolean LIZIZ() {
        IPlayerContext playerContext = this.f7707m.getPlayerContext();
        if (playerContext != null && playerContext.isInFastSpeedMode()) {
            return false;
        }
        return !this.o;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qo() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig r0 = r0.LIZIZ()
            boolean r0 = r0.LJJJJI
            r2 = 0
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.horizon.api.IPlayerContext r0 = r0.getPlayerContext()
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L9e
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L9e
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L27:
            int r0 = com.im.infra.utils.NullableExtensionsKt.atLeastZeroInt(r0)
            r3 = 1
            if (r0 <= r3) goto L9c
            r1 = 1
        L2f:
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto La0
            boolean r0 = r0.isImageBeat
            if (r0 != r3) goto La0
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L99
            boolean r0 = r0.isAd()
            if (r0 != r3) goto L99
        L49:
            r4.o = r3
            if (r3 == 0) goto La2
            com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver r1 = r4.p
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r1.bind(r0)
            com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver r3 = r4.p
            r0 = 0
            r3.i = r0
            r3.j = r2
            r0 = 0
            r3.k = r0
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.photos.log.PhotosALog.LIZ
            java.lang.String r1 = r3.h
            java.lang.String r0 = " on Start, reset"
            com.bytedance.ies.ugc.aweme.photos.log.PhotosALog.LIZ(r1, r0)
            com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel r2 = r4.n
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 68
            r1.<init>(r4, r0)
            r2.a = r1
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.horizon.api.IPlayerContext r0 = r0.getPlayerContext()
            if (r0 == 0) goto L98
            androidx.lifecycle.LifecycleOwner r2 = r0.getLifeCycleOwner()
            if (r2 == 0) goto L98
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r4.f7707m
            com.ss.android.ugc.aweme.horizon.api.IPlayerContext r0 = r0.getPlayerContext()
            if (r0 == 0) goto L98
            androidx.lifecycle.LiveData r1 = r0.getProgressLiveData()
            if (r1 == 0) goto L98
            com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver r0 = r4.p
            r1.observe(r2, r0)
        L98:
            return
        L99:
            if (r1 == 0) goto La0
            goto L49
        L9c:
            r1 = 0
            goto L2f
        L9e:
            r0 = 0
            goto L27
        La0:
            r3 = 0
            goto L49
        La2:
            com.bytedance.ies.ugc.aweme.horizon.music.PhotosMusicBeatsDriver r0 = r4.p
            r0.unbind()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.presenter.PhotosProgressController.Qo():void");
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void vi() {
        int clipCount;
        int i;
        boolean z;
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660360tCR interfaceC1660360tCR;
        IHorizonProgressEnable horizonProgressEnable2;
        HorizonView progressCallback;
        InterfaceC1660360tCR interfaceC1660360tCR2 = this.f7707m.LJJ;
        if (interfaceC1660360tCR2 != null && (progressCallback = interfaceC1660360tCR2.getProgressCallback()) != null) {
            progressCallback.onPlayCompleted(this.n.getCurrentPosition());
        }
        ICommonHorizonView commonHorizonView = this.f7707m.getCommonHorizonView();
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
        if (clipCount > 1 && ((interfaceC1660360tCR = this.f7707m.LJJ) == null || (horizonProgressEnable2 = interfaceC1660360tCR.getHorizonProgressEnable()) == null || !Intrinsics.areEqual(horizonProgressEnable2.checkNextEnabled(), Boolean.FALSE))) {
            z = true;
        } else {
            z = false;
        }
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "gotoNextProgress");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "count", Integer.valueOf(clipCount));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "nextPosition", Integer.valueOf(i2));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "playNext", Boolean.valueOf(z));
        c1664430tJ0LIZ.LIZLLL();
        if (z) {
            if (LIZLLL(i2, clipCount)) {
                InterfaceC1660360tCR interfaceC1660360tCR3 = this.f7707m.LJJ;
                if (interfaceC1660360tCR3 != null && (horizonProgressEnable = interfaceC1660360tCR3.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkRepeatEnabled()) {
                    return;
                }
                ICommonHorizonView commonHorizonView2 = this.f7707m.getCommonHorizonView();
                if (commonHorizonView2 != null) {
                    commonHorizonView2.setCurrentPosition(0, false, 0L);
                }
                Aweme aweme = this.f7707m.getAweme();
                if (aweme == null || !aweme.isAd() || !C21629519e6.LJJJIL(this.f7707m.getAweme())) {
                    return;
                }
                FeedRawAdLogServiceImpl.LJLLI().onAdEvent(this.f7707m.getAweme(), "draw_ad", "play", "replay", null);
                return;
            }
            ICommonHorizonView commonHorizonView3 = this.f7707m.getCommonHorizonView();
            if (commonHorizonView3 == null) {
                return;
            }
            commonHorizonView3.setCurrentPosition(i2, LIZIZ(), 0L);
        }
    }

    @Override // X.C1662000tF5
    public final long LIZ(long j, boolean z) {
        HorizonStruct horizonStructYk1;
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        IPlayerContext playerContext;
        if (!C1660490tCe.LIZLLL(this.n.getCurrentPosition(), this.f7707m.getAweme()) && this.p.LLIIZ() && (((playerContext = this.f7707m.getPlayerContext()) != null && playerContext.isPlaying()) || z)) {
            return this.p.LLIL();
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    public PhotosProgressController(CommonHorizonParams params, C1662050tFA progressTaskCallback) {
        Object objCreateFailure;
        InterfaceC1660360tCR interfaceC1660360tCR;
        super(params, progressTaskCallback);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressTaskCallback, "progressTaskCallback");
        this.f7707m = params;
        CommonHorizonItemViewModel commonHorizonItemViewModelLIZ = C1659180tAX.LIZ(this, params);
        if (commonHorizonItemViewModelLIZ == null && ((interfaceC1660360tCR = params.LJJ) == null || (commonHorizonItemViewModelLIZ = interfaceC1660360tCR.LIZJ()) == null)) {
            commonHorizonItemViewModelLIZ = new CommonHorizonItemViewModel();
        }
        this.n = commonHorizonItemViewModelLIZ;
        this.p = new PhotosMusicBeatsDriver(this.a, params);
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
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.pho69", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.q = (C1660830tDC) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        View rootView = this.f7707m.getRootView();
        if (rootView != null) {
            ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kqc);
            rectListProgressBar = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RectListProgressBar ? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById : null;
        }
        if (this.f7707m.LIZIZ().LJJI && rectListProgressBar != null) {
            if (this.f7707m.LIZIZ().LJJJJZ) {
                rectListProgressBar.setClickEnabled(true);
                rectListProgressBar.setOnProgressBarSelected(new ALambdaS917S0100000_33(this, 48));
            }
            rectListProgressBar.LIZLLL();
        }
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void lC(float f, float f2, boolean z, long j, int i) {
        Function0<? extends InterfaceC1661570tEO> function0;
        InterfaceC1661570tEO interfaceC1661570tEOInvoke;
        C1660830tDC c1660830tDC = this.q;
        if (c1660830tDC != null && (function0 = c1660830tDC.a) != null && (interfaceC1661570tEOInvoke = function0.invoke()) != null) {
            this.n.getClass();
            interfaceC1661570tEOInvoke.LIZ(f, z, i, false);
        }
        super.lC(f, f2, z, j, i);
    }

    @Override // X.C1662000tF5, X.InterfaceC1662040tF9
    public final void vu(boolean z, long j, boolean z2, boolean z3, boolean z4, float f) {
        this.h.LJ(z, 0.0f, z3, z4, LIZ(j, z2));
    }
}
