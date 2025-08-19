package com.ss.avframework.opengl;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public abstract class RenderVideoSink extends VideoSink {

    public interface RenderInfoListener {
        void onInfo(int i, int i2, int i3);
    }

    public abstract float getRealRatePerSeconds();

    public abstract int getWindHeight();

    public abstract int getWindWidth();

    public abstract boolean isEnable();

    public abstract boolean isFitMode();

    public abstract boolean isMirror(boolean z);

    public abstract String name();

    public abstract void onFrame(VideoFrame videoFrame, RectF rectF, RectF rectF2);

    public abstract int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j);

    public abstract int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Runnable runnable);

    public abstract int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    public abstract int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, Runnable runnable);

    public abstract void registerToRenderFilter(IRenderFilter iRenderFilter);

    public abstract void setBitMap(Bitmap bitmap);

    public abstract void setCropAndDisplayRect(RectF rectF, RectF rectF2);

    public abstract void setCustomMode(boolean z);

    public abstract void setEnable(boolean z);

    public abstract void setFitMode(boolean z);

    public abstract void setMirror(boolean z, boolean z2);

    public abstract void setRenderInfoListener(RenderInfoListener renderInfoListener);

    public abstract void setTargetFixedMaxSize(int i, int i2);

    public abstract void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription);
}
