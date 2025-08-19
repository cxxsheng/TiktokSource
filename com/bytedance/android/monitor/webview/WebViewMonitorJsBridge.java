package com.bytedance.android.monitor.webview;

import X.C1GXE;
import X.C2214831Bfa;
import X.RunnableC2337491GVc;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.PerformerBox;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class WebViewMonitorJsBridge {
    public WeakReference<WebView> mWebViewRef;
    public Handler mainHandler;

    @JavascriptInterface
    public String getVersion() {
        return "1.2.2-rc.3.1-bugfix";
    }

    @JavascriptInterface
    public void injectJS() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GVf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GXO c1gxo;
                C1GXE c1gxe = C1GXE.LJIIIIZZ;
                if (!c1gxe.LJIJJ(this.b.mWebViewRef.get())) {
                    return;
                }
                WebView webView = this.b.mWebViewRef.get();
                long j = jCurrentTimeMillis;
                c1gxe.getClass();
                try {
                    C1GXN c1gxnLJIILIIL = c1gxe.LJIILIIL(webView);
                    if (c1gxnLJIILIIL != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                        c1gxo.LJIIIIZZ(webView, j);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "injectJS", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }

    @JavascriptInterface
    public void reportPageLatestData(String str) {
        C2214831Bfa.LIZIZ(new RunnableC2337491GVc(this, str));
    }

    public WebViewMonitorJsBridge(WebView webView) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebViewMonitorJsBridge_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.mWebViewRef = new WeakReference<>(webView);
    }

    @JavascriptInterface
    public void batch(final String str) {
        if (!C1GXE.LJIIIIZZ.LJIJJ(this.mWebViewRef.get())) {
            return;
        }
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GVh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        String strLJ = C1GVX.LJ(jSONObject, "serviceType");
                        if (strLJ.equals("")) {
                            JSONObject jSONObjectLJIIIZ = C1GVX.LJIIIZ(C1GVX.LJ(jSONObject, "category"));
                            JSONObject jSONObjectLJIIIZ2 = C1GVX.LJIIIZ(C1GVX.LJ(jSONObject, "metrics"));
                            JSONObject jSONObjectLJIIIZ3 = C1GVX.LJIIIZ(C1GVX.LJ(jSONObject, "timing"));
                            JSONObject jSONObjectLJIIIZ4 = C1GVX.LJIIIZ(C1GVX.LJ(jSONObject, MiPushMessage.KEY_EXTRA));
                            C1GXQ c1gxq = new C1GXQ(C1GVX.LJ(jSONObject, "eventName"));
                            c1gxq.LIZLLL = jSONObjectLJIIIZ;
                            c1gxq.LJFF = jSONObjectLJIIIZ4;
                            c1gxq.LJI = jSONObjectLJIIIZ3;
                            c1gxq.LJ = jSONObjectLJIIIZ2;
                            c1gxq.LJIIIZ = C1GVX.LIZIZ(jSONObject, "canSample", Boolean.TRUE);
                            C1GXE.LJII.LJIIJ(this.b.mWebViewRef.get(), c1gxq.LIZ());
                        } else if (strLJ.equals(PerformerBox.TYPE)) {
                            C1GXE.LJIIIIZZ.LJIIIIZZ(this.b.mWebViewRef.get(), C1GVX.LJ(jSONObject, "url"), strLJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else {
                            C1GXE.LJIIIIZZ.LJJII(this.b.mWebViewRef.get(), strLJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.WebViewMonitorJsBridge$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    @JavascriptInterface
    public void sendInitTimeInfo(final String str) {
        if (!C1GXE.LJIIIIZZ.LJIJJ(this.mWebViewRef.get())) {
            return;
        }
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GVg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GXO c1gxo;
                C1GXE c1gxe = C1GXE.LJIIIIZZ;
                WebView webView = this.b.mWebViewRef.get();
                String str2 = str;
                c1gxe.getClass();
                try {
                    C1GXN c1gxnLJIILIIL = c1gxe.LJIILIIL(webView);
                    if (c1gxnLJIILIIL != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                        c1gxo.LJIIZILJ(webView, str2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "initTime", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }

    @JavascriptInterface
    public void cover(final String str, final String str2) {
        if (!C1GXE.LJIIIIZZ.LJIJJ(this.mWebViewRef.get())) {
            return;
        }
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GVa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1GXE.LJIIIIZZ.LJIIIIZZ(this.c.mWebViewRef.get(), C1GVX.LJ(C1GVX.LJIIIZ(str), "url"), str2, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon.we.WebViewMonitorJsBridge$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }

    @JavascriptInterface
    public void reportDirectly(final String str, final String str2) {
        if (!C1GXE.LJIIIIZZ.LJIJJ(this.mWebViewRef.get())) {
            return;
        }
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GVb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1GXE.LJIIIIZZ.LJJII(this.c.mWebViewRef.get(), str2, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon.we.WebViewMonitorJsBridge$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }

    @JavascriptInterface
    public void customReport(final String str, final String str2, final String str3, final boolean z, final String str4, final String str5) {
        if (!C1GXE.LJIIIIZZ.LJIJJ(this.mWebViewRef.get()) || TextUtils.isEmpty(str)) {
            return;
        }
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GVi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONObject jSONObjectLJIIIZ = C1GVX.LJIIIZ(str3);
                    JSONObject jSONObjectLJIIIZ2 = C1GVX.LJIIIZ(str2);
                    JSONObject jSONObjectLJIIIZ3 = C1GVX.LJIIIZ(str4);
                    JSONObject jSONObjectLJIIIZ4 = C1GVX.LJIIIZ(str5);
                    C1GXQ c1gxq = new C1GXQ(str);
                    c1gxq.LIZLLL = jSONObjectLJIIIZ;
                    c1gxq.LJ = jSONObjectLJIIIZ2;
                    c1gxq.LJFF = jSONObjectLJIIIZ3;
                    c1gxq.LJI = jSONObjectLJIIIZ4;
                    c1gxq.LJIIIZ = z;
                    C1GXE.LJII.LJIIJ(this.g.mWebViewRef.get(), c1gxq.LIZ());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon.we.WebViewMonitorJsBridge$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }
}
