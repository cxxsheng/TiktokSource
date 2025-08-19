package com.tencent.open;

import X.C0IFT;
import X.C0IG9;
import X.C1483540obF;
import X.C467600IFf;
import X.C467820IGb;
import X.C823080WAl;
import X.C823090WAm;
import X.InterfaceC467770IFw;
import android.R;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tencent.open.TDialog;
import com.tencent.open.b;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TDialog extends c {
    public static final FrameLayout.LayoutParams c = new FrameLayout.LayoutParams(-1, -1);
    public static Toast d = null;
    public static WeakReference<ProgressDialog> f;
    public WeakReference<Context> e;
    public String g;
    public C467820IGb h;
    public InterfaceC467770IFw i;
    public FrameLayout j;
    public C823080WAl k;
    public Handler l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14194m;
    public C0IG9 n;

    @Override // android.app.Dialog
    public void onBackPressed() {
        C467820IGb c467820IGb = this.h;
        if (c467820IGb != null) {
            c467820IGb.onCancel();
        }
        super.onBackPressed();
    }

    private void a() {
        try {
            new TextView(this.e.get()).setText("test");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            C823080WAl c823080WAl = new C823080WAl(this.e.get());
            this.k = c823080WAl;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c823080WAl, layoutParams);
            layoutParams.gravity = 17;
            C1483540obF c1483540obF = new C1483540obF(this.e.get());
            this.j = c1483540obF;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1483540obF, layoutParams);
            this.j.setBackgroundColor(-1);
            this.j.addView(this.k);
            setContentView(this.j);
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.TDialog", "onCreateView exception", th);
            a.LIZ(this, this.l);
        }
    }

    private void b() throws JSONException {
        C823080WAl c823080WAl = this.k;
        if (c823080WAl != null) {
            c823080WAl.setVerticalScrollBarEnabled(false);
            this.k.setHorizontalScrollBarEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.k, new WebViewClient() { // from class: X.0WAq
                @Override // android.webkit.WebViewClient
                public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
                }

                public final boolean LIZ(String str) {
                    Uri uri;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Redirect URL: ");
                    sb.append(str);
                    C0IFT.LJII("openSDK_LOG.TDialog", StringBuilderCache.release(sb));
                    if (str.startsWith(C0IG5.LIZIZ().LIZ((Context) this.LIZ.e.get(), "auth://tauth.qq.com/"))) {
                        this.LIZ.h.onComplete(C467600IFf.LJIILLIIL(str));
                        if (this.LIZ.isShowing()) {
                            this.LIZ.dismiss();
                        }
                        return true;
                    }
                    if (str.startsWith("auth://cancel")) {
                        this.LIZ.h.onCancel();
                        if (this.LIZ.isShowing()) {
                            this.LIZ.dismiss();
                        }
                        return true;
                    }
                    if (str.startsWith("auth://close")) {
                        if (this.LIZ.isShowing()) {
                            this.LIZ.dismiss();
                        }
                        return true;
                    }
                    if (!str.startsWith("download://") && !str.endsWith(".apk")) {
                        if (str.startsWith("auth://progress")) {
                            return true;
                        }
                        return false;
                    }
                    try {
                        if (str.startsWith("download://")) {
                            uri = Uri.parse(Uri.decode(str.substring(11)));
                        } else {
                            uri = Uri.parse(Uri.decode(str));
                        }
                        Intent intent = new Intent("android.intent.action.VIEW", uri);
                        intent.addFlags(268435456);
                        if (this.LIZ.e != null && this.LIZ.e.get() != null) {
                            AppJumpProxy.startActivity((Context) this.LIZ.e.get(), intent, TokenCert.with("bpea-auto_create_com_tencent_open_TDialog$FbWebViewClient_shouldOverrideUrlLoading_android_content_Context_startActivity"));
                            return true;
                        }
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    if (this.LIZ.k != null) {
                        this.LIZ.k.setVisibility(0);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                        return LIZJ(this, webView, str);
                    }
                    if (LIZJ(this, webView, str)) {
                        return true;
                    }
                    try {
                        return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                    } catch (Throwable unused) {
                        return false;
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Webview loading URL: ");
                    sb.append(str);
                    C0IFT.LJII("openSDK_LOG.TDialog", StringBuilderCache.release(sb));
                    super.onPageStarted(webView, str, bitmap);
                }

                public static boolean LIZIZ(C823130WAq c823130WAq, WebView webView, String str) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                        return c823130WAq.LIZ(str);
                    }
                    if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                        System.nanoTime();
                        boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                        System.nanoTime();
                        if (zShouldOverrideUrlLoading) {
                            return true;
                        }
                    }
                    return c823130WAq.LIZ(str);
                }

                public static boolean LIZJ(C823130WAq c823130WAq, WebView webView, String str) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                        return LIZIZ(c823130WAq, webView, str);
                    }
                    boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c823130WAq.getClass().getCanonicalName());
                    sb.append("@");
                    sb.append(c823130WAq.hashCode());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb2.append(!zShouldOverrideUrlLoading);
                    sb2.append(" url: ");
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                    if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                        return true;
                    }
                    return LIZIZ(c823130WAq, webView, str);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    this.LIZ.h.LIZIZ(new C467840IGd(i, str, str2));
                    if (this.LIZ.e != null && this.LIZ.e.get() != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) this.LIZ.e.get(), "网络连接异常或系统错误", 0));
                    }
                    this.LIZ.dismiss();
                }
            });
            this.k.setWebChromeClient(this.b);
            this.k.clearFormData();
            WebSettings settings = this.k.getSettings();
            if (settings == null) {
                return;
            }
            C823090WAm.LIZ(this.k);
            settings.setSaveFormData(false);
            settings.setCacheMode(-1);
            settings.setNeedInitialFocus(false);
            settings.setBuiltInZoomControls(true);
            settings.setSupportZoom(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            WeakReference<Context> weakReference = this.e;
            if (weakReference != null && weakReference.get() != null) {
                settings.setDatabaseEnabled(true);
                settings.setDatabasePath(this.e.get().getApplicationContext().getDir("databases", 0).getPath());
            }
            settings.setDomStorageEnabled(true);
            b bVar = this.a;
            bVar.LIZ.put("sdk_js_if", new b.C0414b() { // from class: X.0WFk
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.k, this.g);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, c);
            this.k.setVisibility(4);
        }
    }

    @Override // com.tencent.open.c
    public void a(String str) {
        C0IFT.LIZIZ("openSDK_LOG.TDialog", "--onConsoleMessage--");
        try {
            this.a.LIZIZ(this.k, str);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.open.c, android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        requestWindowFeature(1);
        super.onCreate(bundle);
        a.LIZIZ(getWindow());
        a();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TDialog_onCreate");
        transmitHandler.post(new Runnable() { // from class: X.08H8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                Window window = this.a.getWindow();
                if (window == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0)) == null) {
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPadding(0, 0, 0, 0);
            }
        });
        b();
    }

    public static void c(Context context, String str) {
        try {
            JSONObject jSONObjectLJIJI = C467600IFf.LJIJI(str);
            int i = JSONObjectProtectorUtils.getInt(jSONObjectLJIJI, "type");
            String string = JSONObjectProtectorUtils.getString(jSONObjectLJIJI, "msg");
            if (i == 0) {
                Toast toast = d;
                if (toast == null) {
                    d = Toast.makeText(context, string, 0);
                } else {
                    toast.setView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(toast));
                    d.setText(string);
                    d.setDuration(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(d);
                return;
            }
            if (i == 1) {
                Toast toast2 = d;
                if (toast2 == null) {
                    d = Toast.makeText(context, string, 1);
                } else {
                    toast2.setView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(toast2));
                    d.setText(string);
                    d.setDuration(1);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(d);
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void d(Context context, String str) {
        WeakReference<ProgressDialog> weakReference;
        if (context != null && str != null) {
            try {
                JSONObject jSONObjectLJIJI = C467600IFf.LJIJI(str);
                int i = JSONObjectProtectorUtils.getInt(jSONObjectLJIJI, "action");
                String string = JSONObjectProtectorUtils.getString(jSONObjectLJIJI, "msg");
                if (i == 1) {
                    WeakReference<ProgressDialog> weakReference2 = f;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        f.get().setMessage(string);
                        if (!f.get().isShowing()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(f.get());
                            return;
                        }
                        return;
                    }
                    ProgressDialog progressDialog = new ProgressDialog(context);
                    progressDialog.setMessage(string);
                    f = new WeakReference<>(progressDialog);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog);
                    return;
                }
                if (i == 0 && (weakReference = f) != null && weakReference.get() != null && f.get().isShowing()) {
                    f.get().dismiss();
                    f = null;
                }
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public TDialog(Context context, String str, String str2, InterfaceC467770IFw interfaceC467770IFw, C0IG9 c0ig9) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.e = new WeakReference<>(context);
        this.g = str2;
        this.h = new C467820IGb(context, str, str2, interfaceC467770IFw);
        final C467820IGb c467820IGb = this.h;
        final Looper mainLooper = context.getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(c467820IGb, mainLooper) { // from class: X.0IGf
            public final C467820IGb r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--handleMessage--msg.WHAT = ");
                sb.append(message.what);
                C0IFT.LIZIZ("openSDK_LOG.TDialog", StringBuilderCache.release(sb));
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 5 || this.s.e == null || this.s.e.get() == null) {
                                return;
                            }
                            TDialog.d((Context) this.s.e.get(), (String) message.obj);
                            return;
                        }
                        if (this.s.e == null || this.s.e.get() == null) {
                            return;
                        }
                        TDialog.c((Context) this.s.e.get(), (String) message.obj);
                        return;
                    }
                    this.r.onCancel();
                    return;
                }
                C467820IGb c467820IGb2 = this.r;
                String str3 = (String) message.obj;
                c467820IGb2.getClass();
                try {
                    c467820IGb2.onComplete(C467600IFf.LJIJI(str3));
                } catch (JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    c467820IGb2.LIZIZ(new C467840IGd(-4, "服务器返回数据格式有误!", str3));
                }
            }

            {
                super(mainLooper);
                this.r = c467820IGb;
            }
        };
        QmiHandler.setName2(transmitHandler, "TDialog_<init>_l");
        this.l = transmitHandler;
        this.i = interfaceC467770IFw;
        this.n = c0ig9;
    }
}
