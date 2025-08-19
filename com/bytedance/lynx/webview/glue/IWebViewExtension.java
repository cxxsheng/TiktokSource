package com.bytedance.lynx.webview.glue;

import X.C21710719rC;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111;
import com.bytedance.lynx.webview.glue.sdk111.IPlatformViewLayersScrollListenersdk111;
import com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionNetsdk111;
import com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionPerfermancesdk111;
import com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionTTRendersdk111;
import com.bytedance.lynx.webview.glue.sdk111.IWebViewExtensionsdk111;
import com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112;
import com.bytedance.lynx.webview.glue.sdk112.IRenderProcessGoneListenerWrappersdk112;
import com.bytedance.lynx.webview.glue.sdk112.IRenderProcessGoneListenersdk112;
import com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionNetsdk112;
import com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionPerfermancesdk112;
import com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionTTRendersdk112;
import com.bytedance.lynx.webview.glue.sdk112.IWebViewExtensionsdk112;
import com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113;
import com.bytedance.lynx.webview.glue.sdk113.IPredictorEventListenersdk113;
import com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionNetsdk113;
import com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionPerfermancesdk113;
import com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionPredictorsdk113;
import com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113;

/* loaded from: classes41.dex */
public interface IWebViewExtension extends IWebViewExtensionsdk111, IWebViewExtensionTTRendersdk111, IWebViewExtensionNetsdk111, IWebViewExtensionPerfermancesdk111, IWebViewExtensionsdk112, IWebViewExtensionTTRendersdk112, IWebViewExtensionNetsdk112, IWebViewExtensionPerfermancesdk112, IWebViewExtensionsdk113, IWebViewExtensionNetsdk113, IWebViewExtensionPredictorsdk113, IWebViewExtensionPerfermancesdk113 {

    public interface MemoryEventListener {
        /* synthetic */ void onGLOom(WebView webView, String str);

        /* synthetic */ void onImageDecodeOom(WebView webView, String str);

        /* synthetic */ void onMemoryPressure(WebView webView, int i, String str);
    }

    /* loaded from: classes48.dex */
    public interface PerformanceTimingListener extends IPerformanceTimingListenersdk111, IPerformanceTimingListenersdk112, IPerformanceTimingListenersdk113 {
    }

    public interface PlatformViewLayersScrollListener extends IPlatformViewLayersScrollListenersdk111 {
    }

    public static class PredictorEventListener extends IPredictorEventListenersdk113 {
    }

    public interface RenderProcessGoneListener extends IRenderProcessGoneListenersdk112 {
    }

    public interface RenderProcessGoneListenerWrapper extends IRenderProcessGoneListenerWrappersdk112 {
    }

    public static class ResourceEventListener extends C21710719rC {
    }

    public interface ResourceLoadListener extends IWebViewExtensionsdk113.IResourceLoadListenerSdk113 {
    }

    public interface TTAdblockEventListener extends IWebViewExtensionsdk113.ITTAdblockEventListenerSdk113 {
    }

    public interface TTSafeBrowsingListener extends IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113 {
    }

    public interface TTUserResponseListener {
        void onSaveLoginPassword(ValueCallback<Integer> valueCallback);
    }

    void addResourceEventListener(ResourceEventListener resourceEventListener);

    void displaySafeBrowsingWarningAgain();

    void removeResourceEventListener(ResourceEventListener resourceEventListener);

    void setMemoryEventListener(MemoryEventListener memoryEventListener);

    void setPerformanceTimingListener(PerformanceTimingListener performanceTimingListener);

    void setPlatformViewLayersScrollListener(PlatformViewLayersScrollListener platformViewLayersScrollListener);

    void setPredictorEventListener(PredictorEventListener predictorEventListener);

    void setRenderProcessGoneListener(RenderProcessGoneListener renderProcessGoneListener);

    void setResourceLoadListener(ResourceLoadListener resourceLoadListener);

    void setTTAdblockEventListener(TTAdblockEventListener tTAdblockEventListener);

    void setTTSafeBrowsingListener(TTSafeBrowsingListener tTSafeBrowsingListener);

    void setTTUserResponseListener(TTUserResponseListener tTUserResponseListener);
}
