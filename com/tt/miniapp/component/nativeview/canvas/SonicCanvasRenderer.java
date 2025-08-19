package com.tt.miniapp.component.nativeview.canvas;

import X.C1792080wct;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.sonic.amazing_engine.SonicAmazingService;
import com.bytedance.sonic.audio.SonicAudioLoaderService;
import com.bytedance.sonic.audio.SonicAudioService;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.io.SonicLoaderService;
import com.bytedance.sonic.base.service.ui.SonicFrameService;
import com.bytedance.sonic.base.service.ui.SonicLooperFrameService;
import com.bytedance.sonic.camera.SonicCameraService;
import com.bytedance.sonic.canvas.SonicCanvasService;
import com.bytedance.sonic.canvas.SonicView;
import com.bytedance.sonic.canvas.video.SonicPlayerImpl;
import com.bytedance.sonic.canvas.video.SonicPlayerService;
import com.bytedance.sonic.media_recorder.SonicMediaRecorderService;
import com.bytedance.sonic.permission.SonicPermissionService;
import com.bytedance.sonic.vecamera.SonicVeCameraService;
import com.bytendace.sonic.bytenn.SonicBytennService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.activity.ActivityServiceInterface;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import com.tt.miniapp.card.MiniAppCardService;
import com.tt.miniapp.component.SonicAudioLoaderServiceImpl;
import com.tt.miniapp.component.SonicCameraServiceImpl;
import com.tt.miniapp.component.SonicLoaderServiceImpl;
import com.tt.miniapp.component.SonicPermissionServiceImpl;
import com.tt.miniapp.component.SonicRecorderServiceImpl;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicCanvasRenderer extends AbsCanvasRenderer {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public boolean mIsReady;
    public final Lazy mJsRuntimeManager$delegate;
    public SonicApp mSonicApp;
    public final ConcurrentHashMap<View, SonicView> mSonicViewMap;
    public final Object mSyncObj;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void notifyLayoutUpdate(View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public CanvasRenderEngineType engineType() {
        return CanvasRenderEngineType.SONIC;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public boolean isEngineReady() {
        return this.mIsReady;
    }

    public final JsRuntimeService getMJsRuntimeManager() {
        return (JsRuntimeService) this.mJsRuntimeManager$delegate.getValue();
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void destroy() {
        SonicApp sonicApp = this.mSonicApp;
        if (sonicApp != null) {
            sonicApp.destroy();
        }
        this.mIsReady = false;
        this.mSonicApp = null;
        getMAllCamera().clear();
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void resume() {
        ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).postOnJsc("MiniAppCard resume", new ALambdaS919S0100000_35(this, 226));
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void registerExtraService() {
        SonicApp sonicApp = this.mSonicApp;
        if (sonicApp != null) {
            sonicApp.registerService(SonicAmazingService.class, new SonicAmazingService());
        }
        SonicApp sonicApp2 = this.mSonicApp;
        if (sonicApp2 != null) {
            sonicApp2.registerService(SonicBytennService.class, new SonicBytennService());
        }
        SonicApp sonicApp3 = this.mSonicApp;
        if (sonicApp3 != null) {
            sonicApp3.registerService(SonicVeCameraService.class, new SonicVeCameraService());
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void pause() {
        if (this.appContext.getAppInfo().isLiveInteractTool() && (!((ForeBackgroundService) this.appContext.getService(ForeBackgroundService.class)).isBackground() || ((MiniAppCardService) this.appContext.getService(MiniAppCardService.class)).hasResumedCard())) {
            return;
        }
        ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).postOnJsc("MiniAppCard pause", new ALambdaS919S0100000_35(this, 225));
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void registerDefaultService() {
        SonicApp sonicApp = this.mSonicApp;
        if (sonicApp != null) {
            sonicApp.registerService(SonicLoaderService.class, new SonicLoaderServiceImpl(this.appContext));
        }
        SonicApp sonicApp2 = this.mSonicApp;
        if (sonicApp2 != null) {
            sonicApp2.registerService(SonicFrameService.class, new SonicLooperFrameService());
        }
        SonicApp sonicApp3 = this.mSonicApp;
        if (sonicApp3 != null) {
            sonicApp3.registerService(SonicCanvasService.class, new SonicCanvasService());
        }
        SonicApp sonicApp4 = this.mSonicApp;
        if (sonicApp4 != null) {
            sonicApp4.registerService(SonicCameraService.class, new SonicCameraServiceImpl(this.appContext));
        }
        SonicApp sonicApp5 = this.mSonicApp;
        if (sonicApp5 != null) {
            sonicApp5.registerService(SonicMediaRecorderService.class, new SonicRecorderServiceImpl(this.appContext));
        }
        SonicApp sonicApp6 = this.mSonicApp;
        if (sonicApp6 != null) {
            sonicApp6.registerService(SonicPermissionService.class, new SonicPermissionServiceImpl(this.appContext));
        }
        SonicApp sonicApp7 = this.mSonicApp;
        if (sonicApp7 != null) {
            sonicApp7.registerService(SonicAudioService.class, new SonicAudioService());
        }
        SonicApp sonicApp8 = this.mSonicApp;
        if (sonicApp8 != null) {
            sonicApp8.registerService(SonicAudioLoaderService.class, new SonicAudioLoaderServiceImpl(this.appContext));
        }
        SonicApp sonicApp9 = this.mSonicApp;
        if (sonicApp9 != null) {
            sonicApp9.registerService(SonicPlayerService.class, new SonicPlayerService() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer.registerDefaultService.1
                @Override // com.bytedance.sonic.canvas.video.SonicPlayerService
                public SonicPlayerService.SonicPlayer createPlayer() {
                    return new SonicPlayerImpl();
                }
            });
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public TextureView createEmbedModeView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new TextureView(context);
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public TextureView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new TextureView(context);
    }

    public final void setupSonicAppLifeCycle(final BdpAppContext bdpAppContext) {
        ((ActivityServiceInterface) bdpAppContext.getService(ActivityServiceInterface.class)).registerActivityLifecycleCallbacks(new ActivityServiceInterface.ActivityLifecycleCallbacks() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer.setupSonicAppLifeCycle.1
            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public Object uniquelyIdentify() {
                return this.mSonicApp;
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public boolean shouldUnregister() {
                if (this.mSonicApp == null) {
                    return true;
                }
                return false;
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Intrinsics.areEqual(activity, bdpAppContext.getCurrentActivity())) {
                    ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).postOnJsc("setupSonicAppLifeCycle onActivityResumed", new ALambdaS919S0100000_35(this, 228));
                }
            }

            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Intrinsics.areEqual(activity, bdpAppContext.getCurrentActivity())) {
                    if (bdpAppContext.getAppInfo().isLiveInteractTool() && ((MiniAppCardService) bdpAppContext.getService(MiniAppCardService.class)).hasResumedCard()) {
                        return;
                    }
                    ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).postOnJsc("setupSonicAppLifeCycle onActivityPaused", new ALambdaS919S0100000_35(this, 227));
                }
            }
        });
    }

    public SonicCanvasRenderer(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mSonicViewMap = new ConcurrentHashMap<>();
        this.mSyncObj = new Object();
        this.mJsRuntimeManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 410));
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void init(AbsCanvasRenderer.OnInitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Chain<N> map = getMJsRuntimeManager().loadJsRuntime().map(new ALambdaS611S0200000_35(this, listener, 29));
        final ALambdaS972S0100000_35 aLambdaS972S0100000_35 = new ALambdaS972S0100000_35(listener, 47);
        map.catchJava(Exception.class, new ICnCall() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer$init$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Exception param, Flow flow) {
                Function2 function2 = aLambdaS972S0100000_35;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void removeExtraSurface(View relatedView) {
        Intrinsics.checkNotNullParameter(relatedView, "relatedView");
        SonicView sonicView = this.mSonicViewMap.get(relatedView);
        if (sonicView == null) {
            BdpLogger.e("SonicCanvasRenderer", "Invalid view for removeExtraSurface");
        } else {
            sonicView.setOnFrameSurface(null);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void addView(TextureView view, Canvas.AddViewResultListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        addTextureViewToSonic(view, listener);
    }

    private final void addTextureViewToSonic(TextureView textureView, final Canvas.AddViewResultListener addViewResultListener) {
        SonicView.Companion.getClass();
        final SonicView sonicViewLIZ = SonicView.Companion.LIZ(textureView, false);
        textureView.setOpaque(false);
        textureView.setClickable(true);
        this.mSonicViewMap.put(textureView, sonicViewLIZ);
        if (this.mIsReady) {
            getMJsRuntimeManager().postOnJsc("createSonicViewCanvas 1", new ALambdaS258S0300000_35(this, sonicViewLIZ, addViewResultListener, 15));
        } else {
            init(new AbsCanvasRenderer.OnInitListener() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer.addTextureViewToSonic.2
                @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
                public void onSuccess() {
                    SonicCanvasRenderer.this.getMJsRuntimeManager().postOnJsc("createSonicViewCanvas 2", new ALambdaS258S0300000_35(SonicCanvasRenderer.this, sonicViewLIZ, addViewResultListener, 16));
                }

                @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
                public void onFail(Exception reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    addViewResultListener.onFailed(reason);
                }
            });
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void dispatchTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        SonicView sonicView = this.mSonicViewMap.get(view);
        if (sonicView == null) {
            BdpLogger.e("SonicCanvasRenderer", "Invalid view for dispatchTouch");
        } else {
            sonicView.onTouch(view, motionEvent);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void removeView(View view, AbsCanvasRenderer.RemoveResultListener removeResultListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        SonicView sonicView = this.mSonicViewMap.get(view);
        this.mSonicViewMap.remove(view);
        if (this.mIsReady && sonicView != null) {
            getMJsRuntimeManager().postOnJsc("Canvas removeView 1", new ALambdaS258S0300000_35(this, sonicView, removeResultListener, 19));
        } else {
            if (removeResultListener == null) {
                return;
            }
            removeResultListener.onFailed();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void setCastScreenPreferredFPS(View relatedView, int i) {
        Intrinsics.checkNotNullParameter(relatedView, "relatedView");
        SonicView sonicView = this.mSonicViewMap.get(relatedView);
        if (sonicView == null) {
            BdpLogger.e("SonicCanvasRenderer", "Invalid view for removeExtraSurface");
        } else {
            sonicView.setCastScreenPreferredFramePerSecond(i);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void setFirstFrameListener(View view, final AbsCanvasRenderer.FirstFrameListener firstFrameListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (firstFrameListener != null) {
            final SonicView sonicView = this.mSonicViewMap.get(view);
            if (sonicView != null) {
                sonicView.setPaintListener(new Runnable() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer$setFirstFrameListener$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        firstFrameListener.firstPaintCallback();
                        sonicView.setPaintListener(null);
                    }
                });
                return;
            }
            return;
        }
        SonicView sonicView2 = this.mSonicViewMap.get(view);
        if (sonicView2 == null) {
            return;
        }
        sonicView2.setPaintListener(null);
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public void addExtraSurfaceToBlit(View relatedView, Surface surface, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(relatedView, "relatedView");
        Intrinsics.checkNotNullParameter(surface, "surface");
        SonicView sonicView = this.mSonicViewMap.get(relatedView);
        if (sonicView == null) {
            BdpLogger.e("SonicCanvasRenderer", "Invalid view for addExtraSurfaceToBlit");
        } else {
            sonicView.setOnFrameSurface(surface);
            sonicView.setCastScreenPreferredFramePerSecond(i3);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer
    public View addViewWithSurfaceHolder(SurfaceHolder holder, int i, int i2, float f, final Canvas.AddViewResultListener listener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SonicView.Companion.getClass();
        final SonicView sonicView = new SonicView(null, new C1792080wct(holder), false);
        View view = new View(BdpBaseApp.getApplication());
        this.mSonicViewMap.put(view, sonicView);
        if (this.mIsReady) {
            getMJsRuntimeManager().postOnJsc("createSonicViewCanvas 1", new ALambdaS258S0300000_35(this, sonicView, listener, 17));
            return view;
        }
        init(new AbsCanvasRenderer.OnInitListener() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCanvasRenderer.addViewWithSurfaceHolder.2
            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
            public void onSuccess() {
                SonicCanvasRenderer.this.getMJsRuntimeManager().postOnJsc("createSonicViewCanvas 2", new ALambdaS258S0300000_35(SonicCanvasRenderer.this, sonicView, listener, 18));
            }

            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
            public void onFail(Exception reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                listener.onFailed(reason);
            }
        });
        return view;
    }
}
