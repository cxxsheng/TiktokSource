package com.bytedance.ug.sdk.luckycat.impl.browser;

import X.C1150260fvh;
import X.C1156720g67;
import X.C1157030g6c;
import X.C1157070g6g;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298340jmX;
import X.C1554790qSA;
import X.C19843412dh;
import X.C19843512di;
import X.C1CT6;
import X.C1CT7;
import X.C1CT8;
import X.C1CT9;
import X.C1CTD;
import X.C1CTO;
import X.C969180bDd;
import X.InterfaceC1154390g2M;
import X.InterfaceC969190bDe;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.ILifeCyclePageView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class LuckyCatBrowserActivity extends AppCompatActivity implements InterfaceC969190bDe, ILifeCyclePageView, InterfaceC1154390g2M {
    public boolean a;
    public String b;
    public String c;
    public TextView d;
    public ImageView e;
    public boolean f;
    public boolean g;
    public String h;
    public String i;
    public boolean j;
    public boolean k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f8124m;
    public View n;
    public TextView o;
    public TextView p;
    public TextView q;
    public C19843412dh r;
    public C1CT8 s;

    /* renamed from: t, reason: collision with root package name */
    public C1CT6 f8125t;
    public C1157030g6c u;
    public final ACListenerS40S0100000_2 v = new ACListenerS40S0100000_2(this, 1177);

    public final Uri X3() {
        C1157030g6c c1157030g6c = this.u;
        if (c1157030g6c instanceof C1157030g6c) {
            return c1157030g6c.o;
        }
        return null;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f010275, R.anim.__res_0x7f010274);
    }

    @Override // X.InterfaceC969190bDe
    public final boolean LLLJIL() {
        C1157030g6c c1157030g6c = this.u;
        if ((c1157030g6c instanceof C1157030g6c) && c1157030g6c != null) {
            C1157070g6g c1157070g6g = c1157030g6c.f2965m;
            if (c1157070g6g != null && c1157070g6g.LIZLLL != null) {
                c1157070g6g.LIZLLL.LJ(c1157070g6g.LIZ);
                return true;
            }
            return true;
        }
        return false;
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

    public final void W3() {
        Intent intentLIZJ;
        if (isFinishing()) {
            return;
        }
        if (this.k && isTaskRoot() && (intentLIZJ = C1554790qSA.LIZJ(this, getPackageName())) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentLIZJ);
        }
        finish();
    }

    public final C19843512di Y3() {
        C19843512di c19843512di = new C19843512di();
        if (this.a) {
            c19843512di.LIZIZ = true;
            c19843512di.LIZ(R.color.__res_0x7f0615d2);
        }
        if (!TextUtils.isEmpty(this.c)) {
            if ("black".equals(this.c)) {
                c19843512di.LIZJ = true;
            } else if ("white".equals(this.c)) {
                c19843512di.LIZJ = false;
            }
        }
        if (!this.a) {
            c19843512di.LIZ(R.color.__res_0x7f0615d3);
        }
        return c19843512di;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.ILifeCyclePageView
    public final JSONObject getLifeCyclePageInfo() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            C1157030g6c c1157030g6c = this.u;
            if (c1157030g6c instanceof C1157030g6c) {
                str = c1157030g6c.g;
            } else {
                str = null;
            }
            jSONObject.put("url", str);
            jSONObject.put("page_type", "lifecycle");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "getLifeCyclePageInfo", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        ViewGroup viewGroup;
        super.onContentChanged();
        C19843412dh c19843412dh = this.r;
        if (c19843412dh != null && c19843412dh.LJ && (viewGroup = (ViewGroup) c19843412dh.LIZ.findViewById(android.R.id.content)) != null) {
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            c19843412dh.LIZJ = childAt;
            if (C19843412dh.LJFF && childAt != null) {
                childAt.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (isFinishing()) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
                if (inputMethodManager != null && inputMethodManager.isActive()) {
                    inputMethodManager.hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getWindowToken(), 0);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "hikboa", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "com_bytedance_ug_sdk_luckycat_impl_browser_LuckyCatBrowserActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "com_bytedance_ug_sdk_luckycat_impl_browser_LuckyCatBrowserActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void a4() {
        if (TextUtils.equals("back_btn", "back_btn") && !this.g) {
            C1156720g67.LJFF(this.d, 0);
            return;
        }
        if (TextUtils.equals(MiPushMessage.KEY_TITLE, "back_btn")) {
            C1156720g67.LJFF(this.q, 0);
            return;
        }
        if (TextUtils.equals("title_bar", "back_btn")) {
            C1156720g67.LJFF(this.f8124m, 0);
            C1156720g67.LJFF(this.n, 0);
        } else {
            if (!TextUtils.equals("right_text", "back_btn")) {
                return;
            }
            C1156720g67.LJFF(this.p, 0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        WebView webView;
        if (C969180bDd.LIZ(this) && C969180bDd.LIZIZ(this)) {
            return;
        }
        if (this.j) {
            W3();
            return;
        }
        if (this.e.getVisibility() != 0) {
            TimonTransmit.android_view_View_postDelayed(this.e, new Runnable() { // from class: X.1CTN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if ("back_arrow".equals(this.a.i)) {
                        this.a.e.setVisibility(0);
                    }
                }
            }, 300L);
        }
        C1157030g6c c1157030g6c = this.u;
        if ((c1157030g6c instanceof C1157030g6c) && c1157030g6c != null && (webView = c1157030g6c.c) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
        } else {
            W3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity.init():void");
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        TextView textView = this.q;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void Z3(String str) {
        if (TextUtils.equals("back_btn", str)) {
            C1156720g67.LJFF(this.d, 8);
            return;
        }
        if (TextUtils.equals(MiPushMessage.KEY_TITLE, str)) {
            C1156720g67.LJFF(this.q, 8);
            return;
        }
        if (TextUtils.equals("title_bar", str)) {
            C1156720g67.LJFF(this.f8124m, 8);
            C1156720g67.LJFF(this.n, 8);
        } else {
            if (!TextUtils.equals("right_text", str)) {
                return;
            }
            C1156720g67.LJFF(this.p, 8);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Locale locale = LuckyCatConfigManager.getInstance().getLocale();
                if (locale != null) {
                    Configuration configuration = context.getResources().getConfiguration();
                    configuration.setLocale(locale);
                    configuration.setLocales(new LocaleList(locale));
                    context = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "updateResources", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(context);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "INVOKESPECIAL_com_bytedance_ug_sdk_luckycat_impl_browser_LuckyCatBrowserActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        try {
            Locale locale = LuckyCatConfigManager.getInstance().getLocale();
            if (locale != null) {
                Configuration configuration2 = getResources().getConfiguration();
                configuration2.locale = locale;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(getResources(), configuration2, getResources().getDisplayMetrics());
                Resources resources = getApplicationContext().getResources();
                Configuration configuration3 = resources.getConfiguration();
                configuration3.locale = locale;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration3, resources.getDisplayMetrics());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "updateLocale", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.a = getIntent().getBooleanExtra("hide_status_bar", false);
        this.c = getIntent().getStringExtra("status_bar_text_color");
        this.b = getIntent().getStringExtra("status_bar_bg_color");
        requestWindowFeature(10);
        Intent intent = getIntent();
        Window window = getWindow();
        if (intent != null && intent.getBooleanExtra("translucent_navigationbar", false) && window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 134217728);
        }
        try {
            C19843412dh c19843412dh = new C19843412dh(this, Y3());
            this.r = c19843412dh;
            c19843412dh.LIZJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserActivity", "com_bytedance_ug_sdk_luckycat_impl_browser_LuckyCatBrowserActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.__res_0x7f010273, R.anim.__res_0x7f010275);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2352);
        init();
        String stringExtra = getIntent().getStringExtra("soft_input_mode");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (!stringExtra.equals("adjust_resize")) {
            if (!stringExtra.equals("adjust_pan")) {
                i = 48;
            } else {
                i = 32;
            }
        } else {
            i = 16;
        }
        getWindow().setSoftInputMode(i);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(-1));
        }
        C19843412dh.LIZIZ(getWindow(), true);
        C1CT9 c1ct9 = new C1CT9();
        C1CT8 c1ct8LIZ = new C1CT7().LIZ();
        c1ct8LIZ.LJ = c1ct9.LIZ;
        c1ct8LIZ.LIZ(c1ct9);
        c1ct8LIZ.LIZ(new C1CTO());
        c1ct8LIZ.LIZ(new C1298340jmX(this));
        this.s = c1ct8LIZ;
        c1ct9.LIZIZ = c1ct8LIZ;
        this.f8125t = new C1CT6(this);
        if (LuckyCatConfigManager.getInstance().isUseSwipeOverlay()) {
            this.f8125t.setBackgroundDrawable(c1ct9.LIZ);
            C1CT6 c1ct6 = this.f8125t;
            c1ct6.q = new C1CTD();
            c1ct6.LIZ(this);
            C1CT8 c1ct8 = this.s;
            RenamedArrayMap renamedArrayMap = c1ct6.b;
            if (renamedArrayMap != null) {
                int i2 = c1ct8.LIZ;
                c1ct8.LJFF = c1ct6;
                renamedArrayMap.put(Integer.valueOf(i2), c1ct8);
            }
            this.f8125t.o = new C1150260fvh();
        }
        if (this.a && i != 48) {
            final View childAt = ((ViewGroup) findViewById(android.R.id.content)).getChildAt(0);
            new ViewTreeObserver.OnGlobalLayoutListener(childAt) { // from class: X.0WUu
                public final WeakReference<View> a;
                public ViewTreeObserver b;
                public int c;
                public final ViewGroup.LayoutParams d;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int stableInsetTop;
                    View view = this.a.get();
                    if (view == null) {
                        if (this.b.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(this.b, this);
                            return;
                        }
                        return;
                    }
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
                    WindowInsets rootWindowInsets = view.getRootWindowInsets();
                    if (rootWindowInsets == null || rootWindowInsets.getStableInsetTop() == rect.top) {
                        stableInsetTop = rect.bottom;
                    } else {
                        int stableInsetTop2 = rootWindowInsets.getStableInsetTop();
                        int i3 = rect.top;
                        if (stableInsetTop2 < i3) {
                            stableInsetTop = rect.bottom - (i3 - rootWindowInsets.getStableInsetTop());
                        } else {
                            stableInsetTop = rect.bottom;
                        }
                    }
                    if (stableInsetTop == this.c) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = this.d;
                    layoutParams.height = stableInsetTop;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    this.c = stableInsetTop;
                }

                {
                    if (childAt != null) {
                        this.a = new WeakReference<>(childAt);
                        this.b = childAt.getViewTreeObserver();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.b, this);
                        this.d = childAt.getLayoutParams();
                    }
                }
            };
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r12, java.lang.String[] r13, int[] r14) {
        /*
            r11 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            r3 = 102611(0x190d3, float:1.43789E-40)
            r7 = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r1 = 1
            if (r0 != 0) goto L5a
            r0 = 3
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r2 = 0
            r8[r2] = r0
            r8[r1] = r13
            r0 = 2
            r8[r0] = r14
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L5a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r10.<init>(r2, r0)
            r0 = 279743642(0x10ac8c9a, float:6.805867E-29)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r5 = "androidx/appcompat/app/AppCompatActivity"
            java.lang.String r6 = "onRequestPermissionsResult"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L5a
        L52:
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            r0.onRequestPermissionsResult(r7, r13, r14, r1)
            return
        L5a:
            super.onRequestPermissionsResult(r12, r13, r14)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
