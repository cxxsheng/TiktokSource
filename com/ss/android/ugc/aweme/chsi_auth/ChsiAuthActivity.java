package com.ss.android.ugc.aweme.chsi_auth;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1438405dL;
import X.C1541590q6s;
import X.C1780950wKw;
import X.C1878450ysC;
import X.C831790WdK;
import X.C854280XWl;
import X.InterfaceC1018500cVB;
import X.InterfaceC13470058v;
import Y.ACListenerS16S0200000_2;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.chsi_auth.ChsiAuthActivity;
import com.ss.android.ugc.aweme.chsi_auth.ChsiInfoCheckDialogFragment;
import com.ss.android.ugc.aweme.chsi_auth.ChsiOcrResponse;
import com.ss.android.ugc.aweme.chsi_auth.GuideEntity;
import com.ss.android.ugc.aweme.chsi_auth.JsbInputParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class ChsiAuthActivity extends AppCompatActivity implements Handler.Callback {
    public static InterfaceC1018500cVB x;
    public GuideEntity a;
    public GuideEntity b;
    public String c;
    public int d = 3;
    public LinearLayout e;
    public boolean f;
    public boolean g;
    public TextView h;
    public boolean i;
    public final TransmitHandler j;
    public RelativeLayout k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public C854280XWl f8908m;
    public LinearLayout n;
    public AppCompatImageView o;
    public Bitmap p;
    public DmtLoadingDialog q;
    public final PthreadHandlerThreadV2 r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public JsbInputParam f8909t;
    public boolean u;
    public int v;
    public String w;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            Y3(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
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

    public ChsiAuthActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "ChsiAuthActivity_<init>_countDownHandler");
        this.j = transmitHandler;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("chsiResultThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.r = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(transmitHandler2, "ChsiAuthActivity_<init>_chsiResultHandler");
        this.s = transmitHandler2;
        this.v = 2;
        this.w = "";
    }

    public final void W3() {
        final WebView webView;
        C854280XWl c854280XWl = this.f8908m;
        if (c854280XWl != null && (webView = c854280XWl.getWebView()) != null) {
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(this);
            this.q = dmtLoadingDialog;
            dmtLoadingDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0cV9
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent.getAction() == 1) {
                        return true;
                    }
                    return false;
                }
            });
            DmtLoadingDialog dmtLoadingDialog2 = this.q;
            if (dmtLoadingDialog2 != null) {
                dmtLoadingDialog2.setCancelable(false);
            }
            DmtLoadingDialog dmtLoadingDialog3 = this.q;
            if (dmtLoadingDialog3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog3);
            }
            webView.scrollTo(0, 600);
            TimonTransmit.android_view_View_postDelayed(webView, new Runnable() { // from class: X.0cVD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    webView.setDrawingCacheEnabled(true);
                    webView.buildDrawingCache();
                    this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(webView.getDrawingCache());
                    webView.destroyDrawingCache();
                    webView.setDrawingCacheEnabled(false);
                    this.s.sendEmptyMessage(1);
                }
            }, 300L);
        }
    }

    public final void X3() {
        ViewParent parent;
        ViewGroup viewGroup;
        this.i = false;
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            parent = linearLayout.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.e);
        }
        this.e = null;
        this.h = null;
    }

    public final void d4() {
        String securityUrl;
        if (this.u) {
            W3();
            return;
        }
        JsbInputParam jsbInputParam = this.f8909t;
        if (jsbInputParam == null || (securityUrl = jsbInputParam.getSecurityUrl()) == null) {
            securityUrl = "";
        }
        C1438405dL c1438405dL = ChsiAuthCenterDialogFragment.Companion;
        Boolean bool = Boolean.FALSE;
        c1438405dL.getClass();
        ChsiAuthCenterDialogFragment chsiAuthCenterDialogFragmentLIZ = C1438405dL.LIZ(bool, "用户信息保护声明", "已阅读并同意", "个人信息授权与保护声明", securityUrl, "同意并认证身份", "不同意");
        chsiAuthCenterDialogFragmentLIZ.setCancelable(false);
        chsiAuthCenterDialogFragmentLIZ.setCallback(new InterfaceC13470058v() { // from class: X.0cV7
            @Override // X.InterfaceC13470058v
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC13470058v
            public final void LIZ() {
                this.LIZ.Z3(true);
                this.LIZ.W3();
            }
        });
        chsiAuthCenterDialogFragmentLIZ.show(getSupportFragmentManager(), "chsi");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        WebView webView;
        WebView webView2;
        if (!this.i) {
            C854280XWl c854280XWl = this.f8908m;
            if (c854280XWl != null && (webView = c854280XWl.getWebView()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
                C854280XWl c854280XWl2 = this.f8908m;
                if (c854280XWl2 != null && (webView2 = c854280XWl2.getWebView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView2);
                    return;
                }
                return;
            }
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.chsi_auth.ChsiAuthActivity", "com_ss_android_ugc_aweme_chsi_auth_ChsiAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.chsi_auth.ChsiAuthActivity", "com_ss_android_ugc_aweme_chsi_auth_ChsiAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        WebView webView;
        super.onDestroy();
        int i = this.v;
        if (i == 0) {
            InterfaceC1018500cVB interfaceC1018500cVB = x;
            if (interfaceC1018500cVB != null) {
                interfaceC1018500cVB.onSuccess();
            }
        } else {
            InterfaceC1018500cVB interfaceC1018500cVB2 = x;
            if (interfaceC1018500cVB2 != null) {
                interfaceC1018500cVB2.onFail(i, this.w);
            }
        }
        if (this.f8908m != null) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.removeSessionCookies(null);
            cookieManager.removeAllCookie();
            cookieManager.flush();
        }
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        C854280XWl c854280XWl = this.f8908m;
        if (c854280XWl != null && (webView = c854280XWl.getWebView()) != null) {
            webView.destroy();
        }
        ImmersionBar.with(this).destroy();
        this.r.quitSafely();
        QmiHandler.removeCallbacksAndMessages2(this.s, null);
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
    }

    public final void Z3(boolean z) {
        Drawable drawable;
        this.u = z;
        if (z) {
            AppCompatImageView appCompatImageView = this.o;
            if (appCompatImageView != null) {
                appCompatImageView.setPadding(0, 0, 0, 0);
            }
            drawable = C831790WdK.LIZ(this, R.drawable.__res_0x7f082b89, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060156));
        } else {
            int iLIZ = (int) C1878450ysC.LIZ(this, 2.0f);
            AppCompatImageView appCompatImageView2 = this.o;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
            }
            drawable = ContextCompat.getDrawable(this, R.drawable.__res_0x7f080aa3);
        }
        AppCompatImageView appCompatImageView3 = this.o;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setImageDrawable(drawable);
        }
    }

    public final void Y3(Message msg) throws IOException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i != 1) {
            if (i == 2) {
                int i2 = this.d - 1;
                this.d = i2;
                if (i2 > 0) {
                    TextView textView = this.h;
                    if (textView != null) {
                        textView.setText(String.valueOf(i2));
                    }
                    this.j.sendEmptyMessageDelayed(2, 1000L);
                    return;
                }
                X3();
                return;
            }
            return;
        }
        Bitmap bitmap = this.p;
        if (bitmap == null) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.s, null);
        byte[] bArrLIZ = C1780950wKw.LIZ(51200, bitmap);
        if (bArrLIZ == null) {
            return;
        }
        String strEncodeToString = Base64.encodeToString(bArrLIZ, 2);
        ChsiOcrApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ChsiOcrApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Intrinsics.checkNotNull(strEncodeToString);
        final ChsiOcrResponse chsiOcrResponseBody = ((ChsiOcrApi) objCreate).fetchOCRResult(2, strEncodeToString).execute().body();
        TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0cDv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C522101tw c522101twLJJLIIIJLJLI;
                DmtLoadingDialog dmtLoadingDialog = this.a.q;
                if (dmtLoadingDialog != null) {
                    dmtLoadingDialog.dismiss();
                }
                C1007820cDx c1007820cDx = ChsiInfoCheckDialogFragment.Companion;
                final ChsiAuthActivity chsiAuthActivity = this.a;
                JsbInputParam jsbInputParam = chsiAuthActivity.f8909t;
                AnonymousClass0529 anonymousClass0529 = new AnonymousClass0529() { // from class: X.0cDw
                    @Override // X.AnonymousClass0529
                    public final void LIZJ() {
                        chsiAuthActivity.d4();
                    }

                    @Override // X.AnonymousClass0529
                    public final void LIZ() {
                        ChsiAuthActivity chsiAuthActivity2 = chsiAuthActivity;
                        chsiAuthActivity2.v = 0;
                        chsiAuthActivity2.c4("", true);
                    }

                    @Override // X.AnonymousClass0529
                    public final void LIZIZ(String failureMsg) {
                        Intrinsics.checkNotNullParameter(failureMsg, "failureMsg");
                        ChsiAuthActivity chsiAuthActivity2 = chsiAuthActivity;
                        chsiAuthActivity2.v = 1;
                        chsiAuthActivity2.w = failureMsg;
                        chsiAuthActivity2.c4(failureMsg, false);
                    }
                };
                c1007820cDx.getClass();
                ChsiInfoCheckDialogFragment chsiInfoCheckDialogFragment = new ChsiInfoCheckDialogFragment();
                chsiInfoCheckDialogFragment.jsbInputParam = jsbInputParam;
                chsiInfoCheckDialogFragment.chsiInfoCheckCallback = anonymousClass0529;
                ChsiOcrResponse chsiOcrResponse = chsiOcrResponseBody;
                if (chsiOcrResponse != null) {
                    c522101twLJJLIIIJLJLI = chsiOcrResponse.LJJLIIIJLJLI();
                } else {
                    c522101twLJJLIIIJLJLI = null;
                }
                chsiInfoCheckDialogFragment.setCurOcrData(c522101twLJJLIIIJLJLI);
                chsiInfoCheckDialogFragment.setCancelable(false);
                chsiInfoCheckDialogFragment.show(this.a.getSupportFragmentManager(), "chsiInfoCheck");
            }
        });
    }

    public final void a4(GuideEntity guideEntity) {
        int height;
        if (guideEntity == null || this.i) {
            return;
        }
        this.i = true;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.04fu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1199504fu.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1199504fu viewOnClickListenerC1199504fu, View view) {
                String simpleName;
                viewOnClickListenerC1199504fu.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1199504fu.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.chsi_auth.ChsiAuthActivity$showGuideView$1$1", "com_ss_android_ugc_aweme_chsi_auth_ChsiAuthActivity$showGuideView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.e = linearLayout;
        View view = new View(this);
        RelativeLayout relativeLayout = this.k;
        if (relativeLayout != null) {
            height = relativeLayout.getHeight();
        } else {
            height = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (height * guideEntity.getOffset()) / 100);
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 != null) {
            linearLayout2.addView(view, layoutParams);
        }
        final SmartImageView smartImageView = new SmartImageView(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMarginStart((int) C1878450ysC.LIZ(this, 16.0f));
        layoutParams2.setMarginEnd((int) C1878450ysC.LIZ(this, 16.0f));
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 != null) {
            linearLayout3.addView(smartImageView, layoutParams2);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) guideEntity.getPic());
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0cV6
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view2, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view2) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                if (this.LIZIZ.k != null && imageInfo != null) {
                    int width = imageInfo.getWidth();
                    int height2 = imageInfo.getHeight();
                    if (width > 0 && height2 > 0) {
                        int width2 = (int) ((r2.getWidth() - ((int) C1878450ysC.LIZ(this.LIZIZ, 32.0f))) * (height2 / width));
                        ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                        SmartImageView smartImageView2 = smartImageView;
                        layoutParams3.height = width2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams3);
                    }
                }
            }
        });
        this.d = 3;
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(17);
        linearLayout4.setBackground(ContextCompat.getDrawable(this, R.drawable.__res_0x7f080aa4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS16S0200000_2(linearLayout4, this, 347));
        TextView textView = new TextView(linearLayout4.getContext());
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setText("知道了(");
        TextView textView2 = new TextView(linearLayout4.getContext());
        textView2.setTextSize(15.0f);
        textView2.setTextColor(-1);
        textView2.setText(String.valueOf(this.d));
        this.h = textView2;
        TextView textView3 = new TextView(linearLayout4.getContext());
        textView3.setTextSize(15.0f);
        textView3.setTextColor(-1);
        textView3.setText(")");
        linearLayout4.addView(textView);
        linearLayout4.addView(this.h);
        linearLayout4.addView(textView3);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) C1878450ysC.LIZ(this, 104.0f), (int) C1878450ysC.LIZ(this, 37.0f));
        LinearLayout linearLayout5 = this.e;
        if (linearLayout5 != null) {
            linearLayout5.addView(linearLayout4, layoutParams3);
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout relativeLayout2 = this.k;
        if (relativeLayout2 != null) {
            relativeLayout2.addView(this.e, layoutParams4);
        }
        this.j.sendEmptyMessageDelayed(2, 1000L);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String chsiOriginUrl;
        GuideEntity homepageGuide;
        GuideEntity infoGuide;
        String urlRegular;
        AuthConfig authConfig;
        AuthConfigEntity bottomBar;
        GuideConfig guideConfig;
        GuideConfig guideConfig2;
        String name = ChsiAuthActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00e0);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("configInfo")) == null) {
            stringExtra = "{}";
        }
        try {
            JsbInputParam jsbInputParam = (JsbInputParam) JsonUtil.parseObject(stringExtra, JsbInputParam.class);
            this.f8909t = jsbInputParam;
            if (jsbInputParam == null || (guideConfig2 = jsbInputParam.getGuideConfig()) == null) {
                homepageGuide = null;
            } else {
                homepageGuide = guideConfig2.getHomepageGuide();
            }
            this.a = homepageGuide;
            JsbInputParam jsbInputParam2 = this.f8909t;
            if (jsbInputParam2 != null && (guideConfig = jsbInputParam2.getGuideConfig()) != null) {
                infoGuide = guideConfig.getInfoGuide();
            } else {
                infoGuide = null;
            }
            this.b = infoGuide;
            JsbInputParam jsbInputParam3 = this.f8909t;
            if (jsbInputParam3 != null && (authConfig = jsbInputParam3.getAuthConfig()) != null && (bottomBar = authConfig.getBottomBar()) != null) {
                urlRegular = bottomBar.getUrlRegular();
            } else {
                urlRegular = null;
            }
            this.c = urlRegular;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.chsi_auth.ChsiAuthActivity", "com_ss_android_ugc_aweme_chsi_auth_ChsiAuthActivity__onCreate$___twin___", "org/json/JSONException", ProfileManager.VERSION);
            finish();
        }
        this.k = (RelativeLayout) findViewById(R.id.dlf);
        View viewFindViewById = findViewById(R.id.dln);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams != null) {
            StatusBarUtils.getStatusBarHeight(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
        View viewFindViewById2 = findViewById(R.id.dlk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 342));
        View viewFindViewById3 = findViewById(R.id.dlm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, this, 343));
        this.n = (LinearLayout) findViewById(R.id.dlg);
        this.o = (AppCompatImageView) findViewById(R.id.dli);
        View viewFindViewById4 = findViewById(R.id.dlj);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.dlh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        AppCompatImageView appCompatImageView2 = this.o;
        if (appCompatImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView2, new ACListenerS16S0200000_2(appCompatImageView2, this, 344));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS16S0200000_2(viewFindViewById4, this, 345));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS16S0200000_2(viewFindViewById5, this, 346));
        this.l = (FrameLayout) findViewById(R.id.dll);
        if (this.f8908m == null) {
            this.f8908m = new C854280XWl(this, null, 0);
        }
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            frameLayout.addView(this.f8908m, 0);
        }
        C854280XWl c854280XWl = this.f8908m;
        if (c854280XWl != null) {
            BulletWebViewClient bulletWebViewClient = new BulletWebViewClient() { // from class: X.0cVE
                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    String urlRegular2;
                    String urlRegular3;
                    ChsiAuthActivity chsiAuthActivity = this.b;
                    if (str == null) {
                        chsiAuthActivity.getClass();
                    } else {
                        GuideEntity guideEntity = chsiAuthActivity.a;
                        String pic = null;
                        if (guideEntity != null && !chsiAuthActivity.f) {
                            String urlRegular4 = guideEntity.getUrlRegular();
                            GuideEntity guideEntity2 = chsiAuthActivity.a;
                            if (guideEntity2 != null) {
                                pic = guideEntity2.getPic();
                            }
                            if (urlRegular4 != null && pic != null) {
                                GuideEntity guideEntity3 = chsiAuthActivity.a;
                                if (guideEntity3 == null || (urlRegular3 = guideEntity3.getUrlRegular()) == null) {
                                    urlRegular3 = "^https:\\/\\/my\\.chsi\\.com\\.cn\\/archive\\/wap\\/index\\.action";
                                }
                                if (Pattern.matches(urlRegular3, str)) {
                                    chsiAuthActivity.f = true;
                                    chsiAuthActivity.a4(chsiAuthActivity.a);
                                }
                            }
                        } else {
                            GuideEntity guideEntity4 = chsiAuthActivity.b;
                            if (guideEntity4 != null && !chsiAuthActivity.g) {
                                String urlRegular5 = guideEntity4.getUrlRegular();
                                GuideEntity guideEntity5 = chsiAuthActivity.b;
                                if (guideEntity5 != null) {
                                    pic = guideEntity5.getPic();
                                }
                                if (urlRegular5 != null && pic != null) {
                                    GuideEntity guideEntity6 = chsiAuthActivity.b;
                                    if (guideEntity6 == null || (urlRegular2 = guideEntity6.getUrlRegular()) == null) {
                                        urlRegular2 = "^https:\\/\\/my\\.chsi\\.com\\.cn\\/archive\\/wap\\/gdjy\\/index\\.action";
                                    }
                                    if (Pattern.matches(urlRegular2, str)) {
                                        chsiAuthActivity.g = true;
                                        chsiAuthActivity.a4(chsiAuthActivity.b);
                                    }
                                }
                            }
                        }
                    }
                    ChsiAuthActivity chsiAuthActivity2 = this.b;
                    if (str == null) {
                        chsiAuthActivity2.getClass();
                    } else {
                        String str2 = chsiAuthActivity2.c;
                        if (str2 == null) {
                            str2 = "^https:\\/\\/my\\.chsi\\.com\\.cn\\/archive\\/wap\\/gdjy\\/xj\\/detail\\.action\\?id.*";
                        }
                        if (Pattern.matches(str2, str)) {
                            LinearLayout linearLayout = chsiAuthActivity2.n;
                            if (linearLayout != null) {
                                linearLayout.setVisibility(0);
                            }
                        } else {
                            LinearLayout linearLayout2 = chsiAuthActivity2.n;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(8);
                            }
                        }
                    }
                    if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                        super.onPageFinished(webView, str);
                    } else {
                        WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                        super.onPageFinished(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                        super.onPageStarted(webView, str, bitmap);
                    } else {
                        WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                        super.onPageStarted(webView, str, bitmap);
                    }
                }
            };
            c854280XWl.setActivityWrapper(new C1541590q6s(this));
            c854280XWl.a.registerHolder(BulletWebViewClient.class, bulletWebViewClient);
        }
        C854280XWl c854280XWl2 = this.f8908m;
        if (c854280XWl2 != null) {
            JsbInputParam jsbInputParam4 = this.f8909t;
            if (jsbInputParam4 == null || (chsiOriginUrl = jsbInputParam4.getChsiOriginUrl()) == null) {
                chsiOriginUrl = "https://account.chsi.com.cn/passport/login?service=https%3A%2F%2Fmy.chsi.com.cn%2Farchive%2Fj_spring_cas_security_check";
            }
            Uri uri = Uri.parse(chsiOriginUrl);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            c854280XWl2.loadUri(uri, null, null, c854280XWl2.a, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChsiAuthActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void c4(String str, boolean z) {
        ChsiAuthCenterDialogFragment chsiAuthCenterDialogFragmentLIZ;
        if (z) {
            C1438405dL c1438405dL = ChsiAuthCenterDialogFragment.Companion;
            Boolean bool = Boolean.TRUE;
            c1438405dL.getClass();
            chsiAuthCenterDialogFragmentLIZ = C1438405dL.LIZ(bool, "认证成功", "你可以点击完成校验，继续下单", null, null, "完成校验", null);
            chsiAuthCenterDialogFragmentLIZ.setCancelable(false);
            chsiAuthCenterDialogFragmentLIZ.setCallback(new InterfaceC13470058v() { // from class: X.0cV8
                @Override // X.InterfaceC13470058v
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC13470058v
                public final void LIZ() {
                    this.LIZ.finish();
                }
            });
        } else {
            C1438405dL c1438405dL2 = ChsiAuthCenterDialogFragment.Companion;
            Boolean bool2 = Boolean.FALSE;
            c1438405dL2.getClass();
            chsiAuthCenterDialogFragmentLIZ = C1438405dL.LIZ(bool2, "认证失败", str, null, null, "重新校验", null);
            chsiAuthCenterDialogFragmentLIZ.setCancelable(false);
        }
        chsiAuthCenterDialogFragmentLIZ.show(getSupportFragmentManager(), "chsi");
    }
}
