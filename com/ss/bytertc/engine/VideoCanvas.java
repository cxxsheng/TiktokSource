package com.ss.bytertc.engine;

import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.VideoRotation;

/* loaded from: classes8.dex */
public class VideoCanvas {
    public int backgroundColor;
    public int renderMode;
    public VideoRotation renderRotation;
    public Surface renderSurface;
    public View renderView;

    public VideoCanvas() {
        this.renderMode = 1;
        this.renderRotation = VideoRotation.VIDEO_ROTATION_0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCanvas{, textureView=");
        sb.append(this.renderView);
        sb.append(", surface=");
        sb.append(this.renderSurface);
        sb.append(", renderMode=");
        sb.append(this.renderMode);
        sb.append(", background_color=");
        sb.append(this.backgroundColor);
        sb.append(", renderRotation=");
        sb.append(this.renderRotation.value());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VideoCanvas(TextureView textureView, int i) {
        this.renderView = textureView;
        this.renderMode = i;
        this.renderRotation = VideoRotation.VIDEO_ROTATION_0;
    }

    public VideoCanvas(SurfaceView surfaceView, int i) {
        this.renderView = surfaceView;
        this.renderMode = i;
        this.renderRotation = VideoRotation.VIDEO_ROTATION_0;
    }

    public VideoCanvas(Surface surface, int i) {
        this.renderSurface = surface;
        this.renderMode = i;
        this.renderRotation = VideoRotation.VIDEO_ROTATION_0;
    }

    public VideoCanvas(TextureView textureView, int i, int i2) {
        this.renderView = textureView;
        this.renderMode = i;
        this.backgroundColor = i2;
        this.renderRotation = VideoRotation.VIDEO_ROTATION_0;
    }

    public VideoCanvas(SurfaceView surfaceView, int i, int i2) {
        this.renderView = surfaceView;
        this.renderMode = i;
        this.backgroundColor = i2;
        this.renderRotation = VideoRotation.VIDEO_ROTATION_0;
    }

    public VideoCanvas(Surface surface, int i, int i2) {
        this.renderSurface = surface;
        this.renderMode = i;
        this.backgroundColor = i2;
        this.renderRotation = VideoRotation.VIDEO_ROTATION_0;
    }
}
