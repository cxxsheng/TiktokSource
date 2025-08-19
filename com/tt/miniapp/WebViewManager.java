package com.tt.miniapp;

import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.webview.NativeWebView;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.scroller.WebViewScroller;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyKt__LazyKt;

/* loaded from: classes4.dex */
public class WebViewManager extends ContextService<BdpAppContext> {
    public final ConcurrentHashMap<Integer, IRender> idToRender;
    public IFeedback mIFeedback;
    public Long publishBulletDurationUs;
    public final ConcurrentHashMap<Integer, WeakReference<NativeWebView>> webComponentMap;

    public interface IFeedback {
        void onPublish(int i, String str, String str2);
    }

    public interface IRender {
        BdpAppContext getAppContext();

        AppbrandSinglePage getPage();

        String getPageUrl();

        int getRenderHeight();

        int getRenderWidth();

        String getRouteId();

        WebViewScroller getScroller();

        BaseWebView getWebView();

        int getWebViewId();

        void registerKeyboardStateChange(IKeyBoardStateChange iKeyBoardStateChange);

        void smoothOffsetTopAndBottom(int i);

        void unregisterKeyboardStateChange(IKeyBoardStateChange iKeyBoardStateChange);
    }

    public void unRegisterFeedback() {
        this.mIFeedback = null;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.webComponentMap.clear();
        this.idToRender.clear();
    }

    public void registerFeedback(IFeedback iFeedback) {
        this.mIFeedback = iFeedback;
    }

    public IRender getRender(int i) {
        return this.idToRender.get(Integer.valueOf(i));
    }

    public void removeRender(int i) {
        this.idToRender.remove(Integer.valueOf(i));
    }

    public WebViewManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.idToRender = new ConcurrentHashMap<>();
        this.webComponentMap = new ConcurrentHashMap<>();
        this.publishBulletDurationUs = 0L;
    }

    public void addRender(IRender iRender) {
        if (iRender != null && iRender.getWebView() != null) {
            this.idToRender.put(Integer.valueOf(iRender.getWebViewId()), iRender);
        }
    }

    public void addWebComponent(NativeWebView nativeWebView) {
        if (nativeWebView != null && nativeWebView.getWebView() != null) {
            this.webComponentMap.put(Integer.valueOf(nativeWebView.getWebViewId()), new WeakReference<>(nativeWebView));
        }
    }

    private WebView findTargetWebView(int i) {
        IRender iRender = this.idToRender.get(Integer.valueOf(i));
        if (iRender != null) {
            return iRender.getWebView();
        }
        WeakReference<NativeWebView> weakReference = this.webComponentMap.get(Integer.valueOf(i));
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get().getWebView();
        }
        return null;
    }

    public void invokeHandler(int i, int i2, String str) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invokeHandler webId:");
            sb.append(i);
            BdpLogger.d("WebViewManager", StringBuilderCache.release(sb), " callbackId ", Integer.valueOf(i2), " msg ", str);
        }
        final WebView webViewFindTargetWebView = findTargetWebView(i);
        if (webViewFindTargetWebView == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#invokeHandler (failed: webview not found) cbId=");
            sb2.append(i2);
            sb2.append(" webId:");
            sb2.append(i);
            log.e("WebViewManager", StringBuilderCache.release(sb2));
            return;
        }
        Object render = getRender(i);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ttJSBridge.invokeHandler(");
        sb3.append(i2);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(str);
        sb3.append(")");
        final String strRelease = StringBuilderCache.release(sb3);
        if (render instanceof NativeNestWebView) {
            ((NativeNestWebViewLoadBase) render).foregroundEvalJs(strRelease);
        } else if (webViewFindTargetWebView instanceof NestWebView) {
            ((NestWebView) webViewFindTargetWebView).evaluateJavascript(strRelease, null);
        } else {
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.WebViewManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    webViewFindTargetWebView.evaluateJavascript(strRelease, null);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void publish(boolean z, String str, String str2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebViewManager", "publish event: ", str, " msg ", str2);
        }
        IFeedback iFeedback = this.mIFeedback;
        if (iFeedback != null) {
            iFeedback.onPublish(-1, str, str2);
        }
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).interceptWebviewPublishData(-1, str, str2);
        for (IRender iRender : this.idToRender.values()) {
            if (iRender != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttJSBridge.subscribeHandler('");
                sb.append(str);
                sb.append("',");
                sb.append(str2);
                sb.append(")");
                String strRelease = StringBuilderCache.release(sb);
                if (z && (iRender instanceof NativeNestWebView)) {
                    ((NativeNestWebViewLoadBase) iRender).foregroundEvalJs(strRelease);
                } else {
                    iRender.getWebView().evaluateJavascript(strRelease, null);
                }
            }
        }
        long jNanoTime = System.nanoTime();
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).transmitNative2TmaEvent(getAppContext(), str, LazyKt__LazyKt.lazyOf(str2), false, "all");
        this.publishBulletDurationUs = Long.valueOf(this.publishBulletDurationUs.longValue() + ((System.nanoTime() - jNanoTime) / 1000));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void publish(int i, String str, String str2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("publish webId:");
            sb.append(i);
            BdpLogger.d("WebViewManager", StringBuilderCache.release(sb), " event ", str, " msg ", str2);
        }
        IFeedback iFeedback = this.mIFeedback;
        if (iFeedback != null) {
            iFeedback.onPublish(i, str, str2);
        }
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).interceptWebviewPublishData(i, str, str2);
        final WebView webViewFindTargetWebView = findTargetWebView(i);
        if (webViewFindTargetWebView == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#publish (failed: webview not found) event=");
            sb2.append(str);
            sb2.append(" webId:");
            sb2.append(i);
            log.e("WebViewManager", StringBuilderCache.release(sb2));
            return;
        }
        IRender render = getRender(i);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ttJSBridge.subscribeHandler('");
        sb3.append(str);
        sb3.append("',");
        sb3.append(str2);
        sb3.append(")");
        final String strRelease = StringBuilderCache.release(sb3);
        String pageUrl = null;
        if (render instanceof NativeNestWebView) {
            ((NativeNestWebViewLoadBase) render).foregroundEvalJs(strRelease);
        } else if (webViewFindTargetWebView instanceof NestWebView) {
            webViewFindTargetWebView.evaluateJavascript(strRelease, null);
        } else {
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.WebViewManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    webViewFindTargetWebView.evaluateJavascript(strRelease, null);
                }
            });
        }
        long jNanoTime = System.nanoTime();
        if (render != 0) {
            pageUrl = render.getPageUrl();
        }
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).transmitNative2TmaEvent(getAppContext(), str, LazyKt__LazyKt.lazyOf(str2), false, pageUrl);
        this.publishBulletDurationUs = Long.valueOf(this.publishBulletDurationUs.longValue() + ((System.nanoTime() - jNanoTime) / 1000));
    }
}
