package com.tt.miniapp.component.nativeview.camera;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.view.View;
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
public final class CameraComponent extends StatefulNativeComponent {
    public Camera mCamera;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) throws CameraAccessException {
        super.onDestroy(webEventCallback);
        Camera camera = this.mCamera;
        Intrinsics.checkNotNull(camera);
        camera.removeView(getComponentId(), webEventCallback);
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) throws JSONException, CameraAccessException {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        Camera camera = this.mCamera;
        Intrinsics.checkNotNull(camera);
        camera.onViewPause();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        Camera camera = this.mCamera;
        Intrinsics.checkNotNull(camera);
        camera.onViewResume();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        Camera camera = this.mCamera;
        Intrinsics.checkNotNull(camera);
        camera.updateView(updateProperties, webEventCallback);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Camera camera = new Camera(this, container, getWebViewId());
        this.mCamera = camera;
        Intrinsics.checkNotNull(camera);
        camera.addView(properties, webEventCallback);
        Camera camera2 = this.mCamera;
        Intrinsics.checkNotNull(camera2);
        return camera2;
    }
}
