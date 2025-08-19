package com.bytedance.bdturing;

import X.AbstractC825440WJn;
import X.C0WBE;
import X.C0WBR;
import X.C0WBV;
import X.C0WC0;
import X.C0WCB;
import X.C0WCC;
import X.C0WJB;
import X.C0WJC;
import X.C0WJE;
import X.C0WJK;
import X.C0WJM;
import X.C0WJV;
import X.C1531590pqk;
import X.C825650WKi;
import X.C826140WMf;
import X.ComponentCallbacksC823570WCi;
import X.HandlerC826170WMi;
import X.InterfaceC825430WJm;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.util.DisplayMetrics;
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
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.BdTuringVerifyActivity;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.TuringVerifyWebView;
import com.bytedance.bdturing.verify.RiskControlService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class BdTuringVerifyActivity extends AppCompatActivity implements InterfaceC825430WJm {
    public static final /* synthetic */ int s = 0;
    public AbstractC825440WJn a;
    public C826140WMf c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public ImageView h;
    public TuringVerifyWebView i;
    public CardView j;
    public C0WJB k;
    public C0WBV l;

    /* renamed from: m, reason: collision with root package name */
    public int f7448m;
    public long n;
    public C0WJE o;
    public EventReport.CloseType b = EventReport.CloseType.CLOSE_REASON_APP;
    public final C0WJM p = new C0WBE() { // from class: X.0WJM
        @Override // X.C0WBE
        public final void LIZ(int i, String str, String str2) {
        }

        @Override // X.C0WBE
        public final void LJJLL() throws JSONException {
            this.LIZ.d = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdTuringVerifyActivity bdTuringVerifyActivity = this.LIZ;
            EventReport.LJJJJI(0, jCurrentTimeMillis - bdTuringVerifyActivity.n, bdTuringVerifyActivity.a);
        }

        @Override // X.C0WBE
        public final void LJJLIIIJLLLLLLLZ(int i, String str) throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdTuringVerifyActivity bdTuringVerifyActivity = this.LIZ;
            EventReport.LJJJJI(1, jCurrentTimeMillis - bdTuringVerifyActivity.n, bdTuringVerifyActivity.a);
            BdTuringVerifyActivity bdTuringVerifyActivity2 = this.LIZ;
            bdTuringVerifyActivity2.d = false;
            bdTuringVerifyActivity2.b = EventReport.CloseType.CLOSE_REASON_PAGE_LOAD_FAILED;
            bdTuringVerifyActivity2.dismiss();
        }
    };
    public final C0WJC q = new C0WCC() { // from class: X.0WJC
        @Override // X.C0WCC
        public final void LJIIJ(String str, C0WCD c0wcd) {
        }

        @Override // X.C0WCC
        public final void LIZIZ() {
            this.LIZ.clearResource();
        }

        @Override // X.C0WCC
        public final void LJII() throws JSONException {
            TuringVerifyWebView turingVerifyWebView = this.LIZ.i;
            if (turingVerifyWebView != null) {
                turingVerifyWebView.LJII();
            }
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
                theme = bdTuringConfig.getTheme(this.LIZ.f7448m);
            } else {
                theme = null;
            }
            c0wc0.LIZLLL(1, theme);
        }

        /* JADX WARN: Removed duplicated region for block: B:58:0x0108 A[Catch: Exception -> 0x0160, TryCatch #7 {Exception -> 0x0160, blocks: (B:56:0x00cf, B:58:0x0108, B:60:0x010e, B:62:0x0118, B:64:0x011e, B:65:0x0126, B:70:0x0145), top: B:93:0x00cf }] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0118 A[Catch: Exception -> 0x0160, TryCatch #7 {Exception -> 0x0160, blocks: (B:56:0x00cf, B:58:0x0108, B:60:0x010e, B:62:0x0118, B:64:0x011e, B:65:0x0126, B:70:0x0145), top: B:93:0x00cf }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0140 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0144  */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // X.C0WCC
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJ(X.C0WC0 r19) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 375
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0WJC.LJ(X.0WC0):void");
        }

        @Override // X.C0WCC
        public final void LJIIIIZZ(int i, int i2, boolean z) throws NoSuchMethodException, SecurityException {
            final boolean z2;
            int i3;
            int i4;
            final int iRound = i2;
            final int iRound2 = i;
            final BdTuringVerifyActivity bdTuringVerifyActivity = this.LIZ;
            bdTuringVerifyActivity.d = true;
            bdTuringVerifyActivity.b = EventReport.CloseType.CLOSE_REASON_APP;
            if (!bdTuringVerifyActivity.e) {
                if (!bdTuringVerifyActivity.a.LJ() && !z) {
                    z2 = false;
                    float fLJIIIIZZ = C0WJV.LJIIIIZZ(bdTuringVerifyActivity);
                    if (iRound2 > 0 && iRound > 0) {
                        iRound2 = Math.round(iRound2 * fLJIIIIZZ);
                        iRound = Math.round(fLJIIIIZZ * iRound);
                    }
                } else {
                    z2 = true;
                    Point pointLJI = C0WJV.LJI(bdTuringVerifyActivity);
                    iRound2 = pointLJI.x;
                    iRound = pointLJI.y;
                }
                final ViewGroup.LayoutParams layoutParams = bdTuringVerifyActivity.i.getLayoutParams();
                if (bdTuringVerifyActivity.f && (i3 = layoutParams.width) > 0 && (i4 = layoutParams.height) > 0) {
                    bdTuringVerifyActivity.i.LJIIIZ(iRound2, iRound, i3, i4);
                    bdTuringVerifyActivity.f = false;
                } else {
                    TimonTransmit.android_view_View_post(bdTuringVerifyActivity.i, new Runnable() { // from class: X.0WJI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CardView cardView;
                            BdTuringVerifyActivity bdTuringVerifyActivity2 = bdTuringVerifyActivity;
                            if (bdTuringVerifyActivity2.e) {
                                return;
                            }
                            if (bdTuringVerifyActivity2.a.LIZLLL) {
                                bdTuringVerifyActivity2.h.clearAnimation();
                                bdTuringVerifyActivity2.h.setVisibility(8);
                            }
                            if (z2 && (cardView = bdTuringVerifyActivity.j) != null) {
                                cardView.setRadius(0.0f);
                            }
                            ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            layoutParams2.width = iRound2;
                            layoutParams2.height = iRound;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bdTuringVerifyActivity.i, layoutParams2);
                            bdTuringVerifyActivity.i.setVisibility(0);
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
            final BdTuringVerifyActivity bdTuringVerifyActivity = this.LIZ;
            bdTuringVerifyActivity.d = true;
            bdTuringVerifyActivity.b = EventReport.CloseType.CLOSE_REASON_APP;
            if (!bdTuringVerifyActivity.e) {
                if (!bdTuringVerifyActivity.a.LJ() && !z) {
                    z2 = false;
                } else {
                    z2 = true;
                    Point pointLJI = C0WJV.LJI(bdTuringVerifyActivity);
                    i6 = pointLJI.x;
                    i5 = pointLJI.y;
                }
                final ViewGroup.LayoutParams layoutParams = bdTuringVerifyActivity.i.getLayoutParams();
                if (bdTuringVerifyActivity.f && (i3 = layoutParams.width) > 0 && (i4 = layoutParams.height) > 0) {
                    bdTuringVerifyActivity.i.LJIIIZ(i6, i5, i3, i4);
                    bdTuringVerifyActivity.f = false;
                } else {
                    TimonTransmit.android_view_View_post(bdTuringVerifyActivity.i, new Runnable() { // from class: X.0WJH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BdTuringVerifyActivity bdTuringVerifyActivity2 = bdTuringVerifyActivity;
                            if (!bdTuringVerifyActivity2.e && bdTuringVerifyActivity2.i != null) {
                                if (bdTuringVerifyActivity2.a.LIZLLL) {
                                    bdTuringVerifyActivity2.h.clearAnimation();
                                    bdTuringVerifyActivity2.h.setVisibility(8);
                                }
                                CardView cardView = bdTuringVerifyActivity.j;
                                if (cardView != null && z2) {
                                    cardView.setRadius(0.0f);
                                }
                                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                                layoutParams2.width = i6;
                                layoutParams2.height = i5;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bdTuringVerifyActivity.i, layoutParams2);
                                bdTuringVerifyActivity.i.setVisibility(0);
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
                    CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringVerifyActivity$2", "onVerifyResult", "org/json/JSONException", ProfileManager.VERSION);
                    C0WBP.LIZIZ(e);
                }
                if (z) {
                    this.LIZ.k.onSuccess(i, jSONObject2);
                } else {
                    this.LIZ.k.LIZ(i, jSONObject2);
                }
                this.LIZ.k = null;
            }
            BdTuringVerifyActivity bdTuringVerifyActivity = this.LIZ;
            bdTuringVerifyActivity.g = true;
            bdTuringVerifyActivity.dismiss();
        }
    };
    public final ComponentCallbacksC823570WCi r = new ComponentCallbacks() { // from class: X.0WCi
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
                CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringVerifyActivity$5", "ocon22cha1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strLIZIZ = C0WC0.LIZIZ("bytedcert.orientation_changing", jSONObject, "bytedcert.orientation_changing");
            BdTuringVerifyActivity bdTuringVerifyActivity = this.a;
            bdTuringVerifyActivity.f = true;
            C0WBV c0wbv = bdTuringVerifyActivity.l;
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

    public boolean W3() {
        C825650WKi c825650WKi = C825650WKi.LIZ;
        return C825650WKi.LJIIIIZZ();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        this.o.LIZ();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.o.LIZIZ();
        super.onResume();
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
        TuringVerifyWebView turingVerifyWebView = this.i;
        if (turingVerifyWebView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(turingVerifyWebView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.i);
        } else if (W3()) {
            this.b = EventReport.CloseType.CLOSE_REASON_BACK;
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() throws JSONException {
        super.onStop();
        EventReport.LJJIJIL(this.a);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.BdTuringVerifyActivity", "com_bytedance_bdturing_BdTuringVerifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void initView() {
        this.h = (ImageView) findViewById(R.id.loading);
        this.i = (TuringVerifyWebView) findViewById(R.id._3_e_res_0x7f0ac492);
        this.j = (CardView) findViewById(R.id.z4__res_0x7f0aaa03);
        if (this.a.LJ()) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            layoutParams.width = displayMetrics.widthPixels;
            layoutParams.height = displayMetrics.heightPixels;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
            this.i.setVisibility(0);
        }
        this.i.LJI(this.p, true, this.a);
        C826140WMf c826140WMf = new C826140WMf(this.a.LIZLLL());
        this.c = c826140WMf;
        this.i.setOnTouchListener(c826140WMf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C0WJE c0wje = this.o;
        if (c0wje != null) {
            try {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c0wje.LIZLLL;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quitSafely();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.sen16.MonitorManager", "rel", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            try {
                if (this.i != null) {
                    TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), new Runnable(this) { // from class: X.0WCl
                        public CallbackRunnable _d_p;
                        public final TuringVerifyWebView a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewParent parent;
                            TuringVerifyWebView turingVerifyWebView = this.a;
                            if (turingVerifyWebView != null && (parent = turingVerifyWebView.getParent()) != null && (parent instanceof ViewGroup)) {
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
                    unregisterComponentCallbacks(this.r);
                    if (this.d) {
                        if (!this.g) {
                            X3(this.b.getName());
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
                        int i = C0WJK.LIZ[this.b.ordinal()];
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
            } finally {
                C0WBR.LIZ.LIZIZ(3, null);
                this.k = null;
                RiskControlService.INSTANCE.release();
                EventReport.LJJJJIZL(System.currentTimeMillis() - this.n, "BdTuringVerifyActivity", this.a);
                this.a = null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.BdTuringVerifyActivity", "odes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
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

    public final void X3(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("style", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringVerifyActivity", "notifyJsToClose", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String strLIZIZ = C0WC0.LIZIZ("bytedcert.goToClose", jSONObject, "bytedcert.goToClose");
        C0WBV c0wbv = this.l;
        if (c0wbv != null) {
            c0wbv.LIZ(strLIZIZ);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        RiskControlService riskControlService = RiskControlService.INSTANCE;
        this.a = riskControlService.getCurrentRequest();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d05aa);
        EventReport.LJJJJJL(this.a, getClass().getSimpleName());
        EventReport.LJJIL(C0WJV.LJII(this), this.a);
        this.k = riskControlService.getResultCallBack();
        if (this.a == null) {
            finish();
            return;
        }
        this.o = new C0WJE(this);
        this.f7448m = this.a.LJI();
        riskControlService.bindVerifyInterface(this);
        registerComponentCallbacks(this.r);
        initView();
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
        this.l = new C0WBV(this.q, this.i);
        String strLJII = this.a.LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUrl = ");
        sb.append(strLJII);
        StringBuilderCache.release(sb);
        this.i.setInterceptor(new C1531590pqk(strLJII));
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.i, strLJII);
    }
}
