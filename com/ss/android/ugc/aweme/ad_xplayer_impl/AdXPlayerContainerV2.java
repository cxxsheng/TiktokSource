package com.ss.android.ugc.aweme.ad_xplayer_impl;

import X.C12EX;
import X.C12G6;
import X.C1556780qVN;
import X.C1556810qVQ;
import X.C1881280ywl;
import X.C19718311yc;
import X.C19718511ye;
import X.C19766212Fd;
import X.C19766412Ff;
import X.C19768312Fy;
import X.C19768412Fz;
import X.C286390B4g;
import X.C678820QdB;
import X.InterfaceC19721511z8;
import X.InterfaceC19767012Fl;
import X.RunnableC1569800qqN;
import X.RunnableC287580B8v;
import Y.ACListenerS43S0100000_6;
import Y.ACallableS132S0200000_39;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXPlayerContainerV2;
import com.ss.android.ugc.aweme.ad_xplayer_impl.download.AdXPlayerInstallDialogController;
import com.ss.android.ugc.aweme.ad_xplayer_impl.viewmodel.AdXPlayerViewModel;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerComplianceView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadFloatButton;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadGameView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverNativeMask;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerNetErrorView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.XPlayerInitMaskView;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdXPlayerContainerV2 extends Fragment implements InterfaceC19767012Fl {
    public XGroundPlayer e;
    public InterfaceC19721511z8 f;
    public View g;
    public Activity h;
    public RunnableC287580B8v j;

    /* renamed from: m, reason: collision with root package name */
    public long f8519m;
    public String o;
    public boolean r;
    public boolean s;
    public C19768412Fz w;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy((AdXPlayerContainerV2$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ad_xplayer_impl.AdXPlayerContainerV2$mHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AdXPlayerContainerV2$mHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final C12G6 k = new Runnable() { // from class: X.12G6
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            this.a.uV();
            AdXPlayerContainerV2 adXPlayerContainerV2 = this.a;
            String str = adXPlayerContainerV2.o;
            if (str == null) {
                str = "";
            }
            C19768312Fy.LJI("-1001", str, C12EX.LJ(adXPlayerContainerV2.e));
        }
    };
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 278));
    public long n = -1;
    public int p = -1;
    public int q = -1;

    /* renamed from: t, reason: collision with root package name */
    public final AdXPlayerContainerV2$onGameOverRunnable$1 f8520t = new Runnable() { // from class: com.ss.android.ugc.aweme.ad_xplayer_impl.AdXPlayerContainerV2$onGameOverRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AdXPlayerContainerV2 adXPlayerContainerV2 = this.a;
            if (adXPlayerContainerV2.s) {
                C19768412Fz c19768412Fz = adXPlayerContainerV2.w;
                if (c19768412Fz == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVisibleHelper");
                    c19768412Fz = null;
                }
                c19768412Fz.LIZ(new ALambdaS870S0100000_39(this.a, 457));
                View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id._5cz_res_0x7f0acb71);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
            }
        }
    };
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(346));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 454));

    @Override // X.InterfaceC19767012Fl
    public final boolean Nw() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    /* renamed from: com.ss.android.ugc.aweme.ad_xplayer_impl.AdXPlayerContainerV2$onViewCreated$2, reason: invalid class name */
    /* loaded from: classes52.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, AdXPlayerContainerV2.class, "doClose", "doClose()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RunnableC287580B8v runnableC287580B8v = ((AdXPlayerContainerV2) this.receiver).j;
            if (runnableC287580B8v != null) {
                runnableC287580B8v.run();
            }
        }
    }

    @Override // X.InterfaceC19767012Fl
    public final void tq() {
        this.f8519m = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final C19766412Ff vV() {
        return (C19766412Ff) this.u.getValue();
    }

    public final Handler wV() {
        return (Handler) this.d.getValue();
    }

    @Override // X.InterfaceC19767012Fl
    public final void close() {
        AdXPlayerInstallDialogController adXPlayerInstallDialogController = (AdXPlayerInstallDialogController) this.l.getValue();
        if (adXPlayerInstallDialogController != null) {
            adXPlayerInstallDialogController.LIZIZ();
            return;
        }
        RunnableC287580B8v runnableC287580B8v = this.j;
        if (runnableC287580B8v == null) {
            return;
        }
        runnableC287580B8v.run();
    }

    @Override // X.InterfaceC19767012Fl
    public final void release() {
        this.h = null;
        this.p = -1;
        this.q = -1;
        this.r = false;
        this.s = false;
        this.f8519m = 0L;
        this.n = -1L;
        InterfaceC19721511z8 interfaceC19721511z8 = this.f;
        if (interfaceC19721511z8 != null) {
            interfaceC19721511z8.LIZJ(this.g);
        }
        this.f = null;
        this.g = null;
        QmiHandler.removeCallbacks2(wV(), this.k);
        this.j = null;
        XGroundPlayer xGroundPlayer = this.e;
        if (xGroundPlayer != null) {
            C678820QdB.LIZIZ(xGroundPlayer.getView());
            Task.callInBackground(new ACallableS132S0200000_39(xGroundPlayer, this, 3));
        }
        AdXGroundContainerProvider.LIZJ.getValue().LIZ = null;
        this.o = null;
        XPlayerInitMaskView xPlayerInitMaskView = (XPlayerInitMaskView) _$_findCachedViewById(R.id._3i_res_0x7f0a04f1);
        if (xPlayerInitMaskView != null) {
            QmiHandler.removeCallbacks2(xPlayerInitMaskView.b, xPlayerInitMaskView.c);
        }
        AdXPlayerInstallDialogController adXPlayerInstallDialogController = (AdXPlayerInstallDialogController) this.l.getValue();
        if (adXPlayerInstallDialogController != null) {
            adXPlayerInstallDialogController.LIZJ();
        }
        C1881280ywl.LIZ.LIZIZ = 3;
    }

    public final void uV() {
        String str;
        String str2;
        ViewGroup viewGroup;
        if (!this.r && NetworkUtils.isNetworkAvailable(getContext())) {
            Activity activity = this.h;
            if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 1);
            }
            this.q = 1;
            this.r = true;
            QmiHandler.removeCallbacks2(wV(), this.k);
            C19768412Fz c19768412Fz = this.w;
            String str3 = null;
            if (c19768412Fz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVisibleHelper");
                c19768412Fz = null;
            }
            c19768412Fz.LIZJ(true);
            View view = this.g;
            if (view != null && (viewGroup = (ViewGroup) _$_findCachedViewById(R.id._49__res_0x7f0aca65)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            C19766412Ff c19766412FfVV = vV();
            String str4 = "";
            if (c19766412FfVV == null || (str = c19766412FfVV.LIZJ) == null) {
                str = "";
            }
            if (this.f == null) {
                C1556810qVQ c1556810qVQLIZIZ = C19718311yc.LIZ.LIZIZ(str);
                this.f = c1556810qVQLIZIZ;
                Activity activity2 = this.h;
                if (activity2 != null) {
                    BulletContainerView bulletContainerViewLIZLLL = c1556810qVQLIZIZ.LIZLLL(activity2, "xplayer_fallback_landpage");
                    if (bulletContainerViewLIZLLL != null) {
                        View view_$_findCachedViewById = _$_findCachedViewById(R.id._49__res_0x7f0aca65);
                        if (view_$_findCachedViewById != null) {
                            view_$_findCachedViewById.setPadding(0, C12EX.LJII(activity2), 0, 0);
                        }
                        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id._49__res_0x7f0aca65);
                        if (viewGroup2 != null) {
                            viewGroup2.addView(bulletContainerViewLIZLLL, 0);
                        }
                        StatusBarUtil.LJ(this.h, true);
                    } else {
                        bulletContainerViewLIZLLL = null;
                    }
                    this.g = bulletContainerViewLIZLLL;
                }
            }
            InterfaceC19721511z8 interfaceC19721511z8 = this.f;
            if (interfaceC19721511z8 != null) {
                C19766412Ff c19766412FfVV2 = vV();
                if (c19766412FfVV2 != null && (str2 = c19766412FfVV2.LJIIJJI) != null) {
                    str4 = str2;
                }
                interfaceC19721511z8.LIZIZ(this.g, str4, "xplayer_fallback_landpage", null);
            }
            C1556780qVN c1556780qVN = C19718311yc.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("refer", "xplay");
            C19766412Ff c19766412FfVV3 = vV();
            if (c19766412FfVV3 != null) {
                str3 = c19766412FfVV3.LJFF;
            }
            jSONObject.put("log_extra", str3);
            c1556780qVN.onV1Event("landing_ad", "load_failed", jSONObject, str, null);
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.cy4);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    @Override // X.InterfaceC19767012Fl
    public final void gc(int i) {
        this.p = i;
    }

    @Override // X.InterfaceC19767012Fl
    public final void AA(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.o = code;
    }

    @Override // X.InterfaceC19767012Fl
    public final void AI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.h = activity;
    }

    @Override // X.InterfaceC19767012Fl
    public final void LLLLLJLJLL(RunnableC1569800qqN backTask) {
        Intrinsics.checkNotNullParameter(backTask, "backTask");
        this.j = new RunnableC287580B8v(this, backTask);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC19767012Fl
    public final void G3(boolean z) throws JSONException {
        if (z) {
            String str = null;
            C19768412Fz c19768412Fz = null;
            if (!NetworkUtils.isNetworkAvailable(getContext())) {
                C19768412Fz c19768412Fz2 = this.w;
                if (c19768412Fz2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVisibleHelper");
                } else {
                    c19768412Fz = c19768412Fz2;
                }
                c19768412Fz.LIZIZ(false);
                return;
            }
            if (this.r) {
                return;
            }
            XGroundPlayer xGroundPlayer = this.e;
            if (xGroundPlayer != null && xGroundPlayer.isInitialized()) {
                C19768412Fz c19768412Fz3 = this.w;
                if (c19768412Fz3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVisibleHelper");
                    c19768412Fz3 = null;
                }
                c19768412Fz3.LIZJ(false);
                C19768412Fz c19768412Fz4 = this.w;
                if (c19768412Fz4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVisibleHelper");
                    c19768412Fz4 = null;
                }
                AdXPlayerDownloadGameView adXPlayerDownloadGameView = c19768412Fz4.LJIILL;
                if (adXPlayerDownloadGameView != null) {
                    adXPlayerDownloadGameView.LIZIZ();
                }
                XPlayerInitMaskView xPlayerInitMaskView = c19768412Fz4.LJIIJ;
                if (xPlayerInitMaskView != null) {
                    xPlayerInitMaskView.LIZIZ();
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = c19768412Fz4.LJIIIIZZ;
                if (adXPlayerDownloadFloatButton != null) {
                    adXPlayerDownloadFloatButton.LIZIZ();
                }
                C19766212Fd c19766212Fd = C19766212Fd.i;
                C19766412Ff c19766412Ff = c19768412Fz4.LIZIZ;
                if (c19766412Ff != null) {
                    str = c19766412Ff.LJIILL;
                }
                c19766212Fd.LIZ(str);
                XGroundPlayer xGroundPlayer2 = this.e;
                if (xGroundPlayer2 != null) {
                    C678820QdB.LIZIZ(xGroundPlayer2.getView());
                    ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._5c9_res_0x7f0acb7b);
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id._5c9_res_0x7f0acb7b);
                    if (viewGroup2 != null) {
                        viewGroup2.addView(xGroundPlayer2.getView(), 0);
                    }
                }
                AdXPlayerInstallDialogController adXPlayerInstallDialogController = (AdXPlayerInstallDialogController) this.l.getValue();
                if (adXPlayerInstallDialogController != null) {
                    adXPlayerInstallDialogController.LIZ();
                }
                C19718511ye.onV1Event(vV(), "draw_ad", "quota_enough", "xplay", 0L);
                QmiHandler.removeCallbacks2(wV(), this.k);
                wV().postDelayed(this.k, 6000L);
                wV().post(new Runnable() { // from class: X.12Fp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XGroundPlayer xGroundPlayer3 = this.a.e;
                        if (xGroundPlayer3 != null) {
                            xGroundPlayer3.play();
                        }
                        XGroundPlayer xGroundPlayer4 = this.a.e;
                        if (xGroundPlayer4 != null) {
                            xGroundPlayer4.enableAudio(true);
                        }
                    }
                });
                AdXPlayerViewModel adXPlayerViewModel = (AdXPlayerViewModel) this.v.getValue();
                if (adXPlayerViewModel != null) {
                    adXPlayerViewModel.h = this.e;
                    adXPlayerViewModel.a.observe(this, new C286390B4g(new ALambdaS923S0100000_39(this, 450)));
                    adXPlayerViewModel.b.observe(getViewLifecycleOwner(), new C286390B4g(new ALambdaS923S0100000_39(this, 451)));
                    adXPlayerViewModel.c.observe(getViewLifecycleOwner(), new C286390B4g(new ALambdaS923S0100000_39(this, 452)));
                    adXPlayerViewModel.d.observe(getViewLifecycleOwner(), new C286390B4g(new ALambdaS923S0100000_39(this, 453)));
                    adXPlayerViewModel.e.observe(getViewLifecycleOwner(), new C286390B4g(new ALambdaS923S0100000_39(this, 454)));
                    adXPlayerViewModel.f.observe(getViewLifecycleOwner(), new C286390B4g(new ALambdaS923S0100000_39(this, 455)));
                    adXPlayerViewModel.g.observe(getViewLifecycleOwner(), new C286390B4g(new ALambdaS923S0100000_39(this, 456)));
                    return;
                }
                return;
            }
            uV();
            C19768312Fy.LJI(C19768312Fy.LIZJ(getContext()), "", C12EX.LJ(this.e));
            AdALogHelper.LIZJ("Fallback", "reason: Initialize Failed");
            return;
        }
        XGroundPlayer xGroundPlayer3 = this.e;
        if (xGroundPlayer3 != null && xGroundPlayer3.isInitialized()) {
            XGroundPlayer xGroundPlayer4 = this.e;
            if (xGroundPlayer4 != null && xGroundPlayer4.isInitialized()) {
                C19718511ye.onV1Event(vV(), "landing_ad", "exit", "xplay_close", 0L);
            }
            AdXPlayerDownloadGameView adXPlayerDownloadGameView2 = (AdXPlayerDownloadGameView) _$_findCachedViewById(R.id._5c1_res_0x7f0acb73);
            if (adXPlayerDownloadGameView2 != null) {
                QmiHandler.removeCallbacks2(adXPlayerDownloadGameView2.b, adXPlayerDownloadGameView2.f);
            }
        }
        C19768312Fy.LJ(this.p, System.currentTimeMillis(), this.f8519m, this.q, this.n);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.cy4);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 414));
        }
        AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask = (AdXPlayerGameTimeOverNativeMask) _$_findCachedViewById(R.id.rym);
        if (adXPlayerGameTimeOverNativeMask != null) {
            adXPlayerGameTimeOverNativeMask.setExitCloudGame(new AnonymousClass2(this));
        }
        View view2 = getView();
        C19766412Ff c19766412FfVV = vV();
        XGroundPlayer xGroundPlayer = this.e;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            z = true;
        } else {
            z = false;
        }
        final C19768412Fz c19768412Fz = new C19768412Fz(view2, c19766412FfVV, z);
        this.w = c19768412Fz;
        AdXPlayerNetErrorView adXPlayerNetErrorView = c19768412Fz.LJIIIZ;
        if (adXPlayerNetErrorView != null) {
            adXPlayerNetErrorView.LIZIZ(new Runnable() { // from class: X.12GB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c19768412Fz.LIZIZ(true);
                }
            });
        }
        XPlayerInitMaskView xPlayerInitMaskView = c19768412Fz.LJIIJ;
        if (xPlayerInitMaskView != null) {
            xPlayerInitMaskView.setVisibility(0);
            xPlayerInitMaskView.LIZIZ();
        }
        AdXPlayerComplianceView adXPlayerComplianceView = c19768412Fz.LJIIJJI;
        if (adXPlayerComplianceView != null) {
            adXPlayerComplianceView.setComplianceInfo(c19766412FfVV);
        }
        View view3 = c19768412Fz.LJIILLIIL;
        if (view3 != null) {
            C678820QdB.LIZJ(view3, 0, C12EX.LJII(c19768412Fz.LJIJI), 1);
        }
        C678820QdB.LIZJ(c19768412Fz.LJIIZILJ, 0, C12EX.LJFF(c19768412Fz.LJIJI), 1);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C19718511ye.LIZ()) {
            i = R.layout.__res_0x7f0d01d9;
        } else {
            i = R.layout.__res_0x7f0d01db;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
