package com.bytedance.bdp.app.miniapp.ttwebview;

import X.C1782700wNl;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IBdpTTWebViewExtension {
    C1782700wNl LIZ();

    long LIZIZ(WebMessagePort webMessagePort);

    WebMessagePort[] LIZJ();

    String LIZLLL();

    void blankDetectAsync(Integer num, IBdpTTWebBlankDetectListener iBdpTTWebBlankDetectListener);

    boolean enableFeature(int i);

    long getLoadingStatusCode();

    boolean isFeatureSupport(int i);

    void registerPlatformView(View view, int i);

    void setPerformanceTimingFeatureEnable(String str, JSONObject jSONObject);

    void setPerformanceTimingListener(IBdpTTWebPerformanceTimingListener iBdpTTWebPerformanceTimingListener);

    void setPlatformViewLayersScrollListener(IBdpTTWebPlatformViewLayersScrollListener iBdpTTWebPlatformViewLayersScrollListener);

    void setWebTouchHitCallback(String[] strArr, ValueCallback<JSONObject> valueCallback);

    IBdpTTWebComponentPluginManager setupComponentPluginManager();
}
