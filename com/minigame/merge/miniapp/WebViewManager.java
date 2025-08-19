package com.minigame.merge.miniapp;

import X.C0J9U;
import X.C0JED;
import X.C0JET;
import X.C0JEU;
import X.C473540Iar;
import X.C484670Iso;
import X.C495790JPq;
import X.InterfaceC495850JPw;
import android.net.Uri;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.debug.DebugManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class WebViewManager extends ContextService<C484670Iso> {
    public final ConcurrentHashMap<Integer, InterfaceC495850JPw> a;
    public final ConcurrentHashMap<Integer, WeakReference<C495790JPq>> b;
    public C0JEU c;

    public void unRegisterFeedback() {
        this.c = null;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.b.clear();
        this.a.clear();
    }

    public void registerFeedback(C0JEU c0jeu) {
        this.c = c0jeu;
    }

    public InterfaceC495850JPw getRender(int i) {
        return this.a.get(Integer.valueOf(i));
    }

    public void removeRender(int i) {
        this.a.remove(Integer.valueOf(i));
    }

    public WebViewManager(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.a = new ConcurrentHashMap<>();
        this.b = new ConcurrentHashMap<>();
    }

    public void addRender(InterfaceC495850JPw interfaceC495850JPw) {
        if (interfaceC495850JPw != null && interfaceC495850JPw.getWebView() != null) {
            this.a.put(Integer.valueOf(interfaceC495850JPw.getWebViewId()), interfaceC495850JPw);
        }
    }

    public void addWebComponent(C495790JPq c495790JPq) {
        ConcurrentHashMap<Integer, WeakReference<C495790JPq>> concurrentHashMap;
        if (c495790JPq != null && c495790JPq.getWebView() != null && (concurrentHashMap = this.b) != null) {
            concurrentHashMap.put(Integer.valueOf(c495790JPq.getWebViewId()), new WeakReference<>(c495790JPq));
        }
    }

    public WebView findTargetWebView(int i) {
        WeakReference<C495790JPq> weakReference;
        InterfaceC495850JPw interfaceC495850JPw;
        ConcurrentHashMap<Integer, InterfaceC495850JPw> concurrentHashMap = this.a;
        if (concurrentHashMap != null && (interfaceC495850JPw = concurrentHashMap.get(Integer.valueOf(i))) != null) {
            return interfaceC495850JPw.getWebView();
        }
        ConcurrentHashMap<Integer, WeakReference<C495790JPq>> concurrentHashMap2 = this.b;
        if (concurrentHashMap2 != null && (weakReference = concurrentHashMap2.get(Integer.valueOf(i))) != null && weakReference.get() != null) {
            return weakReference.get().getWebView();
        }
        return null;
    }

    public void invokeHandler(final int i, final int i2, final String str) {
        AppBrandLogger.d("WebViewManager", "invokeHandler webViewId ", Integer.valueOf(i), " callbackId ", Integer.valueOf(i2), " msg ", str);
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JER
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebView webViewFindTargetWebView = this.d.findTargetWebView(i);
                if (webViewFindTargetWebView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttJSBridge.invokeHandler('");
                    sb.append(i2);
                    sb.append("',");
                    sb.append(str);
                    sb.append(")");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("javascript:");
                    sb2.append(Uri.encode(strRelease));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webViewFindTargetWebView, StringBuilderCache.release(sb2));
                }
            }
        });
    }

    public void publishDirectly(int i, String str, String str2) {
        WebView webViewFindTargetWebView = findTargetWebView(i);
        if (webViewFindTargetWebView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttJSBridge.subscribeHandler('");
            sb.append(str);
            sb.append("',");
            sb.append(str2);
            sb.append(")");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("javascript:");
            sb2.append(Uri.encode(strRelease));
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webViewFindTargetWebView, StringBuilderCache.release(sb2));
        }
    }

    public void publish(int i, String str, String str2) throws IOException {
        AppBrandLogger.d("WebViewManager", "publish webViewId ", Integer.valueOf(i), " event ", str, " msg ", str2);
        C0JEU c0jeu = this.c;
        if (c0jeu != null) {
            try {
                ((C0JET) c0jeu).LIZ.LIZIZ.write(C0JED.LIZIZ(Integer.valueOf(i), str, str2));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.AppVConsoleLogger$1", "onPublish", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "tmg_AppVConsoleLogger", e.getStackTrace());
            }
        }
        DebugManager debugManager = (DebugManager) getAppContext().getService(DebugManager.class);
        if (debugManager.isRemoteDebugEntrusted) {
            debugManager.addAppData(str2, i);
            debugManager.sendAppData(i);
        }
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).interceptWebviewPublishData(i, str, str2);
        final WebView webViewFindTargetWebView = findTargetWebView(i);
        if (webViewFindTargetWebView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttJSBridge.subscribeHandler('");
            sb.append(str);
            sb.append("',");
            sb.append(str2);
            sb.append(")");
            final String strRelease = StringBuilderCache.release(sb);
            AppBrandLogger.d("WebViewManager", "publish ", strRelease, " , ", webViewFindTargetWebView);
            if (webViewFindTargetWebView instanceof C473540Iar) {
                webViewFindTargetWebView.evaluateJavascript(strRelease, null);
                return;
            } else {
                C0J9U.LIZLLL(new Runnable() { // from class: X.0JES
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        webViewFindTargetWebView.evaluateJavascript(strRelease, null);
                    }
                }, true);
                return;
            }
        }
        AppBrandLogger.e("WebViewManager", "publish webview not found:", Integer.valueOf(i));
    }
}
