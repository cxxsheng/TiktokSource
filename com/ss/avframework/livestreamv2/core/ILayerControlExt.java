package com.ss.avframework.livestreamv2.core;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;

/* loaded from: classes8.dex */
public interface ILayerControlExt extends ILayerControl {

    public interface ILayerExt extends ILayerControl.ILayer {
        int getMixerOutHeight();

        int getMixerOutWidth();

        void renderFrame(VideoFrame videoFrame);

        void renderFrame(VideoMixer.VideoMixerTexture videoMixerTexture);
    }

    ILayerExt createLayerExt(String str, VideoMixer.VideoMixerDescription videoMixerDescription, int i, int i2, int i3);

    RenderVideoSink getRenderView();

    VideoMixer getVideoMixer();

    boolean isFitMode();

    boolean isMirror(boolean z);

    void pause();

    void resume();

    void setFitMode(boolean z);

    void setLocalOrigin(String str);

    void setMirror(boolean z, boolean z2);
}
