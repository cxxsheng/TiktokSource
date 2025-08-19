package com.ss.bytertc.canvas;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes8.dex */
public class RTCRenderSurfaceHelper {
    public Long mSurfaceHelperHandle;
    public Object mSurfaceListener = null;

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    public static native void nativeSurfaceChanged(long j, int i, int i2, int i3);

    public static native void nativeSurfaceCreated(long j, Surface surface);

    public static native void nativeSurfaceDestroyed(long j);

    public static boolean checkIsOnMainThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return true;
        }
        return false;
    }

    public boolean unRegisterSurfaceCallback() {
        Object obj = this.mSurfaceListener;
        if (obj != null) {
            if (obj instanceof RTCRenderSurfaceTextureListener) {
                ((RTCRenderSurfaceTextureListener) obj).resetCallback();
                return true;
            }
            if (obj instanceof RTCRenderSurfaceViewListener) {
                ((RTCRenderSurfaceViewListener) obj).resetCallback();
                return true;
            }
            return false;
        }
        return false;
    }

    public RTCRenderSurfaceHelper(long j) {
        this.mSurfaceHelperHandle = 0L;
        this.mSurfaceHelperHandle = Long.valueOf(j);
    }

    public boolean registerSurfaceCallback(Object obj, String str) {
        if (obj instanceof SurfaceView) {
            SurfaceView surfaceView = (SurfaceView) obj;
            RTCRenderSurfaceViewListener rTCRenderSurfaceViewListener = new RTCRenderSurfaceViewListener(surfaceView, this.mSurfaceHelperHandle.longValue(), str, true);
            android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceView.getHolder(), rTCRenderSurfaceViewListener);
            this.mSurfaceListener = rTCRenderSurfaceViewListener;
            return true;
        }
        if (obj instanceof TextureView) {
            TextureView textureView = (TextureView) obj;
            RTCRenderSurfaceTextureListener rTCRenderSurfaceTextureListener = new RTCRenderSurfaceTextureListener(textureView, this.mSurfaceHelperHandle.longValue(), str, true);
            textureView.setSurfaceTextureListener(rTCRenderSurfaceTextureListener);
            this.mSurfaceListener = rTCRenderSurfaceTextureListener;
            return true;
        }
        this.mSurfaceListener = null;
        return false;
    }
}
