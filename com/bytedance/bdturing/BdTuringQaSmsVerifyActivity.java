package com.bytedance.bdturing;

import X.AbstractC825440WJn;
import X.C0WBE;
import X.C0WBR;
import X.C0WBV;
import X.C0WC0;
import X.C0WCB;
import X.C0WCC;
import X.C0WJB;
import X.C0WJD;
import X.C0WJJ;
import X.C0WJL;
import X.C0WJV;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C825650WKi;
import X.C826140WMf;
import X.ComponentCallbacksC823550WCg;
import X.HandlerC826170WMi;
import X.InterfaceC825430WJm;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.BdTuringQaSmsVerifyActivity;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.VerifyWebView;
import com.bytedance.bdturing.verify.RiskControlService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class BdTuringQaSmsVerifyActivity extends AppCompatActivity implements InterfaceC825430WJm {
    public static final /* synthetic */ int r = 0;
    public AbstractC825440WJn a;
    public C826140WMf c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public ImageView h;
    public VerifyWebView i;
    public CardView j;
    public C0WJB k;
    public C0WBV l;

    /* renamed from: m, reason: collision with root package name */
    public int f7447m;
    public long n;
    public EventReport.CloseType b = EventReport.CloseType.CLOSE_REASON_APP;
    public final C0WJL o = new C0WBE() { // from class: X.0WJL
        @Override // X.C0WBE
        public final void LIZ(int i, String str, String str2) {
        }

        @Override // X.C0WBE
        public final void LJJLL() throws JSONException {
            this.LIZ.d = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity = this.LIZ;
            EventReport.LJJJJI(0, jCurrentTimeMillis - bdTuringQaSmsVerifyActivity.n, bdTuringQaSmsVerifyActivity.a);
        }

        @Override // X.C0WBE
        public final void LJJLIIIJLLLLLLLZ(int i, String str) throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity = this.LIZ;
            EventReport.LJJJJI(1, jCurrentTimeMillis - bdTuringQaSmsVerifyActivity.n, bdTuringQaSmsVerifyActivity.a);
            BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity2 = this.LIZ;
            bdTuringQaSmsVerifyActivity2.d = false;
            bdTuringQaSmsVerifyActivity2.b = EventReport.CloseType.CLOSE_REASON_PAGE_LOAD_FAILED;
            bdTuringQaSmsVerifyActivity2.dismiss();
        }
    };
    public final C0WJD p = new C0WCC() { // from class: X.0WJD
        @Override // X.C0WCC
        public final void LJIIJ(String str, C0WCD c0wcd) {
        }

        @Override // X.C0WCC
        public final void LIZIZ() {
            this.LIZ.clearResource();
        }

        @Override // X.C0WCC
        public final void LJIILL() {
            AbstractC825440WJn abstractC825440WJn = this.LIZ.a;
            if (abstractC825440WJn instanceof C825340WJd) {
                abstractC825440WJn.getClass();
            }
        }

        @Override // X.C0WCC
        public final void LIZLLL(C0WC0 c0wc0) {
            JSONObject jSONObject = new JSONObject();
            C01ZZ.LIZIZ("maskTime", Long.valueOf(this.LIZ.n), jSONObject);
            c0wc0.LIZLLL(1, jSONObject);
        }

        @Override // X.C0WCC
        public final void LJFF(C0WC0 c0wc0) {
            JSONObject theme;
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null) {
                theme = bdTuringConfig.getTheme(this.LIZ.f7447m);
            } else {
                theme = null;
            }
            c0wc0.LIZLLL(1, theme);
        }

        @Override // X.C0WCC
        public final void LJIIIIZZ(int i, int i2, boolean z) throws NoSuchMethodException, SecurityException {
            final boolean z2;
            int i3;
            int i4;
            final int iRound = i2;
            final int iRound2 = i;
            final BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity = this.LIZ;
            bdTuringQaSmsVerifyActivity.d = true;
            bdTuringQaSmsVerifyActivity.b = EventReport.CloseType.CLOSE_REASON_APP;
            if (!bdTuringQaSmsVerifyActivity.e) {
                if (!bdTuringQaSmsVerifyActivity.a.LJ() && !z) {
                    z2 = false;
                    float fLJIIIIZZ = C0WJV.LJIIIIZZ(bdTuringQaSmsVerifyActivity);
                    if (iRound2 > 0 && iRound > 0) {
                        iRound2 = Math.round(iRound2 * fLJIIIIZZ);
                        iRound = Math.round(fLJIIIIZZ * iRound);
                    }
                } else {
                    z2 = true;
                    Point pointLJI = C0WJV.LJI(bdTuringQaSmsVerifyActivity);
                    iRound2 = pointLJI.x;
                    iRound = pointLJI.y;
                }
                final ViewGroup.LayoutParams layoutParams = bdTuringQaSmsVerifyActivity.i.getLayoutParams();
                if (bdTuringQaSmsVerifyActivity.f && (i3 = layoutParams.width) > 0 && (i4 = layoutParams.height) > 0) {
                    bdTuringQaSmsVerifyActivity.i.LJII(iRound2, iRound, i3, i4);
                    bdTuringQaSmsVerifyActivity.f = false;
                } else {
                    TimonTransmit.android_view_View_post(bdTuringQaSmsVerifyActivity.i, new Runnable() { // from class: X.0WJG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CardView cardView;
                            BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity2 = bdTuringQaSmsVerifyActivity;
                            if (bdTuringQaSmsVerifyActivity2.e) {
                                return;
                            }
                            if (bdTuringQaSmsVerifyActivity2.a.LIZLLL) {
                                bdTuringQaSmsVerifyActivity2.h.clearAnimation();
                                bdTuringQaSmsVerifyActivity2.h.setVisibility(8);
                            }
                            if (z2 && (cardView = bdTuringQaSmsVerifyActivity.j) != null) {
                                cardView.setRadius(0.0f);
                            }
                            ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            layoutParams2.width = iRound2;
                            layoutParams2.height = iRound;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bdTuringQaSmsVerifyActivity.i, layoutParams2);
                            bdTuringQaSmsVerifyActivity.i.setVisibility(0);
                        }
                    });
                }
            }
        }

        @Override // X.C0WCC
        public final void LJIIIZ(int i, int i2, boolean z) {
            final boolean z2;
            int i3;
            int i4;
            final int i5 = i2;
            final int i6 = i;
            final BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity = this.LIZ;
            bdTuringQaSmsVerifyActivity.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeDialogV2 webContentWidth = ");
            sb.append(i6);
            sb.append(", webContentHeight = ");
            sb.append(i5);
            StringBuilderCache.release(sb);
            bdTuringQaSmsVerifyActivity.d = true;
            bdTuringQaSmsVerifyActivity.b = EventReport.CloseType.CLOSE_REASON_APP;
            if (!bdTuringQaSmsVerifyActivity.e) {
                if (!bdTuringQaSmsVerifyActivity.a.LJ() && !z) {
                    z2 = false;
                } else {
                    z2 = true;
                    Point pointLJI = C0WJV.LJI(bdTuringQaSmsVerifyActivity);
                    i6 = pointLJI.x;
                    i5 = pointLJI.y;
                }
                final ViewGroup.LayoutParams layoutParams = bdTuringQaSmsVerifyActivity.i.getLayoutParams();
                if (bdTuringQaSmsVerifyActivity.f && (i3 = layoutParams.width) > 0 && (i4 = layoutParams.height) > 0) {
                    bdTuringQaSmsVerifyActivity.i.LJII(i6, i5, i3, i4);
                    bdTuringQaSmsVerifyActivity.f = false;
                } else {
                    TimonTransmit.android_view_View_post(bdTuringQaSmsVerifyActivity.i, new Runnable() { // from class: X.0WJF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CardView cardView;
                            BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity2 = bdTuringQaSmsVerifyActivity;
                            if (!bdTuringQaSmsVerifyActivity2.e && bdTuringQaSmsVerifyActivity2.i != null) {
                                if (bdTuringQaSmsVerifyActivity2.a.LIZLLL) {
                                    bdTuringQaSmsVerifyActivity2.h.clearAnimation();
                                    bdTuringQaSmsVerifyActivity2.h.setVisibility(8);
                                }
                                if (z2 && (cardView = bdTuringQaSmsVerifyActivity.j) != null) {
                                    cardView.setRadius(0.0f);
                                }
                                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                                layoutParams2.width = i6;
                                layoutParams2.height = i5;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bdTuringQaSmsVerifyActivity.i, layoutParams2);
                                bdTuringQaSmsVerifyActivity.i.setVisibility(0);
                            }
                        }
                    });
                }
            }
        }

        @Override // X.C0WCC
        public final void LJIIJJI(String str, String str2, String str3, int i, JSONObject jSONObject) throws JSONException {
            boolean z;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            EventReport.LJJJJ(i, this.LIZ.a);
            if (this.LIZ.k != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("token", str);
                    jSONObject2.put("mobile", str2);
                    jSONObject2.put("decision", str3);
                    jSONObject2.put("query", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringQaSmsVerifyActivity$2", "onVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
                    C0WBP.LIZIZ(e);
                }
                if (z) {
                    this.LIZ.k.onSuccess(i, jSONObject2);
                } else {
                    this.LIZ.k.LIZ(i, jSONObject2);
                }
                this.LIZ.k = null;
            }
            BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity = this.LIZ;
            bdTuringQaSmsVerifyActivity.g = true;
            bdTuringQaSmsVerifyActivity.dismiss();
        }
    };
    public final ComponentCallbacksC823550WCg q = new ComponentCallbacks() { // from class: X.0WCg
        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) throws JSONException {
            int i;
            boolean z;
            int i2 = configuration.orientation;
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                } else {
                    i = 1;
                }
            } else {
                i = 2;
            }
            if (this.a.a.LJI() == 2) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canOrientation: ");
            sb.append(z);
            StringBuilderCache.release(sb);
            if (!z) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("orientation", i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringQaSmsVerifyActivity$5", "ocon22cha1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strLIZIZ = C0WC0.LIZIZ("bytedcert.orientation_changing", jSONObject, "bytedcert.orientation_changing");
            BdTuringQaSmsVerifyActivity bdTuringQaSmsVerifyActivity = this.a;
            bdTuringQaSmsVerifyActivity.f = true;
            C0WBV c0wbv = bdTuringQaSmsVerifyActivity.l;
            if (c0wbv != null) {
                c0wbv.LIZ(strLIZIZ);
            }
            EventReport.LJJIZ(i, this.a.a);
        }
    };

    @Override // X.InterfaceC825430WJm
    public final boolean isShowing() {
        return true;
    }

    @Override // X.InterfaceC825430WJm
    public final void dismiss() {
        finish();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // X.InterfaceC825430WJm
    public final synchronized void clearResource() {
        HandlerC826170WMi handlerC826170WMi = C0WBR.LIZ.LIZIZ;
        if (handlerC826170WMi != null) {
            QmiHandler.removeMessages2(handlerC826170WMi, 1);
        }
        C0WBV c0wbv = this.l;
        if (c0wbv == null) {
            return;
        }
        c0wbv.LIZIZ();
        this.l = null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        VerifyWebView verifyWebView = this.i;
        if (verifyWebView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(verifyWebView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.i);
            return;
        }
        C825650WKi c825650WKi = C825650WKi.LIZ;
        if (C825650WKi.LJIIIIZZ()) {
            this.b = EventReport.CloseType.CLOSE_REASON_BACK;
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() throws JSONException {
        super.onStop();
        EventReport.LJJIJIL(this.a);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdt.BdTuringQaSmsVerifyActivity", "com_bytedance_bdturing_BdTuringQaSmsVerifyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.BdTuringQaSmsVerifyActivity", "com_bytedance_bdturing_BdTuringQaSmsVerifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        try {
            try {
                if (this.i != null) {
                    TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), new Runnable(this) { // from class: X.0WCj
                        public CallbackRunnable _d_p;
                        public final VerifyWebView a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewParent parent;
                            VerifyWebView verifyWebView = this.a;
                            if (verifyWebView != null && (parent = verifyWebView.getParent()) != null && (parent instanceof ViewGroup)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
                            }
                        }

                        {
                            this.a = this.i;
                        }
                    });
                    this.i = null;
                }
                if (!this.e) {
                    this.e = true;
                    unregisterComponentCallbacks(this.q);
                    if (this.d) {
                        if (!this.g) {
                            W3(this.b.getName());
                        }
                        C0WCB c0wcb = C0WBR.LIZ;
                        HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
                        if (handlerC826170WMi != null) {
                            c0wcb.LIZIZ.sendMessageDelayed(handlerC826170WMi.obtainMessage(1, this), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        }
                    } else {
                        clearResource();
                        EventReport.LJJIJIIJIL(this.b, this.a);
                    }
                    if (this.k != null) {
                        int i = C0WJJ.LIZ[this.b.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    this.k.LIZ(1, null);
                                } else {
                                    this.k.LIZ(6, null);
                                }
                            } else {
                                this.k.LIZ(5, null);
                            }
                        } else {
                            this.k.LIZ(3, null);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringQaSmsVerifyActivity", "odes", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            C0WBR.LIZ.LIZIZ(3, null);
            this.k = null;
            RiskControlService.INSTANCE.release();
            EventReport.LJJJJIZL(System.currentTimeMillis() - this.n, "BdTuringQaSmsVerifyActivity", this.a);
            this.a = null;
        }
    }

    @Override // X.InterfaceC825430WJm
    public final void cancelByConflict(int i) {
        C0WJB c0wjb = this.k;
        if (c0wjb != null) {
            c0wjb.LIZ(1001, null);
            this.k = null;
        }
        dismiss();
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Throwable {
        C826140WMf c826140WMf = this.c;
        if (c826140WMf != null) {
            c826140WMf.LIZ(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void W3(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("style", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringQaSmsVerifyActivity", "notifyJsToClose", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String strLIZIZ = C0WC0.LIZIZ("bytedcert.goToClose", jSONObject, "bytedcert.goToClose");
        C0WBV c0wbv = this.l;
        if (c0wbv != null) {
            c0wbv.LIZ(strLIZIZ);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d05a7);
        RiskControlService riskControlService = RiskControlService.INSTANCE;
        AbstractC825440WJn currentRequest = riskControlService.getCurrentRequest();
        this.a = currentRequest;
        EventReport.LJJJJJL(currentRequest, "BdTuringQaSmsVerifyActivity");
        EventReport.LJJIL(C0WJV.LJII(this), this.a);
        this.k = riskControlService.getResultCallBack();
        AbstractC825440WJn abstractC825440WJn = this.a;
        if (abstractC825440WJn == null) {
            finish();
            return;
        }
        this.f7447m = abstractC825440WJn.LJI();
        riskControlService.bindVerifyInterface(this);
        registerComponentCallbacks(this.q);
        this.h = (ImageView) findViewById(R.id.loading);
        this.i = (VerifyWebView) findViewById(R.id._3_e_res_0x7f0ac492);
        this.j = (CardView) findViewById(R.id.z4__res_0x7f0aaa03);
        if (this.a.LJ()) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            layoutParams.width = displayMetrics.widthPixels;
            layoutParams.height = displayMetrics.heightPixels;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
            this.i.setVisibility(0);
        }
        this.i.LJFF(this.o);
        C826140WMf c826140WMf = new C826140WMf(this.a.LIZLLL());
        this.c = c826140WMf;
        this.i.setOnTouchListener(c826140WMf);
        if (this.a.LIZLLL) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            this.h.startAnimation(rotateAnimation);
        } else {
            this.h.setVisibility(8);
        }
        this.n = System.currentTimeMillis();
        this.l = new C0WBV(this.p, this.i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrl = ");
        sb.append(this.a.LJII());
        StringBuilderCache.release(sb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.i, this.a.LJII());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
