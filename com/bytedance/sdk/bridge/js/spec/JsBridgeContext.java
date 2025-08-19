package com.bytedance.sdk.bridge.js.spec;

import X.C0WAL;
import X.C1517670pUI;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebView;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class JsBridgeContext implements IBridgeContext {
    public final String callBackId;
    public final String currentUrl;
    public final WeakReference<IWebView> webViewRef;

    public final String getCallBackId() {
        return this.callBackId;
    }

    @Override // com.bytedance.sdk.bridge.model.IBridgeContext
    public IWebView getIWebView() {
        return this.webViewRef.get();
    }

    public final String getUri() {
        if (TextUtils.isEmpty(this.currentUrl)) {
            IWebView iWebView = this.webViewRef.get();
            if (iWebView != null) {
                return iWebView.getUrl();
            }
            return null;
        }
        return this.currentUrl;
    }

    @Override // com.bytedance.sdk.bridge.model.IBridgeContext
    public WebView getWebView() {
        IWebView iWebView = this.webViewRef.get();
        if (!(iWebView instanceof C0WAL)) {
            iWebView = null;
        }
        C0WAL c0wal = (C0WAL) iWebView;
        if (c0wal == null) {
            return null;
        }
        return c0wal.a.get();
    }

    @Override // com.bytedance.sdk.bridge.model.IBridgeContext
    public Activity getActivity() {
        ViewParent parent;
        Object obj;
        Context context;
        Activity activity;
        IWebView iWebView = this.webViewRef.get();
        if (iWebView != null && (activity = iWebView.getActivity()) != null) {
            return activity;
        }
        WebView webView = getWebView();
        if (webView != null) {
            for (Context context2 = webView.getContext(); context2 != null && (context2 instanceof ContextWrapper); context2 = ((ContextWrapper) context2).getBaseContext()) {
                if (context2 instanceof Activity) {
                    return (Activity) context2;
                }
            }
        }
        WebView webView2 = getWebView();
        if (webView2 != null) {
            parent = webView2.getParent();
            while (parent != null) {
                if (!(parent instanceof View)) {
                    obj = null;
                } else {
                    obj = parent;
                }
                View view = (View) obj;
                if (view != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                if (context instanceof Activity) {
                    break;
                }
                parent = parent.getParent();
            }
        } else {
            parent = null;
        }
        boolean z = parent instanceof View;
        Object obj2 = parent;
        if (!z) {
            obj2 = null;
        }
        View view2 = (View) obj2;
        if (view2 != null) {
            for (Context context3 = view2.getContext(); context3 != null && (context3 instanceof ContextWrapper); context3 = ((ContextWrapper) context3).getBaseContext()) {
                if (context3 instanceof Activity) {
                    return (Activity) context3;
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.bridge.model.IBridgeContext
    public void callback(BridgeResult bridgeResult) {
        IWebView iWebView = getIWebView();
        if (!TextUtils.isEmpty(this.callBackId) && iWebView != null) {
            String str = C1517670pUI.LIZ;
            String str2 = this.callBackId;
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            C1517670pUI.LJI(str2, bridgeResult.toJSON(), iWebView, false, null);
        }
    }

    public JsBridgeContext(IWebView iWebView, String str, String str2) {
        this.callBackId = str;
        this.currentUrl = str2;
        this.webViewRef = new WeakReference<>(iWebView);
    }
}
