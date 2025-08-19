package com.ss.bytertc.base.media;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class RTCSurfaceHelper {
    public Long mSurfaceHelperHandle;
    public ConcurrentHashMap<String, Object> mSurfaceCallbackMap = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Object> mViewMap = new ConcurrentHashMap<>();
    public final Object mSurfaceCallbackMapLock = new Object();

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    public static native void nativeNotifySurfaceSizeChanged(long j, String str, int i, int i2);

    public static native void nativeSetRenderTarget(long j, Surface surface, String str, boolean z);

    public static boolean checkIsOnMainThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return true;
        }
        return false;
    }

    public void destroy() {
        synchronized (this.mSurfaceCallbackMapLock) {
            Iterator<Object> it = this.mSurfaceCallbackMap.values().iterator();
            while (it.hasNext()) {
                unRegisterSurfaceCallback(it.next());
            }
            this.mSurfaceCallbackMap.clear();
            this.mViewMap.clear();
        }
    }

    private void unRegisterSurfaceCallback(Object obj) {
        if (obj instanceof RTCSurfaceTextureListener) {
            ((RTCSurfaceTextureListener) obj).resetCallback();
        } else {
            if (!(obj instanceof RTCSurfaceViewListener)) {
                return;
            }
            ((RTCSurfaceViewListener) obj).resetCallback();
        }
    }

    public RTCSurfaceHelper(long j) {
        this.mSurfaceHelperHandle = 0L;
        this.mSurfaceHelperHandle = Long.valueOf(j);
    }

    public void registerRenderTargetView(View view, String str) {
        synchronized (this.mSurfaceCallbackMapLock) {
            boolean z = false;
            if (this.mSurfaceCallbackMap.containsKey(str)) {
                unRegisterRenderTargetView(str, false);
            }
            if (!this.mViewMap.containsKey(str) || this.mViewMap.get(str) != view) {
                z = true;
            }
            Object objRegisterSurfaceCallback = registerSurfaceCallback(view, str, z);
            if (objRegisterSurfaceCallback != null) {
                this.mSurfaceCallbackMap.put(str, objRegisterSurfaceCallback);
            }
            this.mViewMap.put(str, view);
        }
    }

    public void unRegisterRenderTargetView(String str, boolean z) {
        synchronized (this.mSurfaceCallbackMapLock) {
            if (this.mSurfaceCallbackMap.containsKey(str)) {
                unRegisterSurfaceCallback(this.mSurfaceCallbackMap.get(str));
                this.mSurfaceCallbackMap.remove(str);
            }
            if (z && this.mViewMap.containsKey(str)) {
                this.mViewMap.remove(str);
            }
        }
    }

    private Object registerSurfaceCallback(Object obj, String str, boolean z) {
        if (obj instanceof SurfaceView) {
            SurfaceView surfaceView = (SurfaceView) obj;
            RTCSurfaceViewListener rTCSurfaceViewListener = new RTCSurfaceViewListener(surfaceView, this.mSurfaceHelperHandle.longValue(), str, z);
            android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceView.getHolder(), rTCSurfaceViewListener);
            return rTCSurfaceViewListener;
        }
        if (obj instanceof TextureView) {
            TextureView textureView = (TextureView) obj;
            RTCSurfaceTextureListener rTCSurfaceTextureListener = new RTCSurfaceTextureListener(textureView, this.mSurfaceHelperHandle.longValue(), str, z);
            textureView.setSurfaceTextureListener(rTCSurfaceTextureListener);
            return rTCSurfaceTextureListener;
        }
        return null;
    }
}
