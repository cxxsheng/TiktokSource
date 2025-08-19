package com.bytedance.ieslivestreamsdk.legacy;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Handler;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RenderVideoSinkImpl extends RenderVideoSink implements ILayerControl.ILayer {
    public RenderVideoSink renderVideoSink;
    public boolean useLiveCore;

    public RenderVideoSinkImpl() {
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void OnDiscardedFrame() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.OnDiscardedFrame");
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void dispose() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.dispose: no parameters");
        if (this.useLiveCore) {
            Object obj = this.renderVideoSink;
            if (!(obj instanceof ILayerControl.ILayer)) {
                obj = null;
            }
            ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
            if (iLayer != null) {
                iLayer.dispose();
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public int getHeight() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.getHeight: no parameters");
        if (!this.useLiveCore) {
            return -1;
        }
        Object obj = this.renderVideoSink;
        if (!(obj instanceof ILayerControl.ILayer)) {
            obj = null;
        }
        ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
        if (iLayer == null) {
            return -1;
        }
        return iLayer.getHeight();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public VideoMixer.VideoMixerDescription getLayerDescription() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.getLayerDescription: no parameters");
        if (!this.useLiveCore) {
            return null;
        }
        Object obj = this.renderVideoSink;
        if (!(obj instanceof ILayerControl.ILayer)) {
            obj = null;
        }
        ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
        if (iLayer == null) {
            return null;
        }
        return iLayer.getLayerDescription();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public float getRealRatePerSeconds() {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.getRealRatePerSeconds: no parameters");
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return 0.0f;
        }
        return renderVideoSink.getRealRatePerSeconds();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public int getWidth() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.getWidth: no parameters");
        if (!this.useLiveCore) {
            return -1;
        }
        Object obj = this.renderVideoSink;
        if (!(obj instanceof ILayerControl.ILayer)) {
            obj = null;
        }
        ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
        if (iLayer == null) {
            return -1;
        }
        return iLayer.getWidth();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int getWindHeight() {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.getWindHeight: no parameters");
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return -1;
        }
        return renderVideoSink.getWindHeight();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int getWindWidth() {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.getWindWidth: no parameters");
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return -1;
        }
        return renderVideoSink.getWindWidth();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public boolean isEnable() {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.isEnable: no parameters");
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return false;
        }
        return renderVideoSink.isEnable();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public boolean isFitMode() {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.isFitMode: no parameters");
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return false;
        }
        return renderVideoSink.isFitMode();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public Canvas lockCanvas() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.lockCanvas: no parameters");
        if (!this.useLiveCore) {
            return null;
        }
        Object obj = this.renderVideoSink;
        if (!(obj instanceof ILayerControl.ILayer)) {
            obj = null;
        }
        ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
        if (iLayer == null) {
            return null;
        }
        return iLayer.lockCanvas();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public String name() {
        RenderVideoSink renderVideoSink;
        String strName;
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.name: no parameters");
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null || (strName = renderVideoSink.name()) == null) {
            return "";
        }
        return strName;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void pause() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.pause: no parameters");
        if (this.useLiveCore) {
            Object obj = this.renderVideoSink;
            if (!(obj instanceof ILayerControl.ILayer)) {
                obj = null;
            }
            ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
            if (iLayer != null) {
                iLayer.pause();
            }
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.release: no parameters");
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void resume() {
        LiveStreamPrinter.INSTANCE.println("RenderVideoSinkImpl.resume: no parameters");
        if (this.useLiveCore) {
            Object obj = this.renderVideoSink;
            if (!(obj instanceof ILayerControl.ILayer)) {
                obj = null;
            }
            ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
            if (iLayer != null) {
                iLayer.resume();
            }
        }
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.onFrame: frame = ");
        sb.append(videoFrame);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public boolean isMirror(boolean z) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.isMirror: isHorizontal = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return false;
        }
        return renderVideoSink.isMirror(z);
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void registerToRenderFilter(IRenderFilter iRenderFilter) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.registerToRenderFilter: renderFilter = ");
        sb.append(iRenderFilter);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.registerToRenderFilter(iRenderFilter);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setBitMap(Bitmap bitmap) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setBitMap: bitmap = ");
        sb.append(bitmap);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setBitMap(bitmap);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setCustomMode(boolean z) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setCustomMode: isFitMode = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setCustomMode(z);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setEnable(boolean z) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setEnable: enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setEnable(z);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setFitMode(boolean z) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setFitMode: b = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setFitMode(z);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setRenderInfoListener(RenderVideoSink.RenderInfoListener renderInfoListener) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setRenderInfoListener: listener = ");
        sb.append(renderInfoListener);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setRenderInfoListener(renderInfoListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setVisibility(int i) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setVisibility: visibility = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            Object obj = this.renderVideoSink;
            if (!(obj instanceof ILayerControl.ILayer)) {
                obj = null;
            }
            ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
            if (iLayer != null) {
                iLayer.setVisibility(i);
            }
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.updateDescription: description = ");
        sb.append(videoMixerDescription);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.updateDescription(videoMixerDescription);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setCropAndDisplayRect: cropRect = ");
        sb.append(rectF);
        sb.append(", displayRect = ");
        sb.append(rectF2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setCropAndDisplayRect(rectF, rectF2);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setMirror(boolean z, boolean z2) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setMirror: mirror = ");
        sb.append(z);
        sb.append(", isHorizontal = ");
        sb.append(z2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setMirror(z, z2);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setTargetFixedMaxSize(int i, int i2) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setTargetFixedMaxSize: width = ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.setTargetFixedMaxSize(i, i2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void unlockCanvasAndPost(Canvas canvas, long j) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.unlockCanvasAndPost: canvas = ");
        sb.append(canvas);
        sb.append(", timestampNs = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            Object obj = this.renderVideoSink;
            if (!(obj instanceof ILayerControl.ILayer)) {
                obj = null;
            }
            ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
            if (iLayer != null) {
                iLayer.unlockCanvasAndPost(canvas, j);
            }
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void onFrame(VideoFrame videoFrame, RectF rectF, RectF rectF2) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.onFrame: frame = ");
        sb.append(videoFrame);
        sb.append(", crop = ");
        sb.append(rectF);
        sb.append(", display = ");
        sb.append(rectF2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderVideoSink = this.renderVideoSink) != null) {
            renderVideoSink.onFrame(videoFrame, rectF, rectF2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setAnimationMode(int i, long j, RectF rectF) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.setAnimationMode: animationType = ");
        sb.append(i);
        sb.append(", durationTimeMs = ");
        sb.append(j);
        sb.append(", targetRect = ");
        sb.append(rectF);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            Object obj = this.renderVideoSink;
            if (!(obj instanceof ILayerControl.ILayer)) {
                obj = null;
            }
            ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
            if (iLayer != null) {
                iLayer.setAnimationMode(i, j, rectF);
            }
        }
    }

    public RenderVideoSinkImpl(String str, int i, int i2, LiveCore liveCore, boolean z) {
        RenderVideoSink renderVideoSinkCreateRenderVideoSink;
        this();
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.<init>: name = ");
        sb.append(str);
        sb.append(", width = ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        sb.append(", liveCore = ");
        sb.append(liveCore);
        sb.append(", useLiveCore = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (liveCore != null) {
            renderVideoSinkCreateRenderVideoSink = liveCore.createRenderVideoSink(str, i, i2);
        } else {
            renderVideoSinkCreateRenderVideoSink = null;
        }
        this.renderVideoSink = renderVideoSinkCreateRenderVideoSink;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.pushVideoFrame: buffer = ");
        sb.append(byteBuffer);
        sb.append(", width = ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        sb.append(", colorFormat = ");
        sb.append(i3);
        sb.append(", timestamp_us = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return -1;
        }
        return renderVideoSink.pushVideoFrame(byteBuffer, i, i2, i3, j);
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, Runnable runnable) {
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.pushVideoFrame: buffer = ");
        sb.append(byteBuffer);
        sb.append(", width = ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        sb.append(", colorFormat = ");
        sb.append(i3);
        sb.append(", timestamp_us = ");
        sb.append(j);
        sb.append(", releaseCallback = ");
        sb.append(runnable);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return -1;
        }
        return renderVideoSink.pushVideoFrame(byteBuffer, i, i2, i3, j, runnable);
    }

    public RenderVideoSinkImpl(String str, View view, Handler handler, boolean z, LiveCore liveCore, boolean z2) {
        RenderVideoSink renderVideoSinkCreateRenderVideoSink;
        this();
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.<init>: name = ");
        sb.append(str);
        sb.append(", view = ");
        sb.append(view);
        sb.append(", handler = ");
        sb.append(handler);
        sb.append(", enableFixedSize = ");
        sb.append(z);
        sb.append(", liveCore = ");
        sb.append(liveCore);
        sb.append(", useLiveCore = ");
        sb.append(z2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (liveCore != null) {
            renderVideoSinkCreateRenderVideoSink = liveCore.createRenderVideoSink(str, view, handler, z);
        } else {
            renderVideoSinkCreateRenderVideoSink = null;
        }
        this.renderVideoSink = renderVideoSinkCreateRenderVideoSink;
        this.useLiveCore = z2;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        String string;
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.pushVideoFrame: tex = ");
        sb.append(i);
        sb.append(", is_oes = ");
        sb.append(z);
        sb.append(", texWidth = ");
        sb.append(i2);
        sb.append(", texHeight = ");
        sb.append(i3);
        sb.append(", rotation = ");
        sb.append(i4);
        sb.append(", texMatrix = ");
        if (fArr != null) {
            string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", timestamp_us = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return -1;
        }
        return renderVideoSink.pushVideoFrame(i, z, i2, i3, i4, fArr, j);
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Runnable runnable) {
        String string;
        RenderVideoSink renderVideoSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderVideoSinkImpl.pushVideoFrame: tex = ");
        sb.append(i);
        sb.append(", is_oes = ");
        sb.append(z);
        sb.append(", texWidth = ");
        sb.append(i2);
        sb.append(", texHeight = ");
        sb.append(i3);
        sb.append(", rotation = ");
        sb.append(i4);
        sb.append(", texMatrix = ");
        if (fArr != null) {
            string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", timestamp_us = ");
        sb.append(j);
        sb.append(", releaseCallback = ");
        sb.append(runnable);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (renderVideoSink = this.renderVideoSink) == null) {
            return -1;
        }
        return renderVideoSink.pushVideoFrame(i, z, i2, i3, i4, fArr, j, runnable);
    }
}
