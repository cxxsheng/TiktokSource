package com.ss.bytertc.canvas;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes8.dex */
public class RTCRenderSurfaceTextureListener implements TextureView.SurfaceTextureListener {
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
            RTCRenderSurfaceHelper.nativeSurfaceDestroyed(this.nativeSurfaceHelperHandle);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(SurfaceTexture surfaceTexture, long j) {
        SurfaceTexture surfaceTexture2 = this.textureView.getSurfaceTexture();
        if (surfaceTexture2 != null && surfaceTexture2 == surfaceTexture) {
            RTCRenderSurfaceHelper.nativeSurfaceCreated(j, new Surface(surfaceTexture2));
            onSurfaceTextureSizeChanged(surfaceTexture2, this.textureView.getWidth(), this.textureView.getHeight());
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        long j = this.nativeSurfaceHelperHandle;
        if (j != 0) {
            RTCRenderSurfaceHelper.nativeSurfaceChanged(j, 0, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.nativeSurfaceHelperHandle != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceTextureAvailable key:");
            sb.append(this.key);
            RXLogging.i("RTCSurfaceTextureListener", StringBuilderCache.release(sb));
            RTCRenderSurfaceHelper.nativeSurfaceCreated(this.nativeSurfaceHelperHandle, new Surface(surfaceTexture));
            onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }
    }

    public RTCRenderSurfaceTextureListener(TextureView textureView, final long j, String str, boolean z) {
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
            QmiHandler.setName2(transmitHandler, "RTCRenderSurfaceTextureListener_<init>");
            transmitHandler.post(new Runnable() { // from class: X.0Os2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$0(surfaceTexture, j);
                }
            });
        }
    }
}
