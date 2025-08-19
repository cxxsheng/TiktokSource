package com.tt.miniapp.component.nativeview;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.option.ext.WebEventCallback;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BaseNativeComponent<RENDER, CONTAINER, PAGE> implements LifecycleOwner {
    public static final Companion Companion = new Companion();
    public String componentName;
    public View view;
    public RENDER webViewRuntime;
    public int componentId = -1;
    public int webViewId = -1;
    public String embedId = "";
    public final Lazy componentLifecycle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11((BaseNativeComponent) this, 522));
    public ParamsProvider properties = ParamsProvider.Empty.INSTANCE;

    public static final class Companion {
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapp.component.nativeview.BaseNativeComponent.createView()");
    }

    public void dispatchKeyDown(int i, KeyEvent keyEvent) {
    }

    public abstract BdpAppContext getBdpAppContext();

    public String getConsoleMsg() {
        return null;
    }

    public abstract PAGE getPage();

    public boolean isDrawAdPlaying() {
        return false;
    }

    public void onAdStateChange(String adType, AudioStatus.AudioStatusState adState) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adState, "adState");
    }

    public boolean onBackPressed() {
        return false;
    }

    public abstract View onCreateView(Context context, CONTAINER container, ParamsProvider paramsProvider, WebEventCallback webEventCallback);

    public void onDestroy(WebEventCallback webEventCallback) {
    }

    public boolean onExecute(String action, ParamsProvider params, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    public abstract void onUpdateView(ParamsProvider paramsProvider, WebEventCallback webEventCallback);

    public void onViewCreated() {
    }

    public void onWebViewChanged(CONTAINER container, WebEventCallback webEventCallback) {
    }

    public abstract void publishEventToJsc(String str, String str2);

    public abstract void publishEventToWebView(String str, String str2);

    public final int getComponentId() {
        return this.componentId;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getEmbedId() {
        return this.embedId;
    }

    public final ParamsProvider getProperties() {
        return this.properties;
    }

    public final View getView() {
        return this.view;
    }

    public final int getWebViewId() {
        return this.webViewId;
    }

    public final RENDER getWebViewRuntime() {
        return this.webViewRuntime;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getComponentLifecycle();
    }

    public final LifecycleRegistry getComponentLifecycle() {
        return (LifecycleRegistry) this.componentLifecycle$delegate.getValue();
    }

    public final void setComponentId(int i) {
        this.componentId = i;
    }

    public final void setComponentName(String str) {
        this.componentName = str;
    }

    public final void setWebViewId(int i) {
        this.webViewId = i;
    }

    public final void setWebViewRuntime(RENDER render) {
        this.webViewRuntime = render;
    }

    public final void setEmbedId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.embedId = str;
    }

    public final void setProperties(ParamsProvider paramsProvider) {
        Intrinsics.checkNotNullParameter(paramsProvider, "<set-?>");
        this.properties = paramsProvider;
    }

    public final void destroy(WebEventCallback webEventCallback) {
        onDestroy(webEventCallback);
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public void attach(RENDER render) {
        if (this.webViewRuntime == null) {
            this.webViewRuntime = render;
        } else {
            DebugUtil.logOrThrow("BaseNativeComponent", "already attached");
        }
    }

    public final void destroyAsync(WebEventCallback webViewEventCallback) {
        Intrinsics.checkNotNullParameter(webViewEventCallback, "webViewEventCallback");
        onDestroy(webViewEventCallback);
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public final void changeWebView(CONTAINER container, WebEventCallback webEventCallback) {
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        onWebViewChanged(container, webEventCallback);
    }

    public final void updateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        onUpdateView(updateProperties, webEventCallback);
        this.properties.putAll(updateProperties);
    }

    public final void updateViewAsync(ParamsProvider updateProperties, WebEventCallback webViewEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        Intrinsics.checkNotNullParameter(webViewEventCallback, "webViewEventCallback");
        onUpdateView(updateProperties, webViewEventCallback);
        this.properties.putAll(updateProperties);
    }

    public final boolean execute(String action, ParamsProvider params, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(params, "params");
        return onExecute(action, params, webEventCallback);
    }

    public final View createViewV1(Context context, CONTAINER container, ParamsProvider properties) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.properties = properties;
        this.view = onCreateView(context, container, properties, null);
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        onViewCreated();
        View view = this.view;
        Intrinsics.checkNotNull(view);
        return view;
    }

    public final View createView(Context context, CONTAINER container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.properties = properties;
        View viewOnCreateView = onCreateView(context, container, properties, webEventCallback);
        this.view = viewOnCreateView;
        Intrinsics.checkNotNull(viewOnCreateView);
        android_view_View_fork_by_sceneContext_setId(viewOnCreateView, this.componentId);
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        onViewCreated();
        View view = this.view;
        Intrinsics.checkNotNull(view);
        return view;
    }

    public final View createViewAsync(Context context, CONTAINER container, ParamsProvider properties, WebEventCallback webViewEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(webViewEventCallback, "webViewEventCallback");
        this.properties = properties;
        this.view = onCreateView(context, container, properties, webViewEventCallback);
        getComponentLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        onViewCreated();
        return this.view;
    }
}
