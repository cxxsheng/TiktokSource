package com.bytedance.sysoptimizer.javahook;

import android.graphics.SurfaceTexture;
import android.view.SurfaceControl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxySurface {
    public ProxySurface() throws Throwable {
        AHook.callOrigin("android.view.Surface()V", this, new Object[0]);
        AHook.getCallback().e("ProxySurface", "ProxySurface() called", new Throwable());
    }

    public ProxySurface(SurfaceControl surfaceControl) throws Throwable {
        AHook.callOrigin("android.view.Surface(Landroid/view/SurfaceControl;)V", this, surfaceControl);
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxySurface() called with: from = [");
        sb.append(surfaceControl);
        sb.append("]");
        callback.e("ProxySurface", StringBuilderCache.release(sb), new Throwable());
    }

    public ProxySurface(SurfaceTexture surfaceTexture) throws Throwable {
        AHook.callOrigin("android.view.Surface(Landroid/graphics/SurfaceTexture;)V", this, surfaceTexture);
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxySurface() called with: surfaceTexture = [");
        sb.append(surfaceTexture);
        sb.append("]");
        callback.e("ProxySurface", StringBuilderCache.release(sb), new Throwable());
    }

    public ProxySurface(long j) throws Throwable {
        AHook.callOrigin("android.view.Surface(J)V", this, Long.valueOf(j));
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxySurface() called with: nativeObject = [");
        sb.append(Long.toHexString(j));
        sb.append("]");
        callback.e("ProxySurface", StringBuilderCache.release(sb), new Throwable());
    }
}
