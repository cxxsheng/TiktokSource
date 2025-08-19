package com.ss.bytertc.base.media;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes8.dex */
public class RTCSurfaceTextureListener implements TextureView.SurfaceTextureListener {
    public final String key;
    public long nativeSurfaceHelperHandle;
    public boolean needFristFrameRenderedCallback;
    public TextureView textureView;

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void resetCallback() {
        this.nativeSurfaceHelperHandle = 0L;
        TextureView textureView = this.textureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.needFristFrameRenderedCallback = false;
        if (this.nativeSurfaceHelperHandle != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceTextureDestroyed key:");
            sb.append(this.key);
            RXLogging.i("RTCSurfaceTextureListener", StringBuilderCache.release(sb));
            RTCSurfaceHelper.nativeSetRenderTarget(this.nativeSurfaceHelperHandle, null, this.key, false);
            return true;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        long j = this.nativeSurfaceHelperHandle;
        if (j != 0) {
            RTCSurfaceHelper.nativeNotifySurfaceSizeChanged(j, this.key, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.nativeSurfaceHelperHandle != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceTextureAvailable key:");
            sb.append(this.key);
            RXLogging.i("RTCSurfaceTextureListener", StringBuilderCache.release(sb));
            RTCSurfaceHelper.nativeSetRenderTarget(this.nativeSurfaceHelperHandle, new Surface(surfaceTexture), this.key, this.needFristFrameRenderedCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(SurfaceTexture surfaceTexture, long j, String str, boolean z) {
        SurfaceTexture surfaceTexture2 = this.textureView.getSurfaceTexture();
        if (surfaceTexture2 != null && surfaceTexture2 == surfaceTexture) {
            RTCSurfaceHelper.nativeSetRenderTarget(j, new Surface(surfaceTexture2), str, z);
        }
    }

    public RTCSurfaceTextureListener(TextureView textureView, final long j, final String str, final boolean z) {
        final SurfaceTexture surfaceTexture;
        this.textureView = textureView;
        this.key = str;
        if (textureView != null) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        this.nativeSurfaceHelperHandle = j;
        this.needFristFrameRenderedCallback = z;
        if (surfaceTexture != null && j != 0) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RTCSurfaceTextureListener_<init>");
            transmitHandler.post(new Runnable() { // from class: X.0Os0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$0(surfaceTexture, j, str, z);
                }
            });
        }
    }
}
