package com.tt.miniapp.component.nativeview.canvas;

import X.C0XNL;
import X.C1CCK;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.view.webcore.BaseWebView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class Canvas extends FrameLayout {
    public static final Companion Companion = new Companion();
    public BdpAppContext appContext;
    public String mCameraId;
    public final Lazy mCanvasRenderer$delegate;
    public boolean mDisableScroll;
    public boolean mEmbedMode;
    public TextureView mEngineView;

    public interface AddViewResultListener {
        void onFailed(Exception exc);

        void onSuccess(long j);
    }

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_canvas_Canvas__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_canvas_Canvas_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final AbsCanvasRenderer getMCanvasRenderer() {
        return (AbsCanvasRenderer) this.mCanvasRenderer$delegate.getValue();
    }

    public final void setDisableScroll(boolean z) {
        this.mDisableScroll = z;
    }

    public final void setAppContext(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "<set-?>");
        this.appContext = bdpAppContext;
    }

    public final void setup(AddViewResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AbsCanvasRenderer mCanvasRenderer = getMCanvasRenderer();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.mEngineView = mCanvasRenderer.createView(context);
        AbsCanvasRenderer mCanvasRenderer2 = getMCanvasRenderer();
        TextureView textureView = this.mEngineView;
        Intrinsics.checkNotNull(textureView);
        mCanvasRenderer2.addView(textureView, listener);
        TextureView textureView2 = this.mEngineView;
        Intrinsics.checkNotNull(textureView2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textureView2, new View.OnTouchListener() { // from class: com.tt.miniapp.component.nativeview.canvas.Canvas.setup.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Canvas canvas = Canvas.this;
                if (canvas.mDisableScroll) {
                    canvas.getParent().requestDisallowInterceptTouchEvent(true);
                }
                AbsCanvasRenderer mCanvasRenderer3 = Canvas.this.getMCanvasRenderer();
                Intrinsics.checkNotNullExpressionValue(view, "view");
                Intrinsics.checkNotNullExpressionValue(motionEvent, "motionEvent");
                mCanvasRenderer3.dispatchTouch(view, motionEvent);
                return true;
            }
        });
        addView(this.mEngineView, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Canvas(Context context, BdpAppContext appContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mCameraId = "";
        this.mCanvasRenderer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 409));
    }

    public static boolean com_tt_miniapp_component_nativeview_canvas_Canvas_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(Canvas canvas, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(canvas.com_tt_miniapp_component_nativeview_canvas_Canvas__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, canvas);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.can1.Canvas", "com_tt_miniapp_component_nativeview_canvas_Canvas_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void removeView(AbsCanvasRenderer.RemoveResultListener removeResultListener, CanvasComponent component) {
        WebViewManager.IRender webViewRuntime;
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.mEmbedMode && (webViewRuntime = component.getWebViewRuntime()) != null && (webView = webViewRuntime.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            pluginManager.unbindSurfaceView(this.mCameraId);
        }
        TextureView textureView = this.mEngineView;
        if (textureView != null) {
            getMCanvasRenderer().removeView(textureView, removeResultListener);
        }
    }

    public final void setupEmbedMode(final AddViewResultListener listener, String id, final CanvasComponent component) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(component, "component");
        this.mEmbedMode = true;
        this.mCameraId = id;
        WebViewManager.IRender webViewRuntime = component.getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime);
        IBdpTTWebComponentPluginManager pluginManager = webViewRuntime.getWebView().getPluginManager();
        if (pluginManager != null) {
            pluginManager.LJFF(id, new C1CCK() { // from class: com.tt.miniapp.component.nativeview.canvas.Canvas.setupEmbedMode.1
                public SurfaceTexture surfaceTexture;

                @Override // X.C1CCK
                public void onSurfaceDestroyed() {
                    TextureView textureView;
                    TextureView.SurfaceTextureListener surfaceTextureListener;
                    BdpLogger.i("tma_Canvas", "surface destroyed");
                    SurfaceTexture surfaceTexture = this.surfaceTexture;
                    if (surfaceTexture != null && (textureView = Canvas.this.mEngineView) != null && (surfaceTextureListener = textureView.getSurfaceTextureListener()) != null) {
                        surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
                    }
                    Canvas canvas = Canvas.this;
                    TextureView textureView2 = canvas.mEngineView;
                    if (textureView2 != null) {
                        canvas.getMCanvasRenderer().onSurfaceDestroyed(textureView2);
                    }
                }

                @Override // X.C1CCK
                public boolean onTouchEvent(MotionEvent event) {
                    WebViewManager.IRender webViewRuntime2;
                    BaseWebView webView;
                    boolean z;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (Canvas.this.mDisableScroll && (webViewRuntime2 = component.getWebViewRuntime()) != null && (webView = webViewRuntime2.getWebView()) != null) {
                        if (event.getAction() != 1 && event.getAction() != 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        webView.setRequestedNotInterceptTouch(z);
                    }
                    Canvas canvas = Canvas.this;
                    TextureView textureView = canvas.mEngineView;
                    if (textureView != null) {
                        canvas.getMCanvasRenderer().dispatchTouch(textureView, event);
                    }
                    if (event.getAction() != 2) {
                        return true;
                    }
                    return Canvas.this.mDisableScroll;
                }

                @Override // X.C1CCK
                public void onBindSurface(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) {
                    Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                    Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
                    BdpLogger.i("tma_Canvas", "bind surface");
                    this.surfaceTexture = surfaceTexture;
                    Canvas canvas = Canvas.this;
                    AbsCanvasRenderer mCanvasRenderer = canvas.getMCanvasRenderer();
                    Context context = Canvas.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    TextureView textureViewCreateEmbedModeView = mCanvasRenderer.createEmbedModeView(context);
                    Canvas canvas2 = Canvas.this;
                    AddViewResultListener addViewResultListener = listener;
                    textureViewCreateEmbedModeView.setSurfaceTexture(surfaceTexture);
                    canvas2.getMCanvasRenderer().addView(textureViewCreateEmbedModeView, addViewResultListener);
                    canvas2.getMCanvasRenderer().onSurfaceCreated(textureViewCreateEmbedModeView);
                    canvas.mEngineView = textureViewCreateEmbedModeView;
                }

                @Override // X.C1CCK
                public void onSurfaceSizeChanged(int i, int i2, int i3, int i4) {
                    TextureView textureView;
                    TextureView.SurfaceTextureListener surfaceTextureListener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("surface size changed, w: ");
                    sb.append(i3);
                    sb.append(", h: ");
                    sb.append(i4);
                    BdpLogger.i("tma_Canvas", StringBuilderCache.release(sb));
                    Canvas canvas = Canvas.this;
                    TextureView textureView2 = canvas.mEngineView;
                    if (textureView2 != null) {
                        canvas.getMCanvasRenderer().onSurfaceChanged(textureView2, i3, i4);
                    }
                    SurfaceTexture surfaceTexture = this.surfaceTexture;
                    if (surfaceTexture != null && (textureView = Canvas.this.mEngineView) != null && (surfaceTextureListener = textureView.getSurfaceTextureListener()) != null) {
                        surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i3, i4);
                    }
                }
            }, null);
        }
    }
}
