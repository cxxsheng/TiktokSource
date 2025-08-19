package com.tt.miniapphost.ad.mannor.draw;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DrawAdComponent extends StatefulNativeComponent {
    public DrawAdView mDrawAdView;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawAdComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        DrawAdView drawAdView = this.mDrawAdView;
        if (drawAdView != null) {
            drawAdView.onDestroy();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        DrawAdView drawAdView = this.mDrawAdView;
        if (drawAdView != null) {
            drawAdView.onPagePause();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        DrawAdView drawAdView = this.mDrawAdView;
        if (drawAdView != null) {
            drawAdView.onPageResume();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageStop(owner);
        DrawAdView drawAdView = this.mDrawAdView;
        if (drawAdView != null) {
            drawAdView.onPageStop();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        DrawAdView drawAdView = this.mDrawAdView;
        if (drawAdView != null) {
            drawAdView.updateView(updateProperties, webEventCallback);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.mDrawAdView = new DrawAdView(container, this);
        properties.put("webviewId", Integer.valueOf(getWebViewId()));
        DrawAdView drawAdView = this.mDrawAdView;
        Intrinsics.checkNotNull(drawAdView);
        drawAdView.addView(properties, webEventCallback);
        DrawAdView drawAdView2 = this.mDrawAdView;
        Intrinsics.checkNotNull(drawAdView2);
        return drawAdView2;
    }
}
