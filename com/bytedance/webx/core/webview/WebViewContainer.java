package com.bytedance.webx.core.webview;

import X.AbstractC2401321Ish;
import X.AbstractC822490W8e;
import X.C0WB1;
import X.C0WB2;
import X.C0WB3;
import X.C0WN4;
import X.C0XNL;
import X.C1JNY;
import X.C822450W8a;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStructure;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.event.EventManager;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public class WebViewContainer extends C822450W8a {
    public final void LJJII() {
        super.destroy();
    }

    public final void LJJJIL() {
        super.goForward();
    }

    public final void LJJJJIZL() {
        super.onAttachedToWindow();
    }

    public final void LJJJJZ() {
        super.onFinishTemporaryDetach();
    }

    public final void LJJLIIIJILLIZJL() {
        super.onPause();
    }

    public final void LJJLIIIJL() {
        super.onResume();
    }

    public final void LJJLIIJ() {
        super.onStartTemporaryDetach();
    }

    public final void LJLIIIL() {
        super.reload();
    }

    public final void LJLLL() {
        super.stopLoading();
    }

    public final boolean LJJI() {
        return super.canGoForward();
    }

    public final WebMessagePort[] LJJIFFI() {
        return super.createWebMessageChannel();
    }

    public final SslCertificate LJJIJIIJIL() {
        return super.getCertificate();
    }

    public final WebSettings LJJIJL() {
        return super.getSettings();
    }

    public final WebChromeClient LJJIJLIJ() {
        return super.getWebChromeClient();
    }

    public final WebViewClient LJJIL() {
        return super.getWebViewClient();
    }

    public final WebViewRenderProcess LJJIZ() {
        return super.getWebViewRenderProcess();
    }

    public final WebViewRenderProcessClient LJJJ() {
        return super.getWebViewRenderProcessClient();
    }

    public final boolean LJJJJJ() {
        return super.onCheckIsTextEditor();
    }

    public final boolean LJLLLLLL() {
        return super.zoomIn();
    }

    public final boolean LJLZ() {
        return super.zoomOut();
    }

    @Override // X.C822450W8a, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public boolean canGoBack() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "canGoBack");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zCanGoBack = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).canGoBack();
            c0wb1.get().LIZ();
            return zCanGoBack;
        }
        return LJIILLIIL(this);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public boolean canGoForward() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "canGoForward");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zCanGoForward = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).canGoForward();
            c0wb1.get().LIZ();
            return zCanGoForward;
        }
        return super.canGoForward();
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final WebMessagePort[] createWebMessageChannel() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "createWebMessageChannel");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebMessagePort[] webMessagePortArrCreateWebMessageChannel = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).createWebMessageChannel();
            c0wb1.get().LIZ();
            return webMessagePortArrCreateWebMessageChannel;
        }
        return super.createWebMessageChannel();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void destroy() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "destroy");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).destroy();
            c0wb1.get().LIZ();
            return;
        }
        super.destroy();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public SslCertificate getCertificate() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getCertificate");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            SslCertificate certificate = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).getCertificate();
            c0wb1.get().LIZ();
            return certificate;
        }
        return super.getCertificate();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebSettings getSettings() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getSettings");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebSettings settings = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).getSettings();
            c0wb1.get().LIZ();
            return settings;
        }
        return super.getSettings();
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebChromeClient getWebChromeClient() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getWebChromeClient");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebChromeClient webChromeClient = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).getWebChromeClient();
            c0wb1.get().LIZ();
            return webChromeClient;
        }
        return super.getWebChromeClient();
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebViewClient getWebViewClient() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getWebViewClient");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebViewClient webViewClient = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).getWebViewClient();
            c0wb1.get().LIZ();
            return webViewClient;
        }
        return super.getWebViewClient();
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebViewRenderProcess getWebViewRenderProcess() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getWebViewRenderProcess");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebViewRenderProcess webViewRenderProcess = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).getWebViewRenderProcess();
            c0wb1.get().LIZ();
            return webViewRenderProcess;
        }
        return super.getWebViewRenderProcess();
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebViewRenderProcessClient getWebViewRenderProcessClient() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getWebViewRenderProcessClient");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebViewRenderProcessClient webViewRenderProcessClient = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).getWebViewRenderProcessClient();
            c0wb1.get().LIZ();
            return webViewRenderProcessClient;
        }
        return super.getWebViewRenderProcessClient();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void goBack() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "goBack");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).goBack();
            c0wb1.get().LIZ();
            return;
        }
        LJIIZILJ(this);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void goForward() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "goForward");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).goForward();
            c0wb1.get().LIZ();
            return;
        }
        super.goForward();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onAttachedToWindow");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJ();
            c0wb1.get().LIZ();
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onCheckIsTextEditor() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onCheckIsTextEditor");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnCheckIsTextEditor = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onCheckIsTextEditor();
            c0wb1.get().LIZ();
            return zOnCheckIsTextEditor;
        }
        return super.onCheckIsTextEditor();
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final void onFinishTemporaryDetach() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onFinishTemporaryDetach");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onFinishTemporaryDetach();
            c0wb1.get().LIZ();
            return;
        }
        super.onFinishTemporaryDetach();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void onPause() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onPause");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onPause();
            c0wb1.get().LIZ();
            return;
        }
        super.onPause();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void onResume() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onResume");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onResume();
            c0wb1.get().LIZ();
            return;
        }
        super.onResume();
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final void onStartTemporaryDetach() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onStartTemporaryDetach");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onStartTemporaryDetach();
            c0wb1.get().LIZ();
            return;
        }
        super.onStartTemporaryDetach();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void reload() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "reload");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).reload();
            c0wb1.get().LIZ();
            return;
        }
        super.reload();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void stopLoading() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "stopLoading");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).stopLoading();
            c0wb1.get().LIZ();
            return;
        }
        super.stopLoading();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean zoomIn() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "zoomIn");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zZoomIn = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).zoomIn();
            c0wb1.get().LIZ();
            return zZoomIn;
        }
        return super.zoomIn();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean zoomOut() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "zoomOut");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zZoomOut = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).zoomOut();
            c0wb1.get().LIZ();
            return zZoomOut;
        }
        return super.zoomOut();
    }

    public final void LJJIII(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public final void LJJIIZ(Message message) {
        super.documentHasImages(message);
    }

    public final void LJJIIZI(Canvas canvas) {
        super.draw(canvas);
    }

    public final void LJJJI(int i) {
        super.goBackOrForward(i);
    }

    public final void LJJJJJL(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public final void LJJJJLL(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final void LJJLIIIJJIZ(ViewStructure viewStructure) {
        super.onProvideVirtualStructure(viewStructure);
    }

    public final void LJJLL(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public final void LJJZ(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public final void LJLIIL(String str) {
        super.removeJavascriptInterface(str);
    }

    public final void LJLJJL(String str) {
        super.saveWebArchive(str);
    }

    public final void LJLJL(SslCertificate sslCertificate) {
        super.setCertificate(sslCertificate);
    }

    public final void LJLJLJ(DownloadListener downloadListener) {
        super.setDownloadListener(downloadListener);
    }

    public final void LJLJLLL(WebView.FindListener findListener) {
        super.setFindListener(findListener);
    }

    public final void LJLLI(WebChromeClient webChromeClient) {
        super.setWebChromeClient(webChromeClient);
    }

    public final void LJLLILLLL(WebViewRenderProcessClient webViewRenderProcessClient) {
        super.setWebViewRenderProcessClient(webViewRenderProcessClient);
    }

    public final void LJLLLL(float f) {
        super.zoomBy(f);
    }

    public WebViewContainer(Context context) {
        super(context);
    }

    public final boolean LJJ(int i) {
        return super.canGoBackOrForward(i);
    }

    public final boolean LJJIIJ(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean LJJIIJZLJL(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final InputConnection LJJJJL(EditorInfo editorInfo) {
        return super.onCreateInputConnection(editorInfo);
    }

    public final boolean LJJJJLI(DragEvent dragEvent) {
        return super.onDragEvent(dragEvent);
    }

    public final boolean LJJJLIIL(MotionEvent motionEvent) {
        return super.onGenericMotionEvent(motionEvent);
    }

    public final boolean LJJJLL(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    public final boolean LJJJLZIJ(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final boolean LJJLIL(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public final boolean LJJLJ(MotionEvent motionEvent) {
        return super.onTrackballEvent(motionEvent);
    }

    public final boolean LJJZZIII(boolean z) {
        return super.pageDown(z);
    }

    public final boolean LJL(boolean z) {
        return super.pageUp(z);
    }

    public final WebBackForwardList LJLILLLLZI(Bundle bundle) {
        return super.restoreState(bundle);
    }

    public final WebBackForwardList LJLJJI(Bundle bundle) {
        return super.saveState(bundle);
    }

    public static boolean LJIILLIIL(C822450W8a c822450W8a) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.MultiPlatformLancet)) {
            return LJIIIZ(c822450W8a);
        }
        boolean zLJIIIZ = LJIIIZ(c822450W8a);
        if (zLJIIIZ) {
            return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(c822450W8a);
        }
        return zLJIIIZ;
    }

    public static boolean LJIIIZ(C822450W8a c822450W8a) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.SecLinkLancet)) {
            return super.canGoBack();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack(c822450W8a);
            System.nanoTime();
            if (super.canGoBack() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return super.canGoBack();
    }

    public static void LJIIJ(C822450W8a c822450W8a) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.SecLinkLancet)) {
            super.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(c822450W8a);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        super.goBack();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public boolean canGoBackOrForward(int i) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "canGoBackOrForward");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zCanGoBackOrForward = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).canGoBackOrForward(i);
            c0wb1.get().LIZ();
            return zCanGoBackOrForward;
        }
        return super.canGoBackOrForward(i);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "dispatchDraw");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LIZLLL(canvas);
            c0wb1.get().LIZ();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "dispatchKeyEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zDispatchKeyEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).dispatchKeyEvent(keyEvent);
            c0wb1.get().LIZ();
            return zDispatchKeyEvent;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "dispatchTouchEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zDispatchTouchEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).dispatchTouchEvent(motionEvent);
            c0wb1.get().LIZ();
            return zDispatchTouchEvent;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void documentHasImages(Message message) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "documentHasImages");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).documentHasImages(message);
            c0wb1.get().LIZ();
            return;
        }
        super.documentHasImages(message);
    }

    @Override // android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final void draw(Canvas canvas) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "draw");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).draw(canvas);
            c0wb1.get().LIZ();
            return;
        }
        super.draw(canvas);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void goBackOrForward(int i) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "goBackOrForward");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).goBackOrForward(i);
            c0wb1.get().LIZ();
            return;
        }
        super.goBackOrForward(i);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void loadUrl(String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "loadUrl");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).loadUrl(str);
            c0wb1.get().LIZ();
            return;
        }
        LJIJI(this, str);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onConfigurationChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJFF(configuration);
            c0wb1.get().LIZ();
            return;
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onCreateInputConnection");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            InputConnection inputConnectionOnCreateInputConnection = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onCreateInputConnection(editorInfo);
            c0wb1.get().LIZ();
            return inputConnectionOnCreateInputConnection;
        }
        return super.onCreateInputConnection(editorInfo);
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onDragEvent(DragEvent dragEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onDragEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnDragEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onDragEvent(dragEvent);
            c0wb1.get().LIZ();
            return zOnDragEvent;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onDraw");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJI(canvas);
            c0wb1.get().LIZ();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onGenericMotionEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnGenericMotionEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onGenericMotionEvent(motionEvent);
            c0wb1.get().LIZ();
            return zOnGenericMotionEvent;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onHoverEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnHoverEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onHoverEvent(motionEvent);
            c0wb1.get().LIZ();
            return zOnHoverEvent;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // X.C822450W8a, android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final void onProvideVirtualStructure(ViewStructure viewStructure) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onProvideVirtualStructure");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onProvideVirtualStructure(viewStructure);
            c0wb1.get().LIZ();
            return;
        }
        super.onProvideVirtualStructure(viewStructure);
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onTrackballEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnTrackballEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onTrackballEvent(motionEvent);
            c0wb1.get().LIZ();
            return zOnTrackballEvent;
        }
        return super.onTrackballEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final void onWindowFocusChanged(boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onWindowFocusChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onWindowFocusChanged(z);
            c0wb1.get().LIZ();
            return;
        }
        super.onWindowFocusChanged(z);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onWindowVisibilityChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJIILIIL(i);
            c0wb1.get().LIZ();
            return;
        }
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean pageDown(boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "pageDown");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zPageDown = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).pageDown(z);
            c0wb1.get().LIZ();
            return zPageDown;
        }
        return super.pageDown(z);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean pageUp(boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "pageUp");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zPageUp = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).pageUp(z);
            c0wb1.get().LIZ();
            return zPageUp;
        }
        return super.pageUp(z);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void removeJavascriptInterface(String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "removeJavascriptInterface");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).removeJavascriptInterface(str);
            c0wb1.get().LIZ();
            return;
        }
        super.removeJavascriptInterface(str);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final WebBackForwardList restoreState(Bundle bundle) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "restoreState");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebBackForwardList webBackForwardListRestoreState = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).restoreState(bundle);
            c0wb1.get().LIZ();
            return webBackForwardListRestoreState;
        }
        return super.restoreState(bundle);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final WebBackForwardList saveState(Bundle bundle) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "saveState");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebBackForwardList webBackForwardListSaveState = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).saveState(bundle);
            c0wb1.get().LIZ();
            return webBackForwardListSaveState;
        }
        return super.saveState(bundle);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void saveWebArchive(String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "saveWebArchive");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).saveWebArchive(str);
            c0wb1.get().LIZ();
            return;
        }
        super.saveWebArchive(str);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setCertificate(SslCertificate sslCertificate) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setCertificate");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setCertificate(sslCertificate);
            c0wb1.get().LIZ();
            return;
        }
        super.setCertificate(sslCertificate);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setDownloadListener(DownloadListener downloadListener) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setDownloadListener");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setDownloadListener(downloadListener);
            c0wb1.get().LIZ();
            return;
        }
        super.setDownloadListener(downloadListener);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setFindListener(WebView.FindListener findListener) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setFindListener");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setFindListener(findListener);
            c0wb1.get().LIZ();
            return;
        }
        super.setFindListener(findListener);
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setWebChromeClient");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setWebChromeClient(webChromeClient);
            c0wb1.get().LIZ();
            return;
        }
        super.setWebChromeClient(webChromeClient);
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebViewClient(WebViewClient webViewClient) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setWebViewClient");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setWebViewClient(WebViewClientUtils.getRealWebViewClient(webViewClient));
            c0wb1.get().LIZ();
            return;
        }
        LJIILL(this, webViewClient);
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebViewRenderProcessClient(WebViewRenderProcessClient webViewRenderProcessClient) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setWebViewRenderProcessClient");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setWebViewRenderProcessClient(webViewRenderProcessClient);
            c0wb1.get().LIZ();
            return;
        }
        super.setWebViewRenderProcessClient(webViewRenderProcessClient);
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void zoomBy(float f) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "zoomBy");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).zoomBy(f);
            c0wb1.get().LIZ();
            return;
        }
        super.zoomBy(f);
    }

    public static void LJIIZILJ(C822450W8a c822450W8a) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.MultiPlatformLancet)) {
            LJIIJ(c822450W8a);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(c822450W8a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c822450W8a.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c822450W8a.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb2.append(!zGoBack);
        StringBuilderCache.release(sb2);
        if (zGoBack) {
            return;
        }
        LJIIJ(c822450W8a);
    }

    @Override // android.view.ViewGroup, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onInterceptTouchEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            zOnInterceptTouchEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onInterceptTouchEvent(motionEvent);
            c0wb1.get().LIZ();
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.co.we.WebViewContainer", "com_bytedance_webx_core_webview_WebViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C822450W8a, android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onTouchEvent");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            zOnTouchEvent = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onTouchEvent(motionEvent);
            c0wb1.get().LIZ();
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.co.we.WebViewContainer", "com_bytedance_webx_core_webview_WebViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIL(Object obj, String str) {
        super.addJavascriptInterface(obj, str);
    }

    public final void LJJIJ(ValueCallback valueCallback, String str) {
        super.evaluateJavascript(str, valueCallback);
    }

    public final void LJJIJIIJI(int i, int i2) {
        super.flingScroll(i, i2);
    }

    public final void LJJLIIIIJ(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public final void LJJLIIIJJI(ViewStructure viewStructure, int i) {
        super.onProvideAutofillVirtualStructure(viewStructure, i);
    }

    public final void LJJLJLI(int i, View view) {
        super.onVisibilityChanged(view, i);
    }

    public final void LJLI(WebMessage webMessage, Uri uri) {
        super.postWebMessage(webMessage, uri);
    }

    public final void LJLLJ(Executor executor, WebViewRenderProcessClient webViewRenderProcessClient) {
        super.setWebViewRenderProcessClient(executor, webViewRenderProcessClient);
    }

    public final String[] LJJIJIL(String str, String str2) {
        return super.getHttpAuthUsernamePassword(str, str2);
    }

    public final boolean LJJJZ(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public final boolean LJJLI(int i, KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    public final boolean LJLIL(int i, Rect rect) {
        return super.requestFocus(i, rect);
    }

    public void loadUrl(String str, C1JNY... c1jnyArr) {
        C0WB3 c0wb3 = C0WB2.LIZ;
        c0wb3.get().LIZ.push(c1jnyArr);
        GlobalProxyLancet.com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this, str);
        c0wb3.get().LIZ.pop();
    }

    public static void LJIIJJI(C822450W8a c822450W8a, String str) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.SecLinkLancet)) {
            LJZI(c822450W8a, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(c822450W8a, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJZI(c822450W8a, str);
    }

    public static void LJIILIIL(C822450W8a c822450W8a, String str) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.SecWebViewLancet)) {
            LJIIJJI(c822450W8a, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(c822450W8a, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJIIJJI(c822450W8a, str);
    }

    public static void LJIJI(C822450W8a c822450W8a, String str) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.WebViewLancet)) {
            LJIILIIL(c822450W8a, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(c822450W8a, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJIILIIL(c822450W8a, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, c822450W8a);
        }
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void addJavascriptInterface(Object obj, String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "addJavascriptInterface");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).addJavascriptInterface(obj, str);
            c0wb1.get().LIZ();
            return;
        }
        super.addJavascriptInterface(obj, str);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "evaluateJavascript");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).evaluateJavascript(str, valueCallback);
            c0wb1.get().LIZ();
            return;
        }
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void flingScroll(int i, int i2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "flingScroll");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).flingScroll(i, i2);
            c0wb1.get().LIZ();
            return;
        }
        super.flingScroll(i, i2);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final String[] getHttpAuthUsernamePassword(String str, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getHttpAuthUsernamePassword");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            String[] httpAuthUsernamePassword = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).getHttpAuthUsernamePassword(str, str2);
            c0wb1.get().LIZ();
            return httpAuthUsernamePassword;
        }
        return super.getHttpAuthUsernamePassword(str, str2);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onKeyDown");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnKeyDown = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onKeyDown(i, keyEvent);
            c0wb1.get().LIZ();
            return zOnKeyDown;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onKeyUp");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnKeyUp = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onKeyUp(i, keyEvent);
            c0wb1.get().LIZ();
            return zOnKeyUp;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onMeasure");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJIIIIZZ(i, i2);
            c0wb1.get().LIZ();
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // X.C822450W8a, android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onProvideAutofillVirtualStructure");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onProvideAutofillVirtualStructure(viewStructure, i);
            c0wb1.get().LIZ();
            return;
        }
        super.onProvideAutofillVirtualStructure(viewStructure, i);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onVisibilityChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJIIL(view, i);
            c0wb1.get().LIZ();
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void postUrl(String str, byte[] bArr) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "postUrl");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).postUrl(str, bArr);
            c0wb1.get().LIZ();
            return;
        }
        LJIJJLI(this, str, bArr);
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void postWebMessage(WebMessage webMessage, Uri uri) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "postWebMessage");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).postWebMessage(webMessage, uri);
            c0wb1.get().LIZ();
            return;
        }
        super.postWebMessage(webMessage, uri);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean requestFocus(int i, Rect rect) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "requestFocus");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zRequestFocus = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).requestFocus(i, rect);
            c0wb1.get().LIZ();
            return zRequestFocus;
        }
        return super.requestFocus(i, rect);
    }

    public static void LJZI(C822450W8a c822450W8a, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, c822450W8a)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, c822450W8a, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(1723718965);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/webx/core/webview/inner/WebViewContainerInner", "loadUrl", c822450W8a, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    public static void LJZL(C822450W8a c822450W8a, WebViewClient webViewClient) {
        if (!HeliosOptimize.shouldSkip(8400105, c822450W8a)) {
            Object[] objArr = {webViewClient};
            if (!HeliosOptimize.shouldSkip(8400105, c822450W8a, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
                extraInfo.setHashTokenValue(95748615);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400105, "com/bytedance/webx/core/webview/inner/WebViewContainerInner", "setWebViewClient", c822450W8a, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.setWebViewClient(webViewClient);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void loadUrl(String str, Map<String, String> map) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "loadUrl");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).loadUrl(str, map);
            c0wb1.get().LIZ();
            return;
        }
        LJIJJ(this, str, map);
    }

    @Override // X.C822450W8a, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void setWebViewRenderProcessClient(Executor executor, WebViewRenderProcessClient webViewRenderProcessClient) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setWebViewRenderProcessClient");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setWebViewRenderProcessClient(executor, webViewRenderProcessClient);
            c0wb1.get().LIZ();
            return;
        }
        super.setWebViewRenderProcessClient(executor, webViewRenderProcessClient);
    }

    public static void LJIILL(C822450W8a c822450W8a, WebViewClient webViewClient) throws JSONException {
        if ((c822450W8a instanceof SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.webx.co.we.WebViewContainer", "INVOKESPECIAL_com_bytedance_webx_core_webview_WebViewContainer_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJZL(c822450W8a, webViewClient);
            return;
        }
        if (WebViewCSRFSettings.INSTANCE.get() && webViewClient != null) {
            WebSettings settings = c822450W8a.getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                settings.setUserAgentString(sb.toString());
            }
        }
        LJZL(c822450W8a, webViewClient);
    }

    public WebViewContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final void LJJJJ(String str, String str2, String str3) {
        super.loadData(str, str2, str3);
    }

    public final void LJJJJZI(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
    }

    public final void LJLJI(String str, String str2, String str3) {
        super.savePassword(str, str2, str3);
    }

    public final void LJLJJLL(String str, boolean z, ValueCallback<String> valueCallback) {
        super.saveWebArchive(str, z, valueCallback);
    }

    public final boolean LJJL(int i, int i2, KeyEvent keyEvent) {
        return super.onKeyMultiple(i, i2, keyEvent);
    }

    public final void LL(String str, Map<String, String> map, C1JNY... c1jnyArr) {
        C0WB3 c0wb3 = C0WB2.LIZ;
        c0wb3.get().LIZ.push(c1jnyArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this, str, map);
        c0wb3.get().LIZ.pop();
    }

    public static void LJIIL(C822450W8a c822450W8a, String str, Map map) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.SecLinkLancet)) {
            LJZ(c822450W8a, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(c822450W8a, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJZ(c822450W8a, str, map);
    }

    public static void LJIILJJIL(C822450W8a c822450W8a, String str, Map map) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.SecWebViewLancet)) {
            LJIIL(c822450W8a, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(c822450W8a, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJIIL(c822450W8a, str, map);
    }

    public static void LJIJ(C822450W8a c822450W8a, String str, Map map) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.MultiPlatformLancet)) {
            LJIILJJIL(c822450W8a, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(c822450W8a, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(c822450W8a, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LJIILJJIL(c822450W8a, str, map);
    }

    public static void LJIJJ(C822450W8a c822450W8a, String str, Map map) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.WebViewLancet)) {
            LJIJ(c822450W8a, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(c822450W8a, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJIJ(c822450W8a, str, map);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, c822450W8a);
        }
    }

    public static void LJIJJLI(C822450W8a c822450W8a, String str, byte[] bArr) {
        if (C0WN4.LIZIZ(c822450W8a, HostLancetType.WebViewLancet)) {
            super.postUrl(str, bArr);
            return;
        }
        String strOnPostUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onPostUrl(c822450W8a, str);
        if (!TextUtils.isEmpty(strOnPostUrl)) {
            str = strOnPostUrl;
        }
        super.postUrl(str, bArr);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void loadData(String str, String str2, String str3) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "loadData");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).loadData(str, str2, str3);
            c0wb1.get().LIZ();
            return;
        }
        super.loadData(str, str2, str3);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onFocusChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJII(z, i, rect);
            c0wb1.get().LIZ();
            return;
        }
        super.onFocusChanged(z, i, rect);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onKeyMultiple");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zOnKeyMultiple = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).onKeyMultiple(i, i2, keyEvent);
            c0wb1.get().LIZ();
            return zOnKeyMultiple;
        }
        return super.onKeyMultiple(i, i2, keyEvent);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void savePassword(String str, String str2, String str3) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "savePassword");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).savePassword(str, str2, str3);
            c0wb1.get().LIZ();
            return;
        }
        super.savePassword(str, str2, str3);
    }

    public static void LJZ(C822450W8a c822450W8a, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, c822450W8a)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, c822450W8a, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(1251100189);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/webx/core/webview/inner/WebViewContainerInner", "loadUrl", c822450W8a, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str, map);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "saveWebArchive");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).saveWebArchive(str, z, valueCallback);
            c0wb1.get().LIZ();
            return;
        }
        super.saveWebArchive(str, z, valueCallback);
    }

    public final void LJJLIIIJ(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
    }

    public final void LJJLIIIJLJLI(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    public final void LJJLIIIJLLLLLLLZ(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public final void LJLL(String str, String str2, String str3, String str4) {
        super.setHttpAuthUsernamePassword(str, str2, str3, str4);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onOverScrolled");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJIIIZ(i, i2, z, z2);
            c0wb1.get().LIZ();
            return;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onScrollChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJIIJ(i, i2, i3, i4);
            c0wb1.get().LIZ();
            return;
        }
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onSizeChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJIIJJI(i, i2, i3, i4);
            c0wb1.get().LIZ();
            return;
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "setHttpAuthUsernamePassword");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).setHttpAuthUsernamePassword(str, str2, str3, str4);
            c0wb1.get().LIZ();
            return;
        }
        super.setHttpAuthUsernamePassword(str, str2, str3, str4);
    }

    public final void LJJJJI(String str, String str2, String str3, String str4, String str5) {
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "loadDataWithBaseURL");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).loadDataWithBaseURL(str, str2, str3, str4, str5);
            c0wb1.get().LIZ();
            return;
        }
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public final boolean LJJZZI(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "overScrollBy");
        if (abstractC822490W8eLIZIZ instanceof AbstractC2401321Ish) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIILJJIL = ((AbstractC2401321Ish) abstractC822490W8eLIZIZ).LJIILJJIL(i, i2, i3, i4, i5, i6, i7, i8, z);
            c0wb1.get().LIZ();
            return zLJIILJJIL;
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
