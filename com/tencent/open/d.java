package com.tencent.open;

import X.C0IFT;
import X.C0IG5;
import X.C0IG9;
import X.C0IGB;
import X.C0IGU;
import X.C0WN4;
import X.C305450BrQ;
import X.C467600IFf;
import X.C467840IGd;
import X.C823080WAl;
import X.C823090WAm;
import X.InterfaceC305460BrR;
import X.InterfaceC467770IFw;
import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.GlobalProxyLancet;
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
import com.tencent.open.b;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class d extends com.tencent.open.c implements InterfaceC305460BrR {
    public static Toast c;
    public String d;
    public InterfaceC467770IFw e;
    public c f;
    public Handler g;
    public C305450BrQ h;
    public C823080WAl i;
    public WeakReference<Context> j;
    public int k;

    public class b extends b.C0414b {
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    /* loaded from: classes3.dex */
    public static class c extends C0IGU {
        public final String LIZ;
        public final String LIZIZ;
        public InterfaceC467770IFw LIZJ;

        @Override // X.InterfaceC467770IFw
        public final void onCancel() {
            InterfaceC467770IFw interfaceC467770IFw = this.LIZJ;
            if (interfaceC467770IFw != null) {
                interfaceC467770IFw.onCancel();
                this.LIZJ = null;
            }
        }

        @Override // X.InterfaceC467770IFw
        public final void onComplete(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            C0IGB c0igbLIZ = C0IGB.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("_H5");
            String strRelease = StringBuilderCache.release(sb);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int iOptInt = jSONObject.optInt("ret", -6);
            String str = this.LIZIZ;
            c0igbLIZ.getClass();
            C0IGB.LIZJ(jElapsedRealtime, 0L, 0L, strRelease, str, iOptInt);
            InterfaceC467770IFw interfaceC467770IFw = this.LIZJ;
            if (interfaceC467770IFw != null) {
                interfaceC467770IFw.onComplete(jSONObject);
                this.LIZJ = null;
            }
        }

        @Override // X.InterfaceC467770IFw
        public final void LIZIZ(C467840IGd c467840IGd) {
            String strRelease;
            if (c467840IGd.LIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c467840IGd.LIZIZ);
                sb.append(this.LIZIZ);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = this.LIZIZ;
            }
            C0IGB c0igbLIZ = C0IGB.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ);
            sb2.append("_H5");
            String strRelease2 = StringBuilderCache.release(sb2);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i = c467840IGd.LIZ;
            c0igbLIZ.getClass();
            C0IGB.LIZJ(jElapsedRealtime, 0L, 0L, strRelease2, strRelease, i);
            InterfaceC467770IFw interfaceC467770IFw = this.LIZJ;
            if (interfaceC467770IFw != null) {
                interfaceC467770IFw.LIZIZ(c467840IGd);
                this.LIZJ = null;
            }
        }

        public c(Context context, String str, String str2, InterfaceC467770IFw interfaceC467770IFw) {
            new WeakReference(context);
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = interfaceC467770IFw;
        }
    }

    @Override // X.InterfaceC305460BrR
    public void a() {
        this.i.getLayoutParams().height = this.k;
        C0IFT.LIZJ("openSDK_LOG.PKDialog", "onKeyboardHidden keyboard hide");
    }

    private void b() {
        C305450BrQ c305450BrQ = new C305450BrQ(this.j.get());
        this.h = c305450BrQ;
        c305450BrQ.setBackgroundColor(1711276032);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, new RelativeLayout.LayoutParams(-1, -1));
        C823080WAl c823080WAl = new C823080WAl(this.j.get());
        this.i = c823080WAl;
        c823080WAl.setBackgroundColor(0);
        this.i.setBackgroundDrawable(null);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(View.class.getMethod("setLayerType", Integer.TYPE, Paint.class), this.i, new Object[]{1, new Paint()});
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.k);
        layoutParams.addRule(13, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
        this.h.addView(this.i);
        C305450BrQ c305450BrQ2 = this.h;
        c305450BrQ2.b = this;
        setContentView(c305450BrQ2);
    }

    private void c() throws JSONException {
        this.i.setVerticalScrollBarEnabled(false);
        this.i.setHorizontalScrollBarEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.i, new a());
        this.i.setWebChromeClient(this.b);
        this.i.clearFormData();
        WebSettings settings = this.i.getSettings();
        if (settings == null) {
            return;
        }
        C823090WAm.LIZ(this.i);
        settings.setSaveFormData(false);
        settings.setCacheMode(-1);
        settings.setNeedInitialFocus(false);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        WeakReference<Context> weakReference = this.j;
        if (weakReference != null && weakReference.get() != null) {
            settings.setDatabaseEnabled(true);
            settings.setDatabasePath(this.j.get().getApplicationContext().getDir("databases", 0).getPath());
        }
        settings.setDomStorageEnabled(true);
        com.tencent.open.b bVar = this.a;
        bVar.LIZ.put("sdk_js_if", new b());
        this.i.clearView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.i, this.d);
    }

    public class a extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
        }

        public a() {
        }

        public final boolean LIZ(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Redirect URL: ");
            sb.append(str);
            C0IFT.LJII("openSDK_LOG.PKDialog", StringBuilderCache.release(sb));
            if (str.startsWith(C0IG5.LIZIZ().LIZ((Context) d.this.j.get(), "auth://tauth.qq.com/"))) {
                d.this.f.onComplete(C467600IFf.LJIILLIIL(str));
                d.this.dismiss();
                return true;
            }
            if (str.startsWith("auth://cancel")) {
                d.this.f.onCancel();
                d.this.dismiss();
                return true;
            }
            if (str.startsWith("auth://close")) {
                d.this.dismiss();
                return true;
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            d.this.i.setVisibility(0);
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
            C0IFT.LJII("openSDK_LOG.PKDialog", StringBuilderCache.release(sb));
            super.onPageStarted(webView, str, bitmap);
        }

        public static boolean LIZIZ(a aVar, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                return aVar.LIZ(str);
            }
            if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                System.nanoTime();
                boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                System.nanoTime();
                if (zShouldOverrideUrlLoading) {
                    return true;
                }
            }
            return aVar.LIZ(str);
        }

        public static boolean LIZJ(a aVar, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                return LIZIZ(aVar, webView, str);
            }
            boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aVar.getClass().getCanonicalName());
            sb.append("@");
            sb.append(aVar.hashCode());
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
            return LIZIZ(aVar, webView, str);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            d.this.f.LIZIZ(new C467840IGd(i, str, str2));
            if (d.this.j != null && d.this.j.get() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) d.this.j.get(), "网络连接异常或系统错误", 0));
            }
            d.this.dismiss();
        }
    }

    @Override // com.tencent.open.c
    public void a(String str) {
        C0IFT.LIZIZ("openSDK_LOG.PKDialog", "--onConsoleMessage--");
        try {
            this.a.LIZIZ(this.i, str);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.open.c, android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setSoftInputMode(16);
        getWindow().setSoftInputMode(1);
        b();
        c();
    }

    @Override // X.InterfaceC305460BrR
    public void a(int i) {
        WeakReference<Context> weakReference = this.j;
        if (weakReference != null && weakReference.get() != null) {
            if (i < this.k && 2 == this.j.get().getResources().getConfiguration().orientation) {
                this.i.getLayoutParams().height = i;
            } else {
                this.i.getLayoutParams().height = this.k;
            }
        }
        C0IFT.LIZJ("openSDK_LOG.PKDialog", "onKeyboardShown keyboard show");
    }

    /* renamed from: com.tencent.open.d$d, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class HandlerC0415d extends TransmitHandler {
        public final c r;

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
            sb.append("msg = ");
            sb.append(message.what);
            C0IFT.LIZIZ("openSDK_LOG.PKDialog", StringBuilderCache.release(sb));
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5 || d.this.j == null || d.this.j.get() == null) {
                            return;
                        }
                        d.d((Context) d.this.j.get(), (String) message.obj);
                        return;
                    }
                    if (d.this.j == null || d.this.j.get() == null) {
                        return;
                    }
                    d.c((Context) d.this.j.get(), (String) message.obj);
                    return;
                }
                this.r.onCancel();
                return;
            }
            c cVar = this.r;
            String str = (String) message.obj;
            cVar.getClass();
            try {
                cVar.onComplete(C467600IFf.LJIJI(str));
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                cVar.LIZIZ(new C467840IGd(-4, "服务器返回数据格式有误!", str));
            }
        }

        public HandlerC0415d(c cVar, Looper looper) {
            super(looper);
            this.r = cVar;
        }
    }

    public static void d(Context context, String str) {
        if (context != null && str != null) {
            try {
                JSONObject jSONObjectLJIJI = C467600IFf.LJIJI(str);
                JSONObjectProtectorUtils.getInt(jSONObjectLJIJI, "action");
                JSONObjectProtectorUtils.getString(jSONObjectLJIJI, "msg");
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void c(Context context, String str) {
        try {
            JSONObject jSONObjectLJIJI = C467600IFf.LJIJI(str);
            int i = JSONObjectProtectorUtils.getInt(jSONObjectLJIJI, "type");
            String string = JSONObjectProtectorUtils.getString(jSONObjectLJIJI, "msg");
            if (i == 0) {
                Toast toast = c;
                if (toast == null) {
                    c = Toast.makeText(context, string, 0);
                } else {
                    toast.setView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(toast));
                    c.setText(string);
                    c.setDuration(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(c);
                return;
            }
            if (i == 1) {
                Toast toast2 = c;
                if (toast2 == null) {
                    c = Toast.makeText(context, string, 1);
                } else {
                    toast2.setView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(toast2));
                    c.setText(string);
                    c.setDuration(1);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(c);
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public d(Context context, String str, String str2, InterfaceC467770IFw interfaceC467770IFw, C0IG9 c0ig9) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.j = new WeakReference<>(context);
        this.d = str2;
        this.f = new c(context, str, str2, interfaceC467770IFw);
        HandlerC0415d handlerC0415d = new HandlerC0415d(this.f, context.getMainLooper());
        QmiHandler.setName2(handlerC0415d, "d_<init>_g");
        this.g = handlerC0415d;
        this.e = interfaceC467770IFw;
        this.k = Math.round(context.getResources().getDisplayMetrics().density * 185.0f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("density=");
        sb.append(context.getResources().getDisplayMetrics().density);
        sb.append("; webviewHeight=");
        sb.append(this.k);
        C0IFT.LIZJ("openSDK_LOG.PKDialog", StringBuilderCache.release(sb));
    }
}
