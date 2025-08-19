package com.tt.miniapp.video.view;

import android.graphics.SurfaceTexture;

/* loaded from: classes43.dex */
public interface IVideoViewCallback {
    void textureViewCreated(SurfaceTexture surfaceTexture);

    void textureViewDestroyed(SurfaceTexture surfaceTexture);

    void textureViewPreCreated(SurfaceTexture surfaceTexture);

    void textureViewPreDestroyed();

    void textureViewSizeChanged(SurfaceTexture surfaceTexture, int i, int i2);
}
