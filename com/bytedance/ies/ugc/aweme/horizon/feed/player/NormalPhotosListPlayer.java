package com.bytedance.ies.ugc.aweme.horizon.feed.player;

import X.C098S;
import X.C0BRW;
import X.C145300aG;
import X.C1660830tDC;
import X.C1660850tDE;
import X.C1660930tDM;
import X.C506490Jmu;
import X.InterfaceC1660870tDG;
import X.InterfaceC1660910tDK;
import X.InterfaceC1660950tDO;
import X.InterfaceC1661350tE2;
import X.InterfaceC1661570tEO;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.HorizonItemViewModelOwner;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.player.MediaErrorException;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class NormalPhotosListPlayer extends C1660850tDE implements HorizonItemViewModelOwner {
    public final CommonHorizonParams A;
    public boolean B;
    public final boolean x;
    public final C1660830tDC y;
    public final Aweme z;

    @Override // X.C1660850tDE, X.InterfaceC1661310tDy
    public final InterfaceC1661350tE2 LJIIJJI() {
        if (this.x) {
            return null;
        }
        return new InterfaceC1661350tE2() { // from class: X.0tDA
            @Override // X.InterfaceC1661350tE2
            public final void pause() {
                InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL = this.LIZ.LJJIJIL();
                if (interfaceC1661570tEOLJJIJIL != null) {
                    interfaceC1661570tEOLJJIJIL.pause();
                }
            }

            @Override // X.InterfaceC1661350tE2
            public final void initialLoop() {
                InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL = this.LIZ.LJJIJIL();
                if (interfaceC1661570tEOLJJIJIL != null) {
                    interfaceC1661570tEOLJJIJIL.LIZJ(this.LIZ.o.getCurrentPosition(), 100.0f);
                }
            }

            @Override // X.InterfaceC1661350tE2
            public final void start(boolean z) {
                InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL = this.LIZ.LJJIJIL();
                if (interfaceC1661570tEOLJJIJIL != null) {
                    interfaceC1661570tEOLJJIJIL.start(z);
                }
            }
        };
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        String uniqueKey;
        IHorizonView iHorizonView = this.f3593m.LJIIIZ;
        if (iHorizonView == null || (uniqueKey = iHorizonView.getUniqueKey()) == null) {
            return "";
        }
        return uniqueKey;
    }

    @Override // X.C1660850tDE, X.AbstractC1662370tFg
    public final C1660930tDM LJIJI() {
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL;
        if (this.x && (interfaceC1661570tEOLJJIJIL = LJJIJIL()) != null) {
            interfaceC1661570tEOLJJIJIL.pause();
        }
        return super.LJIJI();
    }

    @Override // X.C1660850tDE, X.AbstractC1662370tFg
    public final C1660930tDM LJJIFFI() {
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL;
        if (this.x && (interfaceC1661570tEOLJJIJIL = LJJIJIL()) != null) {
            interfaceC1661570tEOLJJIJIL.start(false);
        }
        return super.LJJIFFI();
    }

    @Override // X.C1660850tDE
    public final boolean LJJIIZ() {
        Boolean boolValueOf;
        Aweme aweme = this.z;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isImageBeat);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) || this.g > 1.0f) {
            return false;
        }
        return true;
    }

    public final InterfaceC1661570tEO LJJIJIL() {
        Function0<? extends InterfaceC1661570tEO> function0;
        C1660830tDC c1660830tDC = this.y;
        if (c1660830tDC != null && (function0 = c1660830tDC.a) != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // X.C1660850tDE, X.AbstractC1662370tFg
    public final C1660930tDM LJJIII() {
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL;
        if (this.x && (interfaceC1661570tEOLJJIJIL = LJJIJIL()) != null) {
            interfaceC1661570tEOLJJIJIL.pause();
        }
        this.B = false;
        TimonTransmit.android_view_View_removeCallbacks(this.a.getHandyViewPager(), this.v);
        LJJIJIIJIL();
        return C1660930tDM.LIZJ;
    }

    @Override // X.AbstractC1662370tFg, X.InterfaceC1661290tDw
    public final void setMute(boolean z) {
        this.B = z;
    }

    @Override // X.C1660850tDE, X.AbstractC1662370tFg
    public final /* bridge */ /* synthetic */ C1660930tDM LJJII(HorizonModel horizonModel) {
        return LJJII(horizonModel);
    }

    @Override // X.C1660850tDE, X.InterfaceC1661310tDy
    public final void LJIIIZ(HorizonModel model) {
        HorizonItemViewModel horizonItemViewModel;
        LifecycleOwner lifecycleOwnerLIZLLL;
        Intrinsics.checkNotNullParameter(model, "model");
        this.o.b = new ALambdaS558S0200000_33(model, this, 1);
        InterfaceC1660950tDO interfaceC1660950tDO = this.f3593m.LJIIJ;
        if (interfaceC1660950tDO != null && (horizonItemViewModel = interfaceC1660950tDO.getHorizonItemViewModel()) != null) {
            if (ViewLeakFixV3.LIZ()) {
                lifecycleOwnerLIZLLL = this.f3593m.LIZ;
            } else {
                lifecycleOwnerLIZLLL = this.f3593m.LIZLLL();
            }
            if (lifecycleOwnerLIZLLL != null) {
                horizonItemViewModel.e.LIZJ(lifecycleOwnerLIZLLL, new C506490Jmu(new ALambdaS917S0100000_33(this, 27)));
            }
        }
    }

    @Override // X.C1660850tDE
    /* renamed from: LJJIIZI */
    public final C1660930tDM LJJII(HorizonModel data) {
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.x && (interfaceC1661570tEOLJJIJIL = LJJIJIL()) != null) {
            interfaceC1661570tEOLJJIJIL.start(false);
        }
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ = LJIJ();
        if (interfaceC1660870tDGLJIJ != null) {
            interfaceC1660870tDGLJIJ.setMute(this.B);
        }
        return super.LJJII(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.view.View] */
    public NormalPhotosListPlayer(final CommonHorizonParams params) {
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.x = !C145300aG.LIZ;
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
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.f.pl.NormalPhotosListPlayer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.y = (C1660830tDC) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.z = params.getAweme();
        this.A = params;
        LJJ(new InterfaceC1660910tDK() { // from class: X.0tD9
            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LIZLLL(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJII(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void onComplete(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJFF(HorizonStruct horizonStruct, boolean z) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJI(Object obj, MediaErrorException mediaErrorException) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJIIIZ(float f, Object obj) {
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZIZ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZJ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LJ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LJIIIIZZ(long j, long j2, Object obj) {
                int iIndexOf;
                long jDuration;
                HorizonView progressCallback;
                if (obj == null) {
                    iIndexOf = this.LIZ.o.getCurrentPosition();
                } else {
                    iIndexOf = params.LJIL.indexOf(obj);
                }
                float f = (j / j2) * 100.0f;
                InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL = this.LIZ.LJJIJIL();
                if (interfaceC1661570tEOLJJIJIL != null) {
                    boolean zDl1 = this.LIZ.o.dl1();
                    this.LIZ.o.getClass();
                    interfaceC1661570tEOLJJIJIL.LIZ(f, zDl1, iIndexOf, false);
                }
                InterfaceC1660870tDG interfaceC1660870tDGLJIJ = this.LIZ.LJIJ();
                if (interfaceC1660870tDGLJIJ != null) {
                    jDuration = interfaceC1660870tDGLJIJ.duration();
                } else {
                    jDuration = params.LIZIZ().LJIIL;
                }
                InterfaceC1660950tDO interfaceC1660950tDO = params.LJIIJ;
                if (interfaceC1660950tDO != null && (progressCallback = interfaceC1660950tDO.getProgressCallback()) != null) {
                    progressCallback.onProgressChanged(iIndexOf, f, f + 1, 300L, false, jDuration);
                }
            }
        });
        InterfaceC1661570tEO interfaceC1661570tEOLJJIJIL = LJJIJIL();
        if (interfaceC1661570tEOLJJIJIL != null) {
            interfaceC1661570tEOLJJIJIL.LIZJ(this.o.getCurrentPosition(), 100.0f);
        }
        View rootView = params.getRootView();
        if (rootView != null) {
            ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kqc);
            rectListProgressBar = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RectListProgressBar ? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById : null;
        }
        if (params.LIZIZ().LJJI && rectListProgressBar != null) {
            if (params.LIZIZ().LJJJJZ) {
                rectListProgressBar.setClickEnabled(true);
                rectListProgressBar.setOnProgressBarSelected(new ALambdaS917S0100000_33(this, 28));
            }
            rectListProgressBar.LIZLLL();
        }
    }
}
