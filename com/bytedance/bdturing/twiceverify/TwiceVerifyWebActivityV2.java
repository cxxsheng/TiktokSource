package com.bytedance.bdturing.twiceverify;

import X.AbstractC825440WJn;
import X.C0WBE;
import X.C0WBV;
import X.C0WJO;
import X.C0WK7;
import X.C0WK8;
import X.C0WKA;
import X.C0WKY;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C825470WJq;
import X.C825480WJr;
import X.C825500WJt;
import X.C825510WJu;
import X.C825650WKi;
import X.InterfaceC825530WJw;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.TuringVerifyWebView;
import com.bytedance.bdturing.twiceverify.TwiceVerifyWebActivityV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TwiceVerifyWebActivityV2 extends AppCompatActivity {
    public TuringVerifyWebView a;
    public View b;
    public AbstractC825440WJn c;
    public long d;
    public InterfaceC825530WJw e;
    public boolean g;
    public EventReport.CloseType f = EventReport.CloseType.CLOSE_REASON_APP;
    public final C825480WJr h = new C0WKY(this) { // from class: X.0WJr
        @Override // X.C0WKY
        public final void LIZLLL() throws JSONException {
            TuringVerifyWebView turingVerifyWebView = this.LIZIZ.a;
            if (turingVerifyWebView != null) {
                turingVerifyWebView.LJII();
            }
        }

        @Override // X.C0WKY
        public final void LIZIZ(C0WC0 c0wc0) {
            JSONObject jSONObject = new JSONObject();
            C01ZZ.LIZIZ("maskTime", Long.valueOf(this.LIZIZ.d), jSONObject);
            c0wc0.LIZLLL(1, jSONObject);
        }

        @Override // X.C0WKY
        public final void LIZJ(int i, String str) throws JSONException {
            InterfaceC825530WJw interfaceC825530WJw = this.LIZIZ.e;
            if (interfaceC825530WJw != null) {
                if (i == 0) {
                    ((C825500WJt) interfaceC825530WJw).LIZIZ();
                } else {
                    ((C825500WJt) interfaceC825530WJw).LIZ(i, str);
                }
                this.LIZIZ.e = null;
            }
            this.LIZIZ.finish();
        }
    };
    public final C825470WJq i = new C0WBE() { // from class: X.0WJq
        @Override // X.C0WBE
        public final void LJJLL() {
            TwiceVerifyWebActivityV2 twiceVerifyWebActivityV2 = this.LIZ;
            twiceVerifyWebActivityV2.g = false;
            TuringVerifyWebView turingVerifyWebView = twiceVerifyWebActivityV2.a;
            if (turingVerifyWebView != null) {
                turingVerifyWebView.setVisibility(0);
            }
            View view = twiceVerifyWebActivityV2.b;
            if (view != null) {
                view.setVisibility(0);
            }
        }

        @Override // X.C0WBE
        public final void LJJLIIIJLLLLLLLZ(int i, String str) {
            TwiceVerifyWebActivityV2 twiceVerifyWebActivityV2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ERROR:");
            sb.append(i);
            sb.append(";MSG:");
            sb.append(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(twiceVerifyWebActivityV2, StringBuilderCache.release(sb), 1));
            if (C825510WJu.LIZ().LIZ != null) {
                C825510WJu.LIZ().LIZ.dismissLoading();
            }
            TwiceVerifyWebActivityV2 twiceVerifyWebActivityV22 = this.LIZ;
            twiceVerifyWebActivityV22.f = EventReport.CloseType.CLOSE_REASON_PAGE_LOAD_FAILED;
            twiceVerifyWebActivityV22.finish();
        }

        @Override // X.C0WBE
        public final void LIZ(int i, String str, String str2) {
            this.LIZ.g = true;
        }
    };

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!this.g) {
            C825650WKi c825650WKi = C825650WKi.LIZ;
            if (!C825650WKi.LJIIIIZZ()) {
                return;
            }
        }
        this.f = EventReport.CloseType.CLOSE_REASON_BACK;
        super.onBackPressed();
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
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdt.twi1.TwiceVerifyWebActivityV2", "com_bytedance_bdturing_twiceverify_TwiceVerifyWebActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.twi1.TwiceVerifyWebActivityV2", "com_bytedance_bdturing_twiceverify_TwiceVerifyWebActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        setFinishOnTouchOutside(false);
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.width = UIUtils.getScreenWidth(this);
        C825510WJu.LIZ().getClass();
        layoutParams.height = (int) UIUtils.dip2Px(this, 304.0f);
        AbstractC825440WJn abstractC825440WJn = this.c;
        if (abstractC825440WJn != null) {
            if (abstractC825440WJn instanceof C0WK8) {
                layoutParams.height = (int) UIUtils.dip2Px(this, 290.0f);
            } else if (abstractC825440WJn instanceof C0WK7) {
                layoutParams.height = (int) UIUtils.dip2Px(this, 304.0f);
            } else if (abstractC825440WJn instanceof C0WKA) {
                layoutParams.height = (int) UIUtils.dip2Px(this, 272.0f);
            }
        }
        getWindowManager().updateViewLayout(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, layoutParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.e != null) {
            int i = C0WJO.LIZ[this.f.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((C825500WJt) this.e).LIZ(1, "closed by unknown reason");
                    } else {
                        ((C825500WJt) this.e).LIZ(6, "closed by app");
                    }
                } else {
                    ((C825500WJt) this.e).LIZ(3, "web page load failed");
                }
            } else {
                ((C825500WJt) this.e).LIZ(2, "user close");
            }
        }
        this.a = null;
        this.e = null;
        C825510WJu c825510WJuLIZ = C825510WJu.LIZ();
        c825510WJuLIZ.LIZIZ = null;
        c825510WJuLIZ.LIZJ = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String strLJII;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d05a9);
        this.e = C825510WJu.LIZ().LIZIZ;
        if (C825510WJu.LIZ().LIZ != null) {
            C825510WJu.LIZ().LIZ.LIZ(this);
        }
        this.c = C825510WJu.LIZ().LIZJ;
        this.b = findViewById(R.id._0su_res_0x7f0aae6d);
        if (this.a == null) {
            TuringVerifyWebView turingVerifyWebView = (TuringVerifyWebView) findViewById(R.id.bu5);
            this.a = turingVerifyWebView;
            turingVerifyWebView.LJI(this.i, true, this.c);
        }
        TuringVerifyWebView turingVerifyWebView2 = this.a;
        if (turingVerifyWebView2 != null) {
            turingVerifyWebView2.setVisibility(4);
        }
        View view = this.b;
        if (view != null) {
            view.setVisibility(4);
        }
        this.a.getSettings().setJavaScriptEnabled(true);
        new C0WBV(this.h, this.a);
        AbstractC825440WJn abstractC825440WJn = this.c;
        if (abstractC825440WJn != null) {
            strLJII = abstractC825440WJn.LJII();
        } else {
            strLJII = "";
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.a, strLJII);
        EventReport.LJJIJL(this.c);
        C825510WJu.LIZ().getClass();
        this.d = System.currentTimeMillis();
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
