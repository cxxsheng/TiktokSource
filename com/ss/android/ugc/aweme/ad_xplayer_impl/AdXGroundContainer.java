package com.ss.android.ugc.aweme.ad_xplayer_impl;

import X.C11MY;
import X.C12EX;
import X.C12G5;
import X.C12G8;
import X.C1389005Oz;
import X.C1514620pPN;
import X.C1556780qVN;
import X.C1556810qVQ;
import X.C1881240ywh;
import X.C1881280ywl;
import X.C1881290ywm;
import X.C19718311yc;
import X.C19766212Fd;
import X.C19766412Ff;
import X.C19766612Fh;
import X.C19768312Fy;
import X.InterfaceC1065103zK;
import X.InterfaceC1881260ywj;
import X.InterfaceC19720911z2;
import X.InterfaceC19721511z8;
import X.InterfaceC19767012Fl;
import X.InterfaceC19773912Ic;
import X.RunnableC1569800qqN;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACallableS426S0100000_39;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainer;
import com.ss.android.ugc.aweme.ad_xplayer_impl.download.AdXPlayerInstallDialogController;
import com.ss.android.ugc.aweme.ad_xplayer_impl.push.AdPushController;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerAuthorFollowView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerComplianceView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerCountDownView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDockPanelView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadDialogHorizontalWebView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadDialogWebView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadFloatButton;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadGameView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerFullScreenLayout;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameExitRetainView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverNativeMask;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverWebMask;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerNetErrorView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.XPlayerInitMaskView;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdXGroundContainer extends Fragment implements InterfaceC19767012Fl, InterfaceC1881260ywj {
    public boolean A;
    public boolean B;
    public long C;
    public View d;
    public XGroundPlayer f;
    public AdXPlayerDownloadDialogWebView g;
    public AdXPlayerDownloadDialogHorizontalWebView h;
    public InterfaceC19721511z8 j;
    public View k;
    public Activity l;
    public AdXPlayerDownloadFloatButton o;
    public int p;
    public AdXPlayerInstallDialogController q;
    public boolean r;
    public long s;
    public float u;
    public float v;
    public int w;
    public String x;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy((AdXGroundContainer$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainer$mHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AdXGroundContainer$mHandler$2_invoke");
            return transmitHandler;
        }
    });

    /* renamed from: m, reason: collision with root package name */
    public Runnable f8517m = new Runnable() { // from class: X.12GA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Activity activity = this.a.l;
            if (activity != null) {
                activity.finish();
            }
        }
    };
    public final C12G5 n = new Runnable() { // from class: X.12G5
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            this.a.wV("first_frame_timeout");
            AdXGroundContainer adXGroundContainer = this.a;
            String str = adXGroundContainer.x;
            if (str == null) {
                str = "";
            }
            C19768312Fy.LJI("-1001", str, C12EX.LJ(adXGroundContainer.f));
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public long f8518t = -1;
    public int y = -1;
    public int z = -1;
    public final C12G8 D = new Runnable() { // from class: X.12G8
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            AdXGroundContainer adXGroundContainer = this.a;
            if (adXGroundContainer.B) {
                adXGroundContainer.IV();
                AdXPlayerCountDownView adXPlayerCountDownViewXV = this.a.xV();
                if (adXPlayerCountDownViewXV != null) {
                    adXPlayerCountDownViewXV.setVisibility(8);
                }
            }
        }
    };
    public final C11MY E = new C11MY();
    public final AdPushController F = new AdPushController();
    public final C1389005Oz G = new InterfaceC1065103zK() { // from class: X.05Oz
        @Override // X.InterfaceC1065103zK
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            AdXPlayerDockPanelView adXPlayerDockPanelViewEV = this.LIZ.EV();
            if (adXPlayerDockPanelViewEV == null) {
                return false;
            }
            AdXGroundContainer adXGroundContainer = this.LIZ;
            View viewLIZ = adXPlayerDockPanelViewEV.LIZ(R.id.s2h);
            if (viewLIZ == null || viewLIZ.getVisibility() != 0 || adXGroundContainer.Nw()) {
                return false;
            }
            Rect rect = new Rect((int) adXPlayerDockPanelViewEV.getX(), (int) adXPlayerDockPanelViewEV.getY(), ((int) adXPlayerDockPanelViewEV.getX()) + adXPlayerDockPanelViewEV.getWidth(), ((int) adXPlayerDockPanelViewEV.getY()) + adXPlayerDockPanelViewEV.getHeight());
            if (motionEvent != null) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x >= 0 && y >= 0 && rect.contains(x, y)) {
                    return false;
                }
            }
            adXPlayerDockPanelViewEV.LIZJ();
            return true;
        }
    };

    @Override // X.InterfaceC19767012Fl
    public final void tq() {
        this.s = System.currentTimeMillis();
    }

    public final C11MY AV() {
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            return this.E;
        }
        return null;
    }

    public final Handler HV() {
        return (Handler) this.e.getValue();
    }

    @Override // X.InterfaceC19767012Fl
    public final boolean Nw() {
        AdXPlayerGameExitRetainView adXPlayerGameExitRetainViewGV = GV();
        if (adXPlayerGameExitRetainViewGV == null || adXPlayerGameExitRetainViewGV.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19767012Fl
    public final void close() {
        AdXPlayerInstallDialogController adXPlayerInstallDialogController = this.q;
        if (adXPlayerInstallDialogController != null) {
            adXPlayerInstallDialogController.LIZIZ();
        } else {
            vV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        AdPushController adPushController = this.F;
        if (adPushController != null) {
            adPushController.e = false;
            adPushController.LIZ();
        }
    }

    public final AdPushController zV() {
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            return this.F;
        }
        return null;
    }

    public final ImageView BV() {
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            return null;
        }
        return (ImageView) _$_findCachedViewById(R.id.cy4);
    }

    public final AdXPlayerComplianceView CV() {
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            return null;
        }
        return (AdXPlayerComplianceView) _$_findCachedViewById(R.id.evs);
    }

    public final AdXPlayerDockPanelView EV() {
        View view;
        XGroundPlayer xGroundPlayer = this.f;
        boolean z = false;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            z = true;
        }
        if (!z || (view = this.d) == null) {
            return null;
        }
        return (AdXPlayerDockPanelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5c0_res_0x7f0acb72);
    }

    public final AdXPlayerDownloadGameView FV() {
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            return null;
        }
        return (AdXPlayerDownloadGameView) _$_findCachedViewById(R.id._5c1_res_0x7f0acb73);
    }

    public final AdXPlayerGameExitRetainView GV() {
        View view;
        XGroundPlayer xGroundPlayer = this.f;
        boolean z = false;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            z = true;
        }
        if (!z || (view = this.d) == null) {
            return null;
        }
        return (AdXPlayerGameExitRetainView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h1y);
    }

    public final void vV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doClose, ");
        sb.append(this.f8517m);
        ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb));
        Runnable runnable = this.f8517m;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final AdXPlayerCountDownView xV() {
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            return null;
        }
        return (AdXPlayerCountDownView) _$_findCachedViewById(R.id._5cz_res_0x7f0acb71);
    }

    /* renamed from: com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainer$onViewCreated$4, reason: invalid class name */
    /* loaded from: classes52.dex */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass4(Object obj) {
            super(0, obj, AdXGroundContainer.class, "canShowInstallDialog", "canShowInstallDialog()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            AdXGroundContainer adXGroundContainer = (AdXGroundContainer) this.receiver;
            View view_$_findCachedViewById = adXGroundContainer._$_findCachedViewById(R.id._49__res_0x7f0aca64);
            boolean z = true;
            if ((view_$_findCachedViewById != null && view_$_findCachedViewById.getVisibility() == 0) || adXGroundContainer._$_findCachedViewById(R.id.rym).getVisibility() == 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    public static void KV() throws JSONException {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "xplay");
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        jSONObject.put("log_extra", str);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 != null && (str2 = c19766412Ff2.LIZJ) != null) {
            C19718311yc.LIZ.onV1Event("landing_ad", "lp_app_dialog_show", jSONObject, str2, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        AdXPlayerAuthorFollowView adXPlayerAuthorFollowView;
        super.onResume();
        AdPushController adPushController = this.F;
        if (adPushController != null) {
            adPushController.e = true;
        }
        AdXPlayerGameExitRetainView adXPlayerGameExitRetainViewGV = GV();
        if (adXPlayerGameExitRetainViewGV != null && (adXPlayerAuthorFollowView = (AdXPlayerAuthorFollowView) adXPlayerGameExitRetainViewGV.LIZ(R.id.a_2_res_0x7f0a0cb6)) != null) {
            adXPlayerAuthorFollowView.LIZ(adXPlayerAuthorFollowView.e);
        }
    }

    public final void JV() {
        int i;
        String str;
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        AdDownloadModel adDownloadModelLIZ = C19766612Fh.LIZ(c19766412Ff);
        if (adDownloadModelLIZ != null) {
            long id = adDownloadModelLIZ.getId();
            AdDownloadEventConfig adDownloadEventConfigLJ = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJ("button", "landing_ad", new JSONObject().put("click_type", "xplay"), true, false);
            InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
            int i2 = 0;
            if (c19766412Ff != null) {
                i = c19766412Ff.LJIIIZ;
                i2 = c19766412Ff.LJIIJ;
                str = c19766412Ff.LJFF;
            } else {
                i = 0;
                str = null;
            }
            TTDownloader.inst(getContext()).action(adDownloadModelLIZ.getDownloadUrl(), id, 2, adDownloadEventConfigLJ, downloadDepend.LJIJJ(i, i2, str));
        }
    }

    public final void NV() throws JSONException {
        String str;
        int i;
        AdXPlayerGameExitRetainView adXPlayerGameExitRetainViewGV = GV();
        if (adXPlayerGameExitRetainViewGV != null) {
            adXPlayerGameExitRetainViewGV.setVisibility(0);
            C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
            if (c19766412Ff != null) {
                str = c19766412Ff.LIZJ;
            } else {
                str = null;
            }
            C11MY c11myAV = AV();
            if (c11myAV != null) {
                i = c11myAV.LIZ;
            } else {
                i = -1;
            }
            int i2 = this.y;
            long j = this.f8518t;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendExitRetainExposureEvent, creativeId:");
            sb.append(str);
            sb.append(", status:");
            sb.append(i);
            sb.append(", firstFrameTime:");
            sb.append(j);
            ALog.i("XPlayerMobHelper", StringBuilderCache.release(sb));
            if (str != null) {
                JSONObject jSONObjectLIZ = C19768312Fy.LIZ();
                jSONObjectLIZ.put("download_status", i);
                jSONObjectLIZ.put("init_status", i2);
                jSONObjectLIZ.put("stay_duration", (System.currentTimeMillis() - j) / 1000);
                C19718311yc.LIZ.onV1Event("landing_ad", "cloudgame_track_exit_exposure", jSONObjectLIZ, str, null);
            }
        }
    }

    public final void uV() {
        ObjectAnimator.ofFloat(this.h, "translationY", this.p).setDuration(300L).start();
        AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV = FV();
        if (adXPlayerDownloadGameViewFV != null) {
            adXPlayerDownloadGameViewFV.setVisibility(0);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._49__res_0x7f0aca63);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        if (this.w == 1) {
            AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.o;
            if (adXPlayerDownloadFloatButton != null) {
                adXPlayerDownloadFloatButton.setTranslationX(this.u);
            }
            AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.o;
            if (adXPlayerDownloadFloatButton2 != null) {
                adXPlayerDownloadFloatButton2.setTranslationY(this.v);
            }
            AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton3 = this.o;
            if (adXPlayerDownloadFloatButton3 != null) {
                adXPlayerDownloadFloatButton3.setVisibility(0);
            }
        }
    }

    public final void IV() throws JSONException {
        String str;
        String str2;
        String downloadUrl;
        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.o;
        String str3 = null;
        if (adXPlayerDownloadFloatButton != null) {
            adXPlayerDownloadFloatButton.u = null;
            TTDownloader tTDownloaderInst = TTDownloader.inst(adXPlayerDownloadFloatButton.getContext());
            AdDownloadModel adDownloadModel = adXPlayerDownloadFloatButton.f8523t;
            if (adDownloadModel != null) {
                downloadUrl = adDownloadModel.getDownloadUrl();
            } else {
                downloadUrl = null;
            }
            tTDownloaderInst.unbind(downloadUrl, adXPlayerDownloadFloatButton.hashCode());
        }
        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.o;
        if (adXPlayerDownloadFloatButton2 != null) {
            adXPlayerDownloadFloatButton2.setVisibility(8);
        }
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null && c19766412Ff.LIZIZ) {
            AdXPlayerDownloadDialogHorizontalWebView adXPlayerDownloadDialogHorizontalWebView = this.h;
            if (adXPlayerDownloadDialogHorizontalWebView != null) {
                adXPlayerDownloadDialogHorizontalWebView.setVisibility(8);
            }
        } else {
            AdXPlayerDownloadDialogWebView adXPlayerDownloadDialogWebView = this.g;
            if (adXPlayerDownloadDialogWebView != null) {
                adXPlayerDownloadDialogWebView.setVisibility(8);
            }
        }
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            wV("game_over");
            return;
        }
        if (ABManager.getInstance().getBooleanValue(true, "show_cloud_game_end_native_mask", 31744, true)) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.rym);
            if (view_$_findCachedViewById != null && view_$_findCachedViewById.getVisibility() == 8) {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.rym);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(0);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("refer", "background");
                C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
                if (c19766412Ff2 != null) {
                    str3 = c19766412Ff2.LJFF;
                }
                jSONObject.put("log_extra", str3);
                C19766412Ff c19766412Ff3 = c1881290ywm.LIZ;
                if (c19766412Ff3 != null && (str2 = c19766412Ff3.LIZJ) != null) {
                    C19718311yc.LIZ.onV1Event("landing_ad", "othershow", jSONObject, str2, null);
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton3 = this.o;
                if (adXPlayerDownloadFloatButton3 != null) {
                    adXPlayerDownloadFloatButton3.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._49__res_0x7f0aca64);
        if (view_$_findCachedViewById3 == null || view_$_findCachedViewById3.getVisibility() != 8) {
            return;
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._49__res_0x7f0aca64);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(0);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("refer", "background");
        C19766412Ff c19766412Ff4 = c1881290ywm.LIZ;
        if (c19766412Ff4 != null) {
            str3 = c19766412Ff4.LJFF;
        }
        jSONObject2.put("log_extra", str3);
        C19766412Ff c19766412Ff5 = c1881290ywm.LIZ;
        if (c19766412Ff5 != null && (str = c19766412Ff5.LIZJ) != null) {
            C19718311yc.LIZ.onV1Event("landing_ad", "othershow", jSONObject2, str, null);
        }
        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton4 = this.o;
        if (adXPlayerDownloadFloatButton4 == null) {
            return;
        }
        adXPlayerDownloadFloatButton4.setVisibility(8);
    }

    @Override // X.InterfaceC19767012Fl
    public final void release() {
        ALog.i("XGroundAdEntrance", BuildConfig.BUILD_TYPE);
        this.l = null;
        this.y = -1;
        this.z = -1;
        this.A = false;
        this.B = false;
        this.s = 0L;
        this.f8518t = -1L;
        InterfaceC19721511z8 interfaceC19721511z8 = this.j;
        if (interfaceC19721511z8 != null) {
            interfaceC19721511z8.LIZJ(this.k);
        }
        this.j = null;
        this.k = null;
        QmiHandler.removeCallbacks2(HV(), this.n);
        AdXPlayerDownloadDialogWebView adXPlayerDownloadDialogWebView = this.g;
        if (adXPlayerDownloadDialogWebView != null) {
            InterfaceC19721511z8 interfaceC19721511z82 = adXPlayerDownloadDialogWebView.b;
            if (interfaceC19721511z82 != null) {
                interfaceC19721511z82.LIZJ(adXPlayerDownloadDialogWebView.a);
            }
            adXPlayerDownloadDialogWebView.b = null;
            adXPlayerDownloadDialogWebView.a = null;
        }
        AdXPlayerDownloadDialogHorizontalWebView adXPlayerDownloadDialogHorizontalWebView = this.h;
        if (adXPlayerDownloadDialogHorizontalWebView != null) {
            InterfaceC19721511z8 interfaceC19721511z83 = adXPlayerDownloadDialogHorizontalWebView.b;
            if (interfaceC19721511z83 != null) {
                interfaceC19721511z83.LIZJ(adXPlayerDownloadDialogHorizontalWebView.a);
            }
            adXPlayerDownloadDialogHorizontalWebView.b = null;
            adXPlayerDownloadDialogHorizontalWebView.a = null;
        }
        AdXPlayerGameTimeOverWebMask adXPlayerGameTimeOverWebMask = (AdXPlayerGameTimeOverWebMask) _$_findCachedViewById(R.id._49__res_0x7f0aca64);
        if (adXPlayerGameTimeOverWebMask != null) {
            InterfaceC19721511z8 interfaceC19721511z84 = adXPlayerGameTimeOverWebMask.b;
            if (interfaceC19721511z84 != null) {
                interfaceC19721511z84.LIZJ(adXPlayerGameTimeOverWebMask.a);
            }
            adXPlayerGameTimeOverWebMask.b = null;
            adXPlayerGameTimeOverWebMask.a = null;
        }
        this.f8517m = null;
        C1881240ywh.LIZ.LIZIZ(this);
        EventBus.getDefault().unregister(this);
        ALog.i("XGroundAdEntrance", "releasePlayer");
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null) {
            View view = xGroundPlayer.getView();
            if (view.getParent() instanceof FrameLayout) {
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
            Task.callInBackground(new ACallableS426S0100000_39(this, 0));
        }
        AdXGroundContainerProvider.LIZJ.getValue().LIZ = null;
        this.x = null;
        XPlayerInitMaskView xPlayerInitMaskView = (XPlayerInitMaskView) _$_findCachedViewById(R.id._3i_res_0x7f0a04f1);
        if (xPlayerInitMaskView != null) {
            QmiHandler.removeCallbacks2(xPlayerInitMaskView.b, xPlayerInitMaskView.c);
        }
        AdXPlayerInstallDialogController adXPlayerInstallDialogController = this.q;
        if (adXPlayerInstallDialogController != null) {
            adXPlayerInstallDialogController.LIZJ();
        }
        C1881280ywl.LIZ.LIZIZ = 3;
        C11MY c11myAV = AV();
        if (c11myAV != null) {
            Context context = getContext();
            if (context != null) {
                TTDownloader.inst(context).unbind(c11myAV.LIZIZ, c11myAV.hashCode());
            }
            ((ArrayList) c11myAV.LIZJ).clear();
        }
        AdPushController adPushControllerZV = zV();
        if (adPushControllerZV != null) {
            QmiHandler.removeMessages2(adPushControllerZV.n, adPushControllerZV.l);
            QmiHandler.removeMessages2(adPushControllerZV.n, adPushControllerZV.f8521m);
            adPushControllerZV.j = 0L;
        }
    }

    @Override // X.InterfaceC19767012Fl
    public final void gc(int i) {
        this.y = i;
    }

    @Override // X.InterfaceC19767012Fl
    public final void AA(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.x = code;
    }

    @Override // X.InterfaceC19767012Fl
    public final void AI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.l = activity;
    }

    @Override // X.InterfaceC19767012Fl
    public final void LLLLLJLJLL(final RunnableC1569800qqN backTask) {
        Intrinsics.checkNotNullParameter(backTask, "backTask");
        this.f8517m = new Runnable() { // from class: X.12G9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity = this.a.l;
                if (activity != null) {
                    activity.finish();
                }
                Runnable runnable = backTask;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
    }

    public final void MV(int i) {
        if (!C12EX.LIZ()) {
            AdXPlayerComplianceView adXPlayerComplianceViewCV = CV();
            if (adXPlayerComplianceViewCV != null) {
                adXPlayerComplianceViewCV.setVisibility(8);
                return;
            }
            return;
        }
        AdXPlayerComplianceView adXPlayerComplianceViewCV2 = CV();
        if (adXPlayerComplianceViewCV2 != null) {
            adXPlayerComplianceViewCV2.setVisibility(i);
        }
    }

    public final void OV(boolean z) {
        C12EX.LJIIIZ(!z, _$_findCachedViewById(R.id._5c9_res_0x7f0acb7b), _$_findCachedViewById(R.id._3g_res_0x7f0a04ef), _$_findCachedViewById(R.id._3f_res_0x7f0a04ee), _$_findCachedViewById(R.id._3o_res_0x7f0a04f7));
        C12EX.LJIIIZ(z, _$_findCachedViewById(R.id._49__res_0x7f0aca65));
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

    @Subscribe
    public final void onEvent(C1514620pPN event) {
        boolean z;
        int i;
        InterfaceC19721511z8 interfaceC19721511z8;
        SSWebView sSWebViewLIZ;
        int i2;
        InterfaceC19721511z8 interfaceC19721511z82;
        SSWebView sSWebViewLIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        AdXPlayerDownloadDialogWebView adXPlayerDownloadDialogWebView = this.g;
        if (adXPlayerDownloadDialogWebView != null && (i2 = event.LIZ) != 0 && (interfaceC19721511z82 = adXPlayerDownloadDialogWebView.b) != null && (sSWebViewLIZ2 = interfaceC19721511z82.LIZ(adXPlayerDownloadDialogWebView.a)) != null && i2 == sSWebViewLIZ2.hashCode()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AdXPlayerDownloadDialogWebView adXPlayerDownloadDialogWebView2 = this.g;
            if (adXPlayerDownloadDialogWebView2 != null) {
                adXPlayerDownloadDialogWebView2.setVisibility(8);
            }
            if (this.w == 1) {
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.o;
                if (adXPlayerDownloadFloatButton != null) {
                    adXPlayerDownloadFloatButton.setTranslationX(this.u);
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.o;
                if (adXPlayerDownloadFloatButton2 != null) {
                    adXPlayerDownloadFloatButton2.setTranslationY(this.v);
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton3 = this.o;
                if (adXPlayerDownloadFloatButton3 != null) {
                    adXPlayerDownloadFloatButton3.setVisibility(0);
                }
            }
        }
        AdXPlayerDownloadDialogHorizontalWebView adXPlayerDownloadDialogHorizontalWebView = this.h;
        if (adXPlayerDownloadDialogHorizontalWebView != null && (i = event.LIZ) != 0 && (interfaceC19721511z8 = adXPlayerDownloadDialogHorizontalWebView.b) != null && (sSWebViewLIZ = interfaceC19721511z8.LIZ(adXPlayerDownloadDialogHorizontalWebView.a)) != null && i == sSWebViewLIZ.hashCode()) {
            uV();
        }
    }

    public final void wV(String str) throws JSONException {
        String str2;
        String str3;
        String str4;
        C1556810qVQ c1556810qVQLIZIZ;
        BulletContainerView bulletContainerViewLIZLLL;
        String str5;
        ViewGroup viewGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fallbackH5, ");
        sb.append(Log.getStackTraceString(new Throwable()));
        ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb));
        if (!this.A && NetworkUtils.isNetworkAvailable(getContext())) {
            Activity activity = this.l;
            if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 1);
            }
            this.z = 1;
            this.A = true;
            QmiHandler.removeCallbacks2(HV(), this.n);
            OV(true);
            C1881290ywm c1881290ywm = C1881280ywl.LIZ;
            C19766412Ff c19766412Ff = c1881290ywm.LIZ;
            String str6 = null;
            if (c19766412Ff != null) {
                str2 = c19766412Ff.LJIIJJI;
            } else {
                str2 = null;
            }
            TextUtils.isEmpty(str2);
            View view = this.k;
            if (view != null && (viewGroup = (ViewGroup) _$_findCachedViewById(R.id._49__res_0x7f0aca65)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            if (this.j == null) {
                if (c19766412Ff != null && (str5 = c19766412Ff.LIZJ) != null) {
                    c1556810qVQLIZIZ = C19718311yc.LIZ.LIZIZ(str5);
                } else {
                    c1556810qVQLIZIZ = null;
                }
                this.j = c1556810qVQLIZIZ;
                Activity activity2 = this.l;
                if (activity2 != null) {
                    if (c1556810qVQLIZIZ != null && (bulletContainerViewLIZLLL = c1556810qVQLIZIZ.LIZLLL(activity2, "xplayer_fallback_landpage")) != null) {
                        View view_$_findCachedViewById = _$_findCachedViewById(R.id._49__res_0x7f0aca65);
                        if (view_$_findCachedViewById != null) {
                            view_$_findCachedViewById.setPadding(0, C12EX.LJII(activity2), 0, 0);
                        }
                        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id._49__res_0x7f0aca65);
                        if (viewGroup2 != null) {
                            viewGroup2.addView(bulletContainerViewLIZLLL, 0);
                        }
                        StatusBarUtil.LJ(this.l, true);
                    } else {
                        bulletContainerViewLIZLLL = null;
                    }
                    this.k = bulletContainerViewLIZLLL;
                }
            }
            InterfaceC19721511z8 interfaceC19721511z8 = this.j;
            if (interfaceC19721511z8 != null) {
                if (c19766412Ff == null || (str4 = c19766412Ff.LJIIJJI) == null) {
                    str4 = "";
                }
                interfaceC19721511z8.LIZIZ(this.k, str4, "xplayer_fallback_landpage", null);
            }
            C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
            if (c19766412Ff2 != null && (str3 = c19766412Ff2.LIZJ) != null) {
                C1556780qVN c1556780qVN = C19718311yc.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("refer", "xplay");
                C19766412Ff c19766412Ff3 = c1881290ywm.LIZ;
                if (c19766412Ff3 != null) {
                    str6 = c19766412Ff3.LJFF;
                }
                jSONObject.put("log_extra", str6);
                c1556780qVN.onV1Event("landing_ad", "load_failed", jSONObject, str3, null);
            }
            ImageView imageViewBV = BV();
            if (imageViewBV != null) {
                imageViewBV.setVisibility(8);
            }
            XGroundPlayerService.DefaultImpls.onSlardarEvent$default(XGroundPlayerService.Companion.get(), "xplay_ad_h5", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("source", str), TuplesKt.to("stack", Log.getStackTraceString(new Throwable()))), null, null, 12, null);
        }
    }

    @Override // X.InterfaceC19767012Fl
    public final void G3(boolean z) throws JSONException {
        C1881290ywm c1881290ywm;
        C19766412Ff c19766412Ff;
        String str;
        Boolean boolValueOf;
        String str2;
        AdXPlayerDownloadDialogWebView adXPlayerDownloadDialogWebView;
        String str3;
        InterfaceC19721511z8 interfaceC19721511z8;
        C1556810qVQ c1556810qVQLIZIZ;
        BulletContainerView bulletContainerViewLIZLLL;
        String str4;
        AdXPlayerGameTimeOverWebMask adXPlayerGameTimeOverWebMask;
        String str5;
        AdXPlayerDownloadDialogHorizontalWebView adXPlayerDownloadDialogHorizontalWebView;
        String str6;
        InterfaceC19721511z8 interfaceC19721511z82;
        C1556810qVQ c1556810qVQLIZIZ2;
        BulletContainerView bulletContainerViewLIZLLL2;
        String str7;
        int[] iArrLJI;
        ViewGroup viewGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVisibleToUser, isVisibleToUser:");
        sb.append(z);
        ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb));
        String str8 = null;
        if (z) {
            if (!NetworkUtils.isNetworkAvailable(getContext())) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id._3k_res_0x7f0a04f3);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(0);
                }
                C12EX.LJIIIZ(false, BV(), xV(), _$_findCachedViewById(R.id._5c2_res_0x7f0acb74));
                return;
            }
            if (this.A) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isInitialized:");
            XGroundPlayer xGroundPlayer = this.f;
            if (xGroundPlayer != null) {
                boolValueOf = Boolean.valueOf(xGroundPlayer.isInitialized());
            } else {
                boolValueOf = null;
            }
            sb2.append(boolValueOf);
            ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb2));
            XGroundPlayer xGroundPlayer2 = this.f;
            if (xGroundPlayer2 != null && xGroundPlayer2.isInitialized()) {
                OV(false);
                InterfaceC19720911z2 interfaceC19720911z2 = new InterfaceC19720911z2() { // from class: X.12G2
                    @Override // X.InterfaceC19720911z2
                    public final void LIZ(int i) throws JSONException {
                        boolean z2;
                        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton;
                        C19766412Ff c19766412Ff2 = C1881280ywl.LIZ.LIZ;
                        if (c19766412Ff2 != null && c19766412Ff2.LIZIZ) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            AdXGroundContainer adXGroundContainer = this.LIZ;
                            adXGroundContainer.r = true;
                            adXGroundContainer.w = i;
                            AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = adXGroundContainer.o;
                            if (adXPlayerDownloadFloatButton2 != null) {
                                adXGroundContainer.u = adXPlayerDownloadFloatButton2.getX();
                            }
                            AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton3 = adXGroundContainer.o;
                            if (adXPlayerDownloadFloatButton3 != null) {
                                adXGroundContainer.v = adXPlayerDownloadFloatButton3.getY();
                            }
                            View view_$_findCachedViewById2 = adXGroundContainer._$_findCachedViewById(R.id._49__res_0x7f0aca63);
                            if (view_$_findCachedViewById2 != null) {
                                view_$_findCachedViewById2.setVisibility(0);
                            }
                            AdXPlayerDownloadDialogHorizontalWebView adXPlayerDownloadDialogHorizontalWebView2 = adXGroundContainer.h;
                            if (adXPlayerDownloadDialogHorizontalWebView2 != null) {
                                adXPlayerDownloadDialogHorizontalWebView2.setVisibility(0);
                            }
                            AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton4 = adXGroundContainer.o;
                            if (adXPlayerDownloadFloatButton4 != null) {
                                adXPlayerDownloadFloatButton4.setVisibility(8);
                            }
                            AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV = adXGroundContainer.FV();
                            if (adXPlayerDownloadGameViewFV != null) {
                                adXPlayerDownloadGameViewFV.setVisibility(8);
                            }
                            ObjectAnimator.ofFloat(adXGroundContainer.h, "translationY", 0.0f).setDuration(300L).start();
                            AdXGroundContainer.KV();
                            return;
                        }
                        AdXGroundContainer adXGroundContainer2 = this.LIZ;
                        adXGroundContainer2.r = false;
                        adXGroundContainer2.w = i;
                        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton5 = adXGroundContainer2.o;
                        if (adXPlayerDownloadFloatButton5 != null) {
                            adXGroundContainer2.u = adXPlayerDownloadFloatButton5.getX();
                        }
                        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton6 = adXGroundContainer2.o;
                        if (adXPlayerDownloadFloatButton6 != null) {
                            adXGroundContainer2.v = adXPlayerDownloadFloatButton6.getY();
                        }
                        AdXPlayerDownloadDialogWebView adXPlayerDownloadDialogWebView2 = adXGroundContainer2.g;
                        if (adXPlayerDownloadDialogWebView2 != null) {
                            adXPlayerDownloadDialogWebView2.setVisibility(0);
                        }
                        if (i == 1 && (adXPlayerDownloadFloatButton = adXGroundContainer2.o) != null) {
                            adXPlayerDownloadFloatButton.setVisibility(8);
                        }
                        AdXGroundContainer.KV();
                    }
                };
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.o;
                if (adXPlayerDownloadFloatButton != null) {
                    adXPlayerDownloadFloatButton.setCallback(interfaceC19720911z2);
                }
                AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV = FV();
                if (adXPlayerDownloadGameViewFV != null) {
                    adXPlayerDownloadGameViewFV.setCallback$ad_xplayer_impl_release(interfaceC19720911z2);
                }
                AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV2 = FV();
                if (adXPlayerDownloadGameViewFV2 != null) {
                    adXPlayerDownloadGameViewFV2.LIZIZ();
                }
                XGroundPlayer xGroundPlayer3 = this.f;
                if (xGroundPlayer3 != null) {
                    View view = xGroundPlayer3.getView();
                    if (view.getParent() instanceof FrameLayout) {
                        ViewParent parent = view.getParent();
                        if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                        }
                    }
                    ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id._5c9_res_0x7f0acb7b);
                    if (viewGroup2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                    }
                    ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id._5c9_res_0x7f0acb7b);
                    if (viewGroup3 != null) {
                        viewGroup3.addView(xGroundPlayer3.getView(), 0);
                    }
                    EventBus.getDefault().register(this);
                }
                Context context = getContext();
                if (context != null && (iArrLJI = C12EX.LJI(context)) != null) {
                    this.p = iArrLJI[1];
                }
                XPlayerInitMaskView xPlayerInitMaskView = (XPlayerInitMaskView) _$_findCachedViewById(R.id._3i_res_0x7f0a04f1);
                if (xPlayerInitMaskView != null) {
                    xPlayerInitMaskView.LIZIZ();
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.o;
                if (adXPlayerDownloadFloatButton2 != null) {
                    adXPlayerDownloadFloatButton2.LIZIZ();
                }
                AdXPlayerInstallDialogController adXPlayerInstallDialogController = this.q;
                if (adXPlayerInstallDialogController != null) {
                    adXPlayerInstallDialogController.LIZ();
                }
                C19766212Fd c19766212Fd = C19766212Fd.i;
                C1881290ywm c1881290ywm2 = C1881280ywl.LIZ;
                C19766412Ff c19766412Ff2 = c1881290ywm2.LIZ;
                if (c19766412Ff2 != null) {
                    str2 = c19766412Ff2.LJIILL;
                } else {
                    str2 = null;
                }
                c19766212Fd.LIZ(str2);
                C19766412Ff c19766412Ff3 = c1881290ywm2.LIZ;
                if (c19766412Ff3 != null && c19766412Ff3.LIZIZ) {
                    View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._49__res_0x7f0aca63);
                    if (view_$_findCachedViewById2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 1389));
                    }
                    Activity activity = this.l;
                    if (activity != null && (adXPlayerDownloadDialogHorizontalWebView = this.h) != null) {
                        Context context2 = adXPlayerDownloadDialogHorizontalWebView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        int i = C12EX.LJI(context2)[0];
                        View view2 = adXPlayerDownloadDialogHorizontalWebView.a;
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(adXPlayerDownloadDialogHorizontalWebView, view2);
                        }
                        if (adXPlayerDownloadDialogHorizontalWebView.b == null) {
                            C19766412Ff c19766412Ff4 = c1881290ywm2.LIZ;
                            if (c19766412Ff4 != null && (str7 = c19766412Ff4.LIZJ) != null) {
                                c1556810qVQLIZIZ2 = C19718311yc.LIZ.LIZIZ(str7);
                            } else {
                                c1556810qVQLIZIZ2 = null;
                            }
                            adXPlayerDownloadDialogHorizontalWebView.b = c1556810qVQLIZIZ2;
                            if (c1556810qVQLIZIZ2 != null) {
                                bulletContainerViewLIZLLL2 = c1556810qVQLIZIZ2.LIZLLL(activity, "xplayer_middle_hori_dialog");
                            } else {
                                bulletContainerViewLIZLLL2 = null;
                            }
                            adXPlayerDownloadDialogHorizontalWebView.a = bulletContainerViewLIZLLL2;
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
                            layoutParams.addRule(12);
                            View view3 = adXPlayerDownloadDialogHorizontalWebView.a;
                            if (view3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                            }
                            View view4 = adXPlayerDownloadDialogHorizontalWebView.a;
                            if (view4 != null) {
                                view4.setRotation(90.0f);
                            }
                            View view5 = adXPlayerDownloadDialogHorizontalWebView.a;
                            if (view5 != null) {
                                adXPlayerDownloadDialogHorizontalWebView.addView(view5, 0);
                            }
                        }
                        C19766412Ff c19766412Ff5 = c1881290ywm2.LIZ;
                        if (c19766412Ff5 != null && (str6 = c19766412Ff5.LJIIZILJ) != null && (interfaceC19721511z82 = adXPlayerDownloadDialogHorizontalWebView.b) != null) {
                            interfaceC19721511z82.LIZIZ(adXPlayerDownloadDialogHorizontalWebView.a, str6, "xplayer_middle_hori_dialog", null);
                        }
                    }
                    AdXPlayerDownloadDialogHorizontalWebView adXPlayerDownloadDialogHorizontalWebView2 = this.h;
                    if (adXPlayerDownloadDialogHorizontalWebView2 != null) {
                        adXPlayerDownloadDialogHorizontalWebView2.setTranslationY(this.p);
                    }
                } else {
                    Activity activity2 = this.l;
                    if (activity2 != null && (adXPlayerDownloadDialogWebView = this.g) != null) {
                        View view6 = adXPlayerDownloadDialogWebView.a;
                        if (view6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(adXPlayerDownloadDialogWebView, view6);
                        }
                        if (adXPlayerDownloadDialogWebView.b == null) {
                            C19766412Ff c19766412Ff6 = c1881290ywm2.LIZ;
                            if (c19766412Ff6 != null && (str4 = c19766412Ff6.LIZJ) != null) {
                                c1556810qVQLIZIZ = C19718311yc.LIZ.LIZIZ(str4);
                            } else {
                                c1556810qVQLIZIZ = null;
                            }
                            adXPlayerDownloadDialogWebView.b = c1556810qVQLIZIZ;
                            if (c1556810qVQLIZIZ != null) {
                                bulletContainerViewLIZLLL = c1556810qVQLIZIZ.LIZLLL(activity2, "xplayer_middle_dialog");
                            } else {
                                bulletContainerViewLIZLLL = null;
                            }
                            adXPlayerDownloadDialogWebView.a = bulletContainerViewLIZLLL;
                            if (bulletContainerViewLIZLLL != null) {
                                adXPlayerDownloadDialogWebView.addView(bulletContainerViewLIZLLL, 0);
                            }
                        }
                        C19766412Ff c19766412Ff7 = c1881290ywm2.LIZ;
                        if (c19766412Ff7 != null && (str3 = c19766412Ff7.LJIIZILJ) != null && (interfaceC19721511z8 = adXPlayerDownloadDialogWebView.b) != null) {
                            interfaceC19721511z8.LIZIZ(adXPlayerDownloadDialogWebView.a, str3, "xplayer_middle_dialog", null);
                        }
                    }
                }
                if (ABManager.getInstance().getBooleanValue(true, "show_cloud_game_end_native_mask", 31744, true)) {
                    AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask = (AdXPlayerGameTimeOverNativeMask) _$_findCachedViewById(R.id.rym);
                    if (adXPlayerGameTimeOverNativeMask != null) {
                        adXPlayerGameTimeOverNativeMask.setExitCloudGame(new AdXGroundContainer$bindWebEndMask$1(this));
                    }
                } else {
                    AdXPlayerGameTimeOverWebMask adXPlayerGameTimeOverWebMask2 = (AdXPlayerGameTimeOverWebMask) _$_findCachedViewById(R.id._49__res_0x7f0aca64);
                    if (adXPlayerGameTimeOverWebMask2 != null) {
                        adXPlayerGameTimeOverWebMask2.setExitCloudGame(new AdXGroundContainer$bindWebEndMask$2(this));
                    }
                    Activity activity3 = this.l;
                    if (activity3 != null && (adXPlayerGameTimeOverWebMask = (AdXPlayerGameTimeOverWebMask) _$_findCachedViewById(R.id._49__res_0x7f0aca64)) != null) {
                        adXPlayerGameTimeOverWebMask.LIZ(activity3);
                    }
                }
                C19766412Ff c19766412Ff8 = c1881290ywm2.LIZ;
                if (c19766412Ff8 != null && (str5 = c19766412Ff8.LIZJ) != null) {
                    C1556780qVN c1556780qVN = C19718311yc.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("refer", "xplay");
                    C19766412Ff c19766412Ff9 = c1881290ywm2.LIZ;
                    if (c19766412Ff9 != null) {
                        str8 = c19766412Ff9.LJFF;
                    }
                    jSONObject.put("log_extra", str8);
                    c1556780qVN.onV1Event("draw_ad", "quota_enough", jSONObject, str5, null);
                }
                QmiHandler.removeCallbacks2(HV(), this.n);
                HV().postDelayed(this.n, 30000L);
                HV().post(new Runnable() { // from class: X.12Fq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XGroundPlayer xGroundPlayer4 = this.a.f;
                        if (xGroundPlayer4 != null) {
                            xGroundPlayer4.play();
                        }
                        ALog.i("XGroundAdEntrance", "invoke play");
                        XGroundPlayer xGroundPlayer5 = this.a.f;
                        if (xGroundPlayer5 != null) {
                            xGroundPlayer5.enableAudio(true);
                        }
                    }
                });
                return;
            }
            wV("is_init_false");
            C19768312Fy.LJI(C19768312Fy.LIZJ(getContext()), "", C12EX.LJ(this.f));
            AdALogHelper.LIZJ("Fallback", "reason: Initialize Failed");
            return;
        }
        XGroundPlayer xGroundPlayer4 = this.f;
        if (xGroundPlayer4 != null && xGroundPlayer4.isInitialized()) {
            XGroundPlayer xGroundPlayer5 = this.f;
            if (xGroundPlayer5 != null && xGroundPlayer5.isInitialized() && (c19766412Ff = (c1881290ywm = C1881280ywl.LIZ).LIZ) != null && (str = c19766412Ff.LIZJ) != null) {
                C1556780qVN c1556780qVN2 = C19718311yc.LIZ;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("refer", "xplay_close");
                C19766412Ff c19766412Ff10 = c1881290ywm.LIZ;
                if (c19766412Ff10 != null) {
                    str8 = c19766412Ff10.LJFF;
                }
                jSONObject2.put("log_extra", str8);
                c1556780qVN2.onV1Event("landing_ad", "exit", jSONObject2, str, null);
            }
            AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV3 = FV();
            if (adXPlayerDownloadGameViewFV3 != null) {
                QmiHandler.removeCallbacks2(adXPlayerDownloadGameViewFV3.b, adXPlayerDownloadGameViewFV3.f);
            }
        }
        C19768312Fy.LJ(this.y, System.currentTimeMillis(), this.s, this.z, this.f8518t);
    }

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) throws JSONException {
        Integer numValueOf;
        String str;
        long jOptLong;
        String str2;
        String str3;
        String str4 = null;
        if (playerEvent != null) {
            numValueOf = Integer.valueOf(playerEvent.LIZ);
        } else {
            numValueOf = null;
        }
        boolean z = true;
        int iOptInt = 0;
        if (numValueOf != null && numValueOf.intValue() == 8) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FIRST_FRAME, isFallback:");
            sb.append(this.A);
            ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb));
            if (this.A) {
                return;
            }
            C12EX.LJIIJ(R.string.__res_0x7f11b9ba, getContext());
            this.z = 0;
            this.f8518t = System.currentTimeMillis();
            this.B = true;
            QmiHandler.removeCallbacks2(HV(), this.n);
            XGroundPlayer xGroundPlayer = this.f;
            if (xGroundPlayer == null || !xGroundPlayer.isNewAdGame()) {
                z = false;
            }
            if (z) {
                ImageView imageView = (ImageView) _$_findCachedViewById(R.id.cy4);
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                View view_$_findCachedViewById = _$_findCachedViewById(R.id._5cz_res_0x7f0acb71);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.evs);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(8);
                }
            } else {
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.cy4);
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._5cz_res_0x7f0acb71);
                if (view_$_findCachedViewById3 != null) {
                    view_$_findCachedViewById3.setVisibility(0);
                }
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.evs);
                if (view_$_findCachedViewById4 != null) {
                    view_$_findCachedViewById4.setVisibility(0);
                }
            }
            AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV = FV();
            if (adXPlayerDownloadGameViewFV != null) {
                adXPlayerDownloadGameViewFV.setVisibility(0);
            }
            MV(0);
            AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV2 = FV();
            if (adXPlayerDownloadGameViewFV2 != null) {
                adXPlayerDownloadGameViewFV2.setAdViewVisibleListener(this.o);
            }
            AdXPlayerDownloadGameView adXPlayerDownloadGameViewFV3 = FV();
            if (adXPlayerDownloadGameViewFV3 != null) {
                adXPlayerDownloadGameViewFV3.b.postDelayed(adXPlayerDownloadGameViewFV3.f, 5000L);
            }
            AdXPlayerDockPanelView adXPlayerDockPanelViewEV = EV();
            if (adXPlayerDockPanelViewEV != null) {
                adXPlayerDockPanelViewEV.setVisibility(0);
            }
            AdPushController adPushControllerZV = zV();
            if (adPushControllerZV != null) {
                adPushControllerZV.j = this.f8518t;
                adPushControllerZV.n.sendEmptyMessage(adPushControllerZV.l);
            }
            C1881290ywm c1881290ywm = C1881280ywl.LIZ;
            C19766412Ff c19766412Ff = c1881290ywm.LIZ;
            if (c19766412Ff != null) {
                str2 = c19766412Ff.LIZJ;
            } else {
                str2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendDockPanelShowEvent, creativeId:");
            sb2.append(str2);
            ALog.i("XPlayerMobHelper", StringBuilderCache.release(sb2));
            if (str2 != null) {
                C19718311yc.LIZ.onV1Event("landing_ad", "cloudgame_track_floating_exposure", C19768312Fy.LIZ(), str2, null);
            }
            C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
            if (c19766412Ff2 != null && (str3 = c19766412Ff2.LIZJ) != null) {
                C1556780qVN c1556780qVN = C19718311yc.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("refer", "xplay");
                C19766412Ff c19766412Ff3 = c1881290ywm.LIZ;
                if (c19766412Ff3 != null) {
                    str4 = c19766412Ff3.LJFF;
                }
                jSONObject.put("log_extra", str4);
                jSONObject.put("duration", this.f8518t - this.s);
                c1556780qVN.onV1Event("landing_ad", "xplay_load", jSONObject, str3, null);
            }
            C19768312Fy.LJIIIIZZ(this.f8518t, this.s);
            return;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 15) {
                if (this.A) {
                    return;
                }
                JSONObject jSONObject2 = playerEvent.LIZIZ;
                if (jSONObject2 == null || jSONObject2.optLong("left") <= 1000) {
                    HV().postDelayed(this.D, 2500L);
                    return;
                }
                return;
            }
            if (numValueOf != null && (numValueOf.intValue() == 11 || numValueOf.intValue() == 17)) {
                QmiHandler.removeCallbacks2(HV(), this.D);
                IV();
                if (playerEvent.LIZ == 11) {
                    C19768312Fy.LJIIIZ();
                    return;
                }
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 13) {
            JSONObject jSONObject3 = playerEvent.LIZIZ;
            if (jSONObject3 != null) {
                iOptInt = jSONObject3.optInt("blockCount", 0);
            }
            JSONObject jSONObject4 = playerEvent.LIZIZ;
            if (jSONObject4 != null) {
                jOptLong = jSONObject4.optLong("blockStatisticDuration", 0L);
            } else {
                jOptLong = 0;
            }
            long j = this.C + jOptLong;
            this.C = j;
            if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                if (iOptInt >= 3) {
                    C12EX.LJIIJ(R.string.__res_0x7f11b9b2, getContext());
                }
                this.C = 0L;
                return;
            }
            return;
        }
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() == 286261249) {
            C19768312Fy.LJI("", "2007", C12EX.LJ(this.f));
            wV("res_full");
            C1556780qVN c1556780qVN2 = C19718311yc.LIZ;
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("refer", "xplay");
            C1881290ywm c1881290ywm2 = C1881280ywl.LIZ;
            C19766412Ff c19766412Ff4 = c1881290ywm2.LIZ;
            if (c19766412Ff4 != null) {
                str4 = c19766412Ff4.LJFF;
            }
            jSONObject5.put("log_extra", str4);
            C19766412Ff c19766412Ff5 = c1881290ywm2.LIZ;
            if (c19766412Ff5 == null || (str = c19766412Ff5.LIZJ) == null) {
                str = "0";
            }
            c1556780qVN2.onV1Event("draw_ad", "quota_full", jSONObject5, str, null);
            AdALogHelper.LIZJ("Fallback", "reason: RES_FULL");
            return;
        }
        if (numValueOf.intValue() == 286261250) {
            C19768312Fy.LJI("", "2010", C12EX.LJ(this.f));
            wV("hit_shark");
            AdALogHelper.LIZJ("Fallback", "reason: HIT_SHARK");
            return;
        }
        if (numValueOf.intValue() == 286261251) {
            if (this.B) {
                QmiHandler.removeCallbacks2(HV(), this.D);
                IV();
                AdXPlayerCountDownView adXPlayerCountDownViewXV = xV();
                if (adXPlayerCountDownViewXV != null) {
                    adXPlayerCountDownViewXV.setVisibility(8);
                }
                MV(8);
                return;
            }
            wV("on_error_2199");
            return;
        }
        if (numValueOf.intValue() == 286261254) {
            QmiHandler.removeCallbacks2(HV(), this.D);
            if (!this.B) {
                return;
            }
            IV();
            AdXPlayerCountDownView adXPlayerCountDownViewXV2 = xV();
            if (adXPlayerCountDownViewXV2 != null) {
                adXPlayerCountDownViewXV2.setVisibility(8);
            }
            MV(8);
            return;
        }
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() != 2 && numValueOf.intValue() != 286261252 && numValueOf.intValue() != 286261255) {
            if (numValueOf.intValue() != 286261253) {
                return;
            }
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id._3k_res_0x7f0a04f3);
            if (view_$_findCachedViewById5 != null) {
                view_$_findCachedViewById5.setVisibility(0);
            }
            C12EX.LJIIIZ(false, BV(), xV(), _$_findCachedViewById(R.id._5c2_res_0x7f0acb74));
            return;
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id._3k_res_0x7f0a04f3);
        if (view_$_findCachedViewById6 != null) {
            view_$_findCachedViewById6.setVisibility(8);
        }
        C12EX.LJIIIZ(true, BV(), xV());
        if (this.B) {
            return;
        }
        C12EX.LJIIIZ(false, _$_findCachedViewById(R.id._5c2_res_0x7f0acb74));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        XGroundPlayer xGroundPlayer = this.f;
        if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            if (fragmentActivityRequireActivity != null && (onBackPressedDispatcher = fragmentActivityRequireActivity.getOnBackPressedDispatcher()) != null) {
                onBackPressedDispatcher.addCallback(new OnBackPressedCallback() { // from class: X.12G3
                    @Override // androidx.activity.OnBackPressedCallback
                    public final void handleOnBackPressed() throws JSONException {
                        AdXGroundContainer adXGroundContainer = this.LIZ;
                        if (!adXGroundContainer.A && adXGroundContainer.B) {
                            adXGroundContainer.NV();
                            XGroundPlayer xGroundPlayer2 = this.LIZ.f;
                            if (xGroundPlayer2 != null) {
                                xGroundPlayer2.pause();
                            }
                        } else {
                            FragmentActivity fragmentActivityRequireActivity2 = adXGroundContainer.requireActivity();
                            if (fragmentActivityRequireActivity2 != null) {
                                fragmentActivityRequireActivity2.finish();
                            }
                        }
                        try {
                            C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.AdXGroundContainer$onViewCreated$1", "com_ss_android_ugc_aweme_ad_xplayer_impl_AdXGroundContainer$onViewCreated$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    {
                        super(true);
                    }
                });
            }
            View view2 = this.d;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1388));
            }
        }
        this.g = (AdXPlayerDownloadDialogWebView) _$_findCachedViewById(R.id._499_res_0x7f0aca61);
        this.h = (AdXPlayerDownloadDialogHorizontalWebView) _$_findCachedViewById(R.id._49__res_0x7f0aca62);
        this.o = (AdXPlayerDownloadFloatButton) _$_findCachedViewById(R.id._5c2_res_0x7f0acb74);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.q = new AdXPlayerInstallDialogController(context, new ALambdaS870S0100000_39(this, 453), new AnonymousClass4(this));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._3p_res_0x7f0a04f8);
        if (view_$_findCachedViewById != null) {
            ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById.getLayoutParams();
            layoutParams.height = C12EX.LJII(view_$_findCachedViewById.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._3j_res_0x7f0a04f2);
        if (view_$_findCachedViewById2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view_$_findCachedViewById2.getLayoutParams();
            layoutParams2.height = C12EX.LJFF(view_$_findCachedViewById2.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams2);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.cy4);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS43S0100000_6(this, 413));
        }
        XPlayerInitMaskView xPlayerInitMaskView = (XPlayerInitMaskView) _$_findCachedViewById(R.id._3i_res_0x7f0a04f1);
        if (xPlayerInitMaskView != null) {
            xPlayerInitMaskView.setVisibility(0);
            xPlayerInitMaskView.LIZIZ();
        }
        AdXPlayerFullScreenLayout adXPlayerFullScreenLayout = (AdXPlayerFullScreenLayout) _$_findCachedViewById(R.id._3f_res_0x7f0a04ee);
        if (adXPlayerFullScreenLayout != null) {
            adXPlayerFullScreenLayout.setOnLayoutTouchListener(this.G);
        }
        AdXPlayerFullScreenLayout adXPlayerFullScreenLayout2 = (AdXPlayerFullScreenLayout) _$_findCachedViewById(R.id._3g_res_0x7f0a04ef);
        if (adXPlayerFullScreenLayout2 != null) {
            adXPlayerFullScreenLayout2.setOnLayoutTouchListener(this.G);
        }
        AdXPlayerComplianceView adXPlayerComplianceViewCV = CV();
        if (adXPlayerComplianceViewCV != null) {
            adXPlayerComplianceViewCV.setComplianceInfo(C1881280ywl.LIZ.LIZ);
        }
        C1881240ywh.LIZ.LIZ(this);
        AdXPlayerNetErrorView adXPlayerNetErrorView = (AdXPlayerNetErrorView) _$_findCachedViewById(R.id._3k_res_0x7f0a04f3);
        if (adXPlayerNetErrorView != null) {
            adXPlayerNetErrorView.LIZIZ(new Runnable() { // from class: X.12G7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C12EX.LJIIIZ(true, this.a.BV(), this.a.xV(), this.a._$_findCachedViewById(R.id._5c2_res_0x7f0acb74));
                    AdXGroundContainer adXGroundContainer = this.a;
                    if (!adXGroundContainer.B) {
                        C12EX.LJIIIZ(false, adXGroundContainer._$_findCachedViewById(R.id._5c2_res_0x7f0acb74));
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r16, android.view.ViewGroup r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainer.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
