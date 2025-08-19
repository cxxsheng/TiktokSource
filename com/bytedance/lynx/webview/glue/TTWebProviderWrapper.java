package com.bytedance.lynx.webview.glue;

import X.C21702419pr;
import X.C21702819pv;
import X.C21704019q7;
import X.C21705319qK;
import X.InterfaceC21707719qi;
import android.content.Context;
import android.os.Handler;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.PacProcessor;
import android.webkit.ServiceWorkerController;
import android.webkit.TokenBindingService;
import android.webkit.TracingController;
import android.webkit.WebIconDatabase;
import android.webkit.WebStorage;
import android.webkit.WebViewDatabase;
import android.webkit.WebViewFactoryProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes41.dex */
public class TTWebProviderWrapper implements WebViewFactoryProvider, InterfaceC21707719qi {
    public static WebViewFactoryProvider LJII;
    public WebViewFactoryProvider LIZ;
    public final Runnable LIZIZ;
    public final ProviderCallback LIZJ;
    public final EventCallback LIZLLL;
    public final Handler LJ;
    public final boolean LJFF;
    public C21702819pv LJI;
    public Runnable mPrepareBuiltinCallback;

    public interface EventCallback {
        void sendEnsureTime(long j);
    }

    public interface ProviderCallback {
        WebViewFactoryProvider getTTGlueProvider();
    }

    public WebViewFactoryProvider getTTProvider() {
        return this.LIZ;
    }

    public void ensureFactoryProviderCreated() {
        ensureFactoryProviderCreated(false);
    }

    public boolean isSystemProvider() {
        return this.LJI.LJIIIIZZ();
    }

    public boolean isTTProvider() {
        return this.LJI.LJIIIZ();
    }

    public TracingController getTracingController() {
        ensureFactoryProviderCreated();
        return getCurrentProvider().getTracingController();
    }

    public ClassLoader getWebViewClassLoader() {
        ensureFactoryProviderCreated();
        return getCurrentProvider().getWebViewClassLoader();
    }

    public void asyncTriggerEnsure() {
        Handler handler;
        if (this.mPrepareBuiltinCallback != null && (handler = this.LJ) != null) {
            handler.post(new Runnable() { // from class: com.bytedance.lynx.webview.glue.TTWebProviderWrapper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    TTWebProviderWrapper.this.mPrepareBuiltinCallback.run();
                    try {
                        C21705319qK c21705319qK = TTWebContext.getInstance().LJFF;
                        if (c21705319qK != null) {
                            c21705319qK.LIZJ();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ly.we.glue.TTWebProviderWrapper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public CookieManager getCookieManager() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getCurrentProvider().getCookieManager();
    }

    public GeolocationPermissions getGeolocationPermissions() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getCurrentProvider().getGeolocationPermissions();
    }

    public PacProcessor getPacProcessor() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getCurrentProvider().getPacProcessor();
    }

    public ServiceWorkerController getServiceWorkerController() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return GlueApiHelperForO.createServiceWorkerController(getCurrentProvider());
    }

    public WebViewFactoryProvider.Statics getStatics() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getCurrentProvider().getStatics();
    }

    public CookieManager getSysCookieManager() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getSystemProvider().getCookieManager();
    }

    public TokenBindingService getTokenBindingService() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return GlueApiHelperForO.createTokenBindingService(getCurrentProvider());
    }

    public WebIconDatabase getWebIconDatabase() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getCurrentProvider().getWebIconDatabase();
    }

    public WebStorage getWebStorage() {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getCurrentProvider().getWebStorage();
    }

    public WebViewFactoryProvider getCurrentProvider() {
        WebViewFactoryProvider systemProvider;
        if (this.LJI == null) {
            return null;
        }
        if (isTTProvider()) {
            systemProvider = getTTProvider();
        } else {
            if (!isSystemProvider()) {
                return null;
            }
            systemProvider = getSystemProvider();
        }
        if (systemProvider == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] TTWebProviderWrapper getCurrentProvider mCurrentLoadResult = ");
            sb.append(this.LJI);
            C21704019q7.LIZIZ(StringBuilderCache.release(sb));
        }
        return systemProvider;
    }

    public WebViewFactoryProvider getSystemProvider() {
        if (LJII == null) {
            if (getTTProvider() == null) {
                synchronized (this) {
                    if (LJII == null) {
                        LJII = C21702419pr.LIZ();
                    }
                }
            } else {
                throw new RuntimeException("TTWebView has been initialized, SystemWebView shouldn't be launched due to libwebviewchromium_plat_support library.");
            }
        }
        return LJII;
    }

    public TTWebProviderWrapper(boolean z) {
        this.LJFF = z;
    }

    public WebViewDatabase getWebViewDatabase(Context context) {
        if (this.LJFF) {
            return null;
        }
        ensureFactoryProviderCreated(false);
        return getCurrentProvider().getWebViewDatabase(context);
    }

    @Override // X.InterfaceC21707719qi
    public void onLoadResultChanged(C21702819pv c21702819pv) {
        this.LJI = c21702819pv;
        this.LIZ = this.LIZJ.getTTGlueProvider();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Load-tmp] TTWebProviderWrapper onLoadResultChanged mTTGlueProvider = ");
        sb.append(this.LIZ);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
    }

    public void ensureFactoryProviderCreated(boolean z) {
        if (!this.LJFF) {
            if (getCurrentProvider() != null && !z) {
                return;
            }
            synchronized (this) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (getCurrentProvider() != null && !z) {
                    return;
                }
                try {
                    this.LIZIZ.run();
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ly.we.glue.TTWebProviderWrapper", "ensureFactoryProviderCreated", "java/lang/Throwable", ProfileManager.VERSION);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        EventCallback eventCallback = this.LIZLLL;
                        if (eventCallback != null) {
                        }
                    } finally {
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        EventCallback eventCallback2 = this.LIZLLL;
                        if (eventCallback2 != null) {
                            eventCallback2.sendEnsureTime(jCurrentTimeMillis3);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.webkit.WebViewProvider createWebView(android.webkit.WebView r18, android.webkit.WebView.PrivateAccess r19) {
        /*
            r17 = this;
            r10 = r17
            boolean r0 = r10.LJFF
            r3 = 0
            if (r0 == 0) goto L8
            return r3
        L8:
            long r15 = java.lang.System.currentTimeMillis()
            r5 = 0
            r10.ensureFactoryProviderCreated(r5)
            long r13 = java.lang.System.currentTimeMillis()
            r4 = r18
            java.lang.Object r8 = r4.getTag()
            boolean r0 = r4 instanceof com.bytedance.lynx.webview.glue.DedicatedWebView
            java.lang.String r7 = "tt_webview"
            r9 = r19
            if (r0 == 0) goto L70
            android.webkit.WebViewFactoryProvider r0 = r10.LIZ     // Catch: java.lang.Throwable -> L7d
            java.lang.Class r6 = r0.getClass()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = "createWebView"
            r12 = 3
            java.lang.Class[] r2 = new java.lang.Class[r12]     // Catch: java.lang.Throwable -> L7d
            java.lang.Class<android.webkit.WebView> r0 = android.webkit.WebView.class
            r2[r5] = r0     // Catch: java.lang.Throwable -> L7d
            java.lang.Class<android.webkit.WebView$PrivateAccess> r0 = android.webkit.WebView.PrivateAccess.class
            r1 = 1
            r2[r1] = r0     // Catch: java.lang.Throwable -> L7d
            java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L7d
            r11 = 2
            r2[r11] = r0     // Catch: java.lang.Throwable -> L7d
            java.lang.reflect.Method r6 = r6.getDeclaredMethod(r3, r2)     // Catch: java.lang.Throwable -> L7d
            r6.setAccessible(r1)     // Catch: java.lang.Throwable -> L7d
            android.util.Pair r3 = new android.util.Pair     // Catch: java.lang.Throwable -> L7d
            android.util.Pair r2 = new android.util.Pair     // Catch: java.lang.Throwable -> L7d
            java.lang.Long r1 = java.lang.Long.valueOf(r15)     // Catch: java.lang.Throwable -> L7d
            java.lang.Long r0 = java.lang.Long.valueOf(r13)     // Catch: java.lang.Throwable -> L7d
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L7d
            r3.<init>(r7, r2)     // Catch: java.lang.Throwable -> L7d
            r4.setTag(r3)     // Catch: java.lang.Throwable -> L7d
            android.webkit.WebViewFactoryProvider r2 = r10.LIZ     // Catch: java.lang.Throwable -> L7d
            java.lang.Object[] r1 = new java.lang.Object[r12]     // Catch: java.lang.Throwable -> L7d
            r1[r5] = r4     // Catch: java.lang.Throwable -> L7d
            r0 = 1
            r1[r0] = r9     // Catch: java.lang.Throwable -> L7d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L7d
            r1[r11] = r0     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r6, r2, r1)     // Catch: java.lang.Throwable -> L7d
            android.webkit.WebViewProvider r3 = (android.webkit.WebViewProvider) r3     // Catch: java.lang.Throwable -> L7d
            r4.setTag(r8)     // Catch: java.lang.Throwable -> L6e
            goto L8a
        L6e:
            r11 = move-exception
            goto L7f
        L70:
            boolean r0 = r4 instanceof com.bytedance.lynx.webview.glue.WebViewType.SystemWebView
            if (r0 == 0) goto L8a
            android.webkit.WebViewFactoryProvider r0 = r10.getSystemProvider()
            android.webkit.WebViewProvider r3 = r0.createWebView(r4, r9)
            goto L8a
        L7d:
            r11 = move-exception
            r3 = 0
        L7f:
            java.lang.String r6 = "c.b.ly.we.glue.TTWebProviderWrapper"
            java.lang.String r2 = "cwev"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, r6, r2, r1, r0)
        L8a:
            if (r3 != 0) goto Lac
            android.util.Pair r3 = new android.util.Pair
            android.util.Pair r2 = new android.util.Pair
            java.lang.Long r1 = java.lang.Long.valueOf(r15)
            java.lang.Long r0 = java.lang.Long.valueOf(r13)
            r2.<init>(r1, r0)
            r3.<init>(r7, r2)
            r4.setTag(r3)
            android.webkit.WebViewFactoryProvider r0 = r10.getCurrentProvider()
            android.webkit.WebViewProvider r3 = r0.createWebView(r4, r9)
            r4.setTag(r8)
        Lac:
            com.bytedance.lynx.webview.internal.Setting r0 = com.bytedance.lynx.webview.internal.Setting.LIZLLL()
            boolean r0 = r0.LJIIJJI()
            if (r0 != 0) goto Ld4
            boolean r0 = com.bytedance.lynx.webview.TTWebSdk.isSettingSupportHotReload()
            if (r0 == 0) goto Lde
            com.bytedance.lynx.webview.internal.TTWebContext r0 = com.bytedance.lynx.webview.internal.TTWebContext.getInstance()
            android.content.Context r0 = r0.LIZ
            boolean r0 = X.C439990H7a.LIZJ(r0)
            if (r0 != 0) goto Ld4
            com.bytedance.lynx.webview.internal.Setting r1 = com.bytedance.lynx.webview.internal.Setting.LIZLLL()
            java.lang.String r0 = "sdk_enable_hot_reload_main_proc"
            boolean r0 = r1.LIZJ(r0, r5)
            if (r0 == 0) goto Lde
        Ld4:
            com.bytedance.lynx.webview.proxy.WebViewProviderProxy r0 = new com.bytedance.lynx.webview.proxy.WebViewProviderProxy
            r0.<init>(r4, r3)
            android.webkit.WebViewProvider r0 = r0.getWebViewProvider()
            return r0
        Lde:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.glue.TTWebProviderWrapper.createWebView(android.webkit.WebView, android.webkit.WebView$PrivateAccess):android.webkit.WebViewProvider");
    }

    public TTWebProviderWrapper(Handler handler, Runnable runnable, Runnable runnable2, ProviderCallback providerCallback, EventCallback eventCallback) {
        this.mPrepareBuiltinCallback = runnable;
        this.LIZIZ = runnable2;
        this.LIZJ = providerCallback;
        this.LIZLLL = eventCallback;
        this.LJ = handler;
        synchronized (C21702819pv.class) {
            ConcurrentLinkedQueue<InterfaceC21707719qi> concurrentLinkedQueue = C21702819pv.d;
            if (concurrentLinkedQueue.contains(this)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addLoadResultObserver a already added observer ");
                sb.append(this);
                C21704019q7.LIZIZ(StringBuilderCache.release(sb));
            } else {
                concurrentLinkedQueue.add(this);
            }
        }
    }
}
