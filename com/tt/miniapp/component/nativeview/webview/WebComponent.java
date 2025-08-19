package com.tt.miniapp.component.nativeview.webview;

import android.content.Context;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class WebComponent extends StatefulNativeComponent {
    public NativeWebView mNativeWebView;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String getUrl() {
        NativeWebView nativeWebView = this.mNativeWebView;
        if (nativeWebView != null) {
            return nativeWebView.getUrl();
        }
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public boolean onBackPressed() {
        NativeWebView nativeWebView = this.mNativeWebView;
        Intrinsics.checkNotNull(nativeWebView);
        return nativeWebView.onBackPressed();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) throws JSONException {
        super.onDestroy(webEventCallback);
        NativeWebView nativeWebView = this.mNativeWebView;
        Intrinsics.checkNotNull(nativeWebView);
        nativeWebView.removeView();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        NativeWebView nativeWebView = this.mNativeWebView;
        Intrinsics.checkNotNull(nativeWebView);
        nativeWebView.onPause();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        NativeWebView nativeWebView = this.mNativeWebView;
        Intrinsics.checkNotNull(nativeWebView);
        nativeWebView.onResume();
    }

    public final void evaluateJavascript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkNotNullParameter(script, "script");
        NativeWebView nativeWebView = this.mNativeWebView;
        if (nativeWebView != null) {
            nativeWebView.evaluateJavascript(script, valueCallback);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        NativeWebView nativeWebView = this.mNativeWebView;
        Intrinsics.checkNotNull(nativeWebView);
        nativeWebView.updateView(updateProperties);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        NativeWebView nativeWebView = new NativeWebView(context.getApplicationContext(), getComponentId(), properties.optString("routeId", null), container, getWebViewRuntime(), getMiniAppContext());
        this.mNativeWebView = nativeWebView;
        Intrinsics.checkNotNull(nativeWebView);
        nativeWebView.addView(properties);
        NativeWebView nativeWebView2 = this.mNativeWebView;
        Intrinsics.checkNotNull(nativeWebView2);
        return nativeWebView2;
    }
}
