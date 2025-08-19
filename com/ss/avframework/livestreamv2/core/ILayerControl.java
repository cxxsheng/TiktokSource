package com.ss.avframework.livestreamv2.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import com.ss.avframework.livestreamv2.core.LayerControl;
import com.ss.avframework.mixer.VideoMixer;

/* loaded from: classes8.dex */
public interface ILayerControl {

    public interface ILayer {
        void dispose();

        int getHeight();

        VideoMixer.VideoMixerDescription getLayerDescription();

        float getRealRatePerSeconds();

        int getWidth();

        boolean isEnable();

        Canvas lockCanvas();

        String name();

        void pause();

        void resume();

        void setAnimationMode(int i, long j, RectF rectF);

        void setEnable(boolean z);

        void setVisibility(int i);

        void unlockCanvasAndPost(Canvas canvas, long j);

        void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription);
    }

    ILayer createLayer(String str, VideoMixer.VideoMixerDescription videoMixerDescription, int i, int i2);

    int getCanvasHeight();

    int getCanvasWidth();

    ILayer getLayer(String str);

    ILayer[] getLayers();

    ILayer getLocalOriginLayer();

    float getRealRenderFps();

    int layerSize();

    void reportLayerControlLayersInfo();

    void setBgBitmap(Bitmap bitmap);

    void setCropAndDisplayRect(RectF rectF, RectF rectF2);

    void setEventListener(LayerControl.LayerEventListener layerEventListener);

    void setOriginTriggering(String str);

    void setPreViewFps(int i);

    void setTargetFixedMaxSize(int i, int i2);
}
