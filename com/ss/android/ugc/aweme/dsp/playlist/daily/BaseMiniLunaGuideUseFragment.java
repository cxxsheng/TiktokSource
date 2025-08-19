package com.ss.android.ugc.aweme.dsp.playlist.daily;

import X.C12PS;
import X.C12XE;
import X.C12Y1;
import X.C2189291AfU;
import X.C2190521AhT;
import X.C2192851AlE;
import X.C2193121Alf;
import X.C2193131Alg;
import X.C2196311Aqo;
import X.C564520LyJ;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.ProgressLayout;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class BaseMiniLunaGuideUseFragment extends MDBaseFragment {
    public LinearLayout n;
    public ProgressLayout o;
    public LunaDownloadButton p;
    public LunaComplianceView q;
    public final Lazy r;

    public TrackPlayable GV() {
        return null;
    }

    public abstract DiversionFromAction HV();

    public abstract C12PS getBackgroundListener();

    public abstract GuideUseLunaScene getDiversionScene();

    public abstract C12Y1 getGuideUseLunaDialogDownLoadButtonConfig();

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/daily/BaseMiniLunaGuideUseFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseMiniLunaGuideUseFragment";
    }

    public void initData() {
    }

    public abstract void onDiversion(boolean z);

    /* JADX WARN: Multi-variable type inference failed */
    public C2196311Aqo IV() {
        return new C2196311Aqo(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2047);
    }

    public BaseMiniLunaGuideUseFragment() {
        super(0);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 377));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Function0<Unit> onDestroyAction;
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIIZILJ(getBackgroundListener());
        LunaDownloadButton lunaDownloadButton = this.p;
        if (lunaDownloadButton != null && (onDestroyAction = lunaDownloadButton.getOnDestroyAction()) != null) {
            onDestroyAction.invoke();
        }
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        initData();
        super.onCreate(bundle);
    }

    public final void JV(DirectToLunaClickArea clickArea) {
        C2193131Alg c2193131AlgLIZ;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        DiversionFromAction diversionFromActionHV = HV();
        DirectToLunaType directToLunaType = DirectToLunaType.BUTTON;
        TrackPlayable trackPlayableGV = GV();
        if (trackPlayableGV != null) {
            c2193131AlgLIZ = C2190521AhT.LIZ(trackPlayableGV);
        } else {
            c2193131AlgLIZ = null;
        }
        MiniLunaLoggerUtil.LJIJI(C2189291AfU.LIZ(this.e, DspType.MINI), new C2193121Alf(diversionFromActionHV, directToLunaType, clickArea, c2193131AlgLIZ, 8), null);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public void initView(View view) {
        LunaComplianceView lunaComplianceView;
        LunaDownloadButton lunaDownloadButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_6_res_0x7f0a2c8c);
        this.o = (ProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i15);
        this.p = (LunaDownloadButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl2);
        this.q = (LunaComplianceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evs);
        C12Y1 guideUseLunaDialogDownLoadButtonConfig = getGuideUseLunaDialogDownLoadButtonConfig();
        LunaDownloadButton lunaDownloadButton2 = this.p;
        if (lunaDownloadButton2 != null) {
            lunaDownloadButton2.LJII(ILunaDownloadButton.GuideSceneStyle.DIALOG_V2, guideUseLunaDialogDownLoadButtonConfig, null, Boolean.TRUE);
        }
        LunaDownloadButton lunaDownloadButton3 = this.p;
        LunaDownloadButton lunaDownloadButton4 = null;
        if (lunaDownloadButton3 != null) {
            lunaDownloadButton3.LJ(ILunaDownloadButton.DownloadState.DISABLE_READY, null);
        }
        LunaDownloadButton lunaDownloadButton5 = this.p;
        if (lunaDownloadButton5 != null) {
            lunaDownloadButton5.setGuideZlinkParams(C12XE.LIZLLL(getDiversionScene()));
        }
        ProgressLayout progressLayout = this.o;
        if (progressLayout != null) {
            progressLayout.setupGuideSceneStyle(ILunaDownloadButton.GuideSceneStyle.DIALOG_V2);
        }
        LunaDownloadButton lunaDownloadButton6 = this.p;
        if (lunaDownloadButton6 != null) {
            lunaDownloadButton6.setLunaGuideAction(new ALambdaS877S0100000_46(this, 378));
        }
        if (GuideUseLunaUtils.LJIL(false)) {
            ProgressLayout progressLayout2 = this.o;
            if (progressLayout2 != null) {
                progressLayout2.setShowProgressInBg(false);
            }
            LunaComplianceView lunaComplianceView2 = this.q;
            if (lunaComplianceView2 != null) {
                lunaComplianceView2.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dp__res_0x7f0a1c61)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        LunaDownloadButton lunaDownloadButton7 = this.p;
        if (lunaDownloadButton7 instanceof View) {
            lunaDownloadButton4 = lunaDownloadButton7;
        }
        C564520LyJ.LIZ(lunaDownloadButton4);
        ProgressLayout progressLayout3 = this.o;
        if (progressLayout3 != null) {
            progressLayout3.setLifecycleOwner(this);
        }
        LunaDownloadButton lunaDownloadButton8 = this.p;
        if (lunaDownloadButton8 != null) {
            lunaDownloadButton8.setLifecycleOwner(this);
        }
        LunaComplianceView lunaComplianceView3 = this.q;
        if (lunaComplianceView3 != null) {
            lunaComplianceView3.setLifecycleOwner(this);
        }
        C2196311Aqo c2196311AqoIV = IV();
        if (c2196311AqoIV != null && (lunaDownloadButton = this.p) != null) {
            lunaDownloadButton.setLogParams(c2196311AqoIV);
        }
        LunaDownloadButton lunaDownloadButton9 = this.p;
        if (lunaDownloadButton9 != null) {
            lunaDownloadButton9.setLunaGuideExecutor((C2192851AlE) this.r.getValue());
        }
        ProgressLayout progressLayout4 = this.o;
        if (progressLayout4 != null) {
            progressLayout4.LIZLLL();
        }
        ProgressLayout progressLayout5 = this.o;
        if (progressLayout5 != null) {
            progressLayout5.LJFF(this.p);
        }
        LunaDownloadButton lunaDownloadButton10 = this.p;
        if (lunaDownloadButton10 == null || (lunaComplianceView = this.q) == null) {
            return;
        }
        lunaComplianceView.LIZIZ(lunaDownloadButton10, getDiversionScene(), AFLambdaS405S0000000_46.get$arr$(119));
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MiniLunaLoggerUtil.LJIJJ(C2189291AfU.LIZ(this.e, DspType.MINI), new C2193121Alf(HV(), DirectToLunaType.BUTTON, null, null, 28), null);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId(), viewGroup, false);
    }
}
