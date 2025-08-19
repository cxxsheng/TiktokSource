package com.bytedance.ies.bullet.service.webkit;

import X.C1525480pgt;
import android.net.Uri;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.service.base.IEventHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsWebKitDelegate {
    public final BaseBulletService a;

    public boolean bulletContextIsInitialized() {
        return true;
    }

    public abstract SSWebView createWebView(String str);

    public void delegateLoadUrl(SSWebView webView, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(webView, "webView");
    }

    public abstract BulletContext getContext();

    public String injectUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return url;
    }

    public boolean isDelegateLoadResource(String str) {
        return false;
    }

    public boolean isDelegateLoadUrl(String str) {
        return false;
    }

    public WebResourceResponse loadPiaResource(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return null;
    }

    public WebResourceResponse loadResource(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return null;
    }

    public WebResourceResponse loadResource(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return null;
    }

    public void onLoadFail() {
    }

    public void onLoadStart(String url, String sessionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }

    public void onLoadSuccess() {
    }

    public void onPageStarted() {
    }

    public void onWebViewCreate(View view, WebKitView kitView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(kitView, "kitView");
    }

    public abstract SchemaModelUnion parseSchema(String str, String str2);

    public IEventHandler provideEventHandler() {
        return null;
    }

    public abstract C1525480pgt provideWebKitInitParams();

    public void release(IKitViewService kitViewService) {
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
    }

    public void updateGlobalProps(Uri uri, View view) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void updateGlobalProps(View view, Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
    }

    public final BaseBulletService getService() {
        return this.a;
    }

    public AbsWebKitDelegate(BaseBulletService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.a = service;
    }
}
