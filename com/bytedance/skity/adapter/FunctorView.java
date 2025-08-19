package com.bytedance.skity.adapter;

import X.C0XB0;
import X.C0XB1;
import X.C0XNL;
import X.C635902Ti;
import X.InterfaceC1280150jJC;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.skity.Assets;
import com.bytedance.skity.adapter.FunctorView;
import com.bytedance.skity.gc.NativeObjectCollector;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Picture;
import com.bytedance.skity.graphics.PictureRecorder;
import defpackage.v2;
import java.lang.reflect.Method;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class FunctorView extends View implements InterfaceC1280150jJC, ICanvasAdapter {
    public static final C0XB1 Companion = new Object() { // from class: X.0XB1
    };
    public static Method sGetDrawFnFunctionTable;
    public static Method sGetViewRootImpl;
    public static long sNativeFunctionTable;
    public static Method sRequestInvokeFunctor;
    public final int bufferCount;
    public final C635902Ti mAccess;
    public int mFunctor;
    public long mInstance;
    public volatile boolean mIsRecycled;
    public boolean mLegacyMode;
    public final C0XB0 mMemoryListener;
    public PictureRecorder mRecorder;
    public Canvas mRecordingCanvas;
    public RenderMode mRenderMode;
    public final SwapChainMode swapChainMode;

    private final native int nativeCreateFunctor(long j, long j2);

    private final native long nativeCreateInstance(int i, int i2, int i3, long j);

    private final native long nativeCreateInstanceLegacy(int i, int i2);

    private final native void nativeDiscardPendingBuffers(long j);

    private final native void nativeEnqueuePicture(long j, long j2);

    private final native long nativeGetFunctorPtr(long j);

    private final native void nativeOnSizeChanged(long j, int i, int i2);

    @JvmStatic
    public static final native int nativeQueryRenderMode(long j);

    private final native void nativeRecycle(long j);

    private final native void nativeReleaseFunctor(long j, int i);

    private final native void nativeReleaseInstanceResource(long j);

    public boolean com_bytedance_skity_adapter_FunctorView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_skity_adapter_FunctorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void destroy() {
        markInvalid();
    }

    public final int getBufferCount() {
        return this.bufferCount;
    }

    public final RenderMode getMRenderMode() {
        return this.mRenderMode;
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.mInstance;
    }

    public final SwapChainMode getSwapChainMode() {
        return this.swapChainMode;
    }

    public final void trimMemory$graphics_release() {
        requestInvokeFunctor();
    }

    public final void discardPendingBuffers() {
        nativeDiscardPendingBuffers(getNativePtr());
    }

    @Override // com.bytedance.skity.adapter.ICanvasAdapter
    public Canvas lockCanvas() {
        if (this.mIsRecycled) {
            return null;
        }
        Canvas canvasBeginRecording = this.mRecorder.beginRecording();
        this.mRecordingCanvas = canvasBeginRecording;
        return canvasBeginRecording;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        if (context != null) {
            context.registerComponentCallbacks(this.mMemoryListener);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Context context = getContext();
        if (context != null) {
            context.unregisterComponentCallbacks(this.mMemoryListener);
        }
    }

    @Override // com.bytedance.skity.adapter.ICanvasAdapter
    public void recycle() {
        this.mIsRecycled = true;
        nativeRecycle(getNativePtr());
    }

    public void markInvalid() {
        this.mIsRecycled = true;
        requestInvokeFunctor();
        if (this.mLegacyMode) {
            nativeReleaseInstanceResource(getNativePtr());
        } else {
            nativeReleaseFunctor(sNativeFunctionTable, this.mFunctor);
            this.mFunctor = 0;
        }
    }

    private final void requestInvokeFunctor() {
        Method method;
        if (sRequestInvokeFunctor == null) {
            return;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 29) {
                if (i <= 23 && (method = sGetViewRootImpl) != null) {
                    Intrinsics.checkNotNull(method);
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[0]);
                    Method method2 = sRequestInvokeFunctor;
                    Intrinsics.checkNotNull(method2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{Long.valueOf(nativeGetFunctorPtr(getNativePtr()))});
                    return;
                }
                Method method3 = sRequestInvokeFunctor;
                Intrinsics.checkNotNull(method3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, null, new Object[]{Long.valueOf(nativeGetFunctorPtr(getNativePtr())), Boolean.TRUE});
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.skity.ada.FunctorView", "requestInvokeFunctor", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XB1] */
    static {
        Method declaredMethod;
        if (Build.VERSION.SDK_INT >= 29) {
            String str = "Failed to load DrawFunctor class!!";
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(WebView.getWebViewClassLoader(), "com.android.webview.chromium.DrawFunctor");
                try {
                    declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getDeclaredMethod("getDrawFnFunctionTable", new Class[0]);
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.skity.ada.FunctorView$Companion", "initFunctionTable", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getDeclaredMethod("nativeGetFunctionTable", new Class[0]);
                }
                sGetDrawFnFunctionTable = declaredMethod;
                if (declaredMethod != null) {
                    Intrinsics.checkNotNull(declaredMethod);
                    declaredMethod.setAccessible(true);
                    try {
                        Method method = sGetDrawFnFunctionTable;
                        Intrinsics.checkNotNull(method);
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
                        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Long");
                        sNativeFunctionTable = ((Long) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).longValue();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.skity.ada.FunctorView$Companion", "initFunctionTable", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e2.getMessage();
                        if (message == null) {
                            message = "Failed to invoke getDrawFnFunctionTable!!";
                        }
                        throw new DrawFunctorException(message);
                    }
                } else {
                    throw new DrawFunctorException("Failed to load DrawFunctor class!!");
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.skity.ada.FunctorView$Companion", "initFunctionTable", "java/lang/Exception", ProfileManager.VERSION);
                sGetDrawFnFunctionTable = null;
                String message2 = e3.getMessage();
                if (message2 != null) {
                    str = message2;
                }
                throw new DrawFunctorException(str);
            }
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 29) {
                Method declaredMethod2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl").getDeclaredMethod("invokeFunctor", Long.TYPE, Boolean.TYPE);
                sRequestInvokeFunctor = declaredMethod2;
                Intrinsics.checkNotNull(declaredMethod2);
                declaredMethod2.setAccessible(true);
                if (i <= 23) {
                    Method declaredMethod3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View").getDeclaredMethod("getViewRootImpl", new Class[0]);
                    sGetViewRootImpl = declaredMethod3;
                    Intrinsics.checkNotNull(declaredMethod3);
                    declaredMethod3.setAccessible(true);
                }
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.skity.ada.FunctorView", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            String message3 = e4.getMessage();
            if (message3 == null) {
                message3 = "Failed to reflect FunctorView required Method !!";
            }
            throw new DrawFunctorException(message3);
        }
    }

    public final void setMRenderMode$graphics_release(RenderMode renderMode) {
        Intrinsics.checkNotNullParameter(renderMode, "<set-?>");
        this.mRenderMode = renderMode;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FunctorView(Context context) {
        this(context, null, 2, SwapChainMode.NoBlock);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.skity.adapter.ICanvasAdapter
    public void unLockAndPost(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.mIsRecycled || !Intrinsics.areEqual(canvas, this.mRecordingCanvas)) {
            return;
        }
        this.mRecordingCanvas = null;
        Picture pictureEndRecording = this.mRecorder.endRecording();
        if (pictureEndRecording != null) {
            nativeEnqueuePicture(getNativePtr(), pictureEndRecording.getNativePtr());
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(android.graphics.Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.mFunctor == 0 && getNativePtr() == 0) {
            return;
        }
        C635902Ti c635902Ti = this.mAccess;
        int i = this.mFunctor;
        long jNativeGetFunctorPtr = nativeGetFunctorPtr(getNativePtr());
        c635902Ti.getClass();
        if (canvas.isHardwareAccelerated() && C635902Ti.LIZLLL != null) {
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    if (i != 0) {
                        Method method = C635902Ti.LIZLLL;
                        Intrinsics.checkNotNull(method);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, c635902Ti.LIZ, new Object[]{canvas, Integer.valueOf(i)});
                        return;
                    }
                    return;
                }
                if (jNativeGetFunctorPtr != 0) {
                    Method method2 = C635902Ti.LIZLLL;
                    Intrinsics.checkNotNull(method2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, canvas, new Object[]{Long.valueOf(jNativeGetFunctorPtr)});
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.skity.ada.FunctorAccess", "drawFunctor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FunctorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2, SwapChainMode.NoBlock);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
    }

    public static boolean com_bytedance_skity_adapter_FunctorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FunctorView functorView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(functorView.com_bytedance_skity_adapter_FunctorView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, functorView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.skity.ada.FunctorView", "com_bytedance_skity_adapter_FunctorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0XB0] */
    public FunctorView(Context context, AttributeSet attributeSet, int i, SwapChainMode swapChainMode) {
        long jNativeCreateInstance;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(swapChainMode, "swapChainMode");
        this.bufferCount = i;
        this.swapChainMode = swapChainMode;
        RenderMode renderMode = RenderMode.OpenGLES;
        this.mRenderMode = renderMode;
        this.mRecorder = new PictureRecorder();
        this.mMemoryListener = new ComponentCallbacks2(this) { // from class: X.0XB0
            public final FunctorView a;

            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public final void onTrimMemory(int i2) {
                this.a.trimMemory$graphics_release();
            }

            {
                Intrinsics.checkNotNullParameter(this, "mFunctorView");
                this.a = this;
            }
        };
        setWillNotDraw(false);
        if (Build.VERSION.SDK_INT >= 29) {
            long j = sNativeFunctionTable;
            if (j != 0) {
                Companion.getClass();
                int iNativeQueryRenderMode = nativeQueryRenderMode(j);
                if (iNativeQueryRenderMode != -1) {
                    renderMode = iNativeQueryRenderMode != 0 ? RenderMode.Vulkan : renderMode;
                    this.mRenderMode = renderMode;
                    if (renderMode == RenderMode.Vulkan) {
                        Intrinsics.checkNotNull(context);
                        AssetManager assets = context.getAssets();
                        Assets assets2 = Assets.LIZ;
                        Intrinsics.checkNotNull(assets);
                        assets2.getClass();
                        if (Assets.LIZ(assets)) {
                            jNativeCreateInstance = nativeCreateInstance(iNativeQueryRenderMode, i, swapChainMode.getValue$graphics_release(), Assets.LIZIZ);
                        } else {
                            throw new DrawFunctorException("Failed init Skity Assets!!");
                        }
                    } else {
                        jNativeCreateInstance = nativeCreateInstance(iNativeQueryRenderMode, i, swapChainMode.getValue$graphics_release(), 0L);
                    }
                    this.mInstance = jNativeCreateInstance;
                    if (jNativeCreateInstance != 0) {
                        int iNativeCreateFunctor = nativeCreateFunctor(sNativeFunctionTable, jNativeCreateInstance);
                        this.mFunctor = iNativeCreateFunctor;
                        if (iNativeCreateFunctor == 0) {
                            throw new DrawFunctorException("Failed inject DrawFunctorStub in native !!");
                        }
                    } else {
                        throw new DrawFunctorException("Failed create native draw functor!!");
                    }
                } else {
                    throw new DrawFunctorException("Failed query native rendering mode !!");
                }
            } else {
                throw new DrawFunctorException("Failed query native draw functor entry point !!");
            }
        } else {
            this.mLegacyMode = true;
            this.mRenderMode = renderMode;
            this.mInstance = nativeCreateInstanceLegacy(i, swapChainMode.getValue$graphics_release());
        }
        this.mAccess = new C635902Ti();
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        nativeOnSizeChanged(getNativePtr(), getWidth(), getHeight());
    }
}
