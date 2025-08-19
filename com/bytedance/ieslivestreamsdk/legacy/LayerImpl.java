package com.bytedance.ieslivestreamsdk.legacy;

import android.graphics.Canvas;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.core.ILayerControlExt;
import com.ss.avframework.mixer.VideoMixer;

/* loaded from: classes8.dex */
public final class LayerImpl implements ILayerControlExt.ILayerExt {
    public final ILayerControlExt.ILayerExt layer;
    public final boolean useLiveCore;

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void dispose() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.dispose: 无参数");
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.dispose();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public int getHeight() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.getHeight: 无参数");
        if (!this.useLiveCore || (iLayerExt = this.layer) == null) {
            return 0;
        }
        return iLayerExt.getHeight();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
    public int getMixerOutHeight() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.getMixerOutHeight: 无参数");
        if (!this.useLiveCore || (iLayerExt = this.layer) == null) {
            return -1;
        }
        return iLayerExt.getMixerOutHeight();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
    public int getMixerOutWidth() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.getMixerOutWidth: 无参数");
        if (!this.useLiveCore || (iLayerExt = this.layer) == null) {
            return -1;
        }
        return iLayerExt.getMixerOutWidth();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public float getRealRatePerSeconds() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.getRealRatePerSeconds: 无参数");
        if (!this.useLiveCore || (iLayerExt = this.layer) == null) {
            return 0.0f;
        }
        return iLayerExt.getRealRatePerSeconds();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public int getWidth() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.getWidth: 无参数");
        if (!this.useLiveCore || (iLayerExt = this.layer) == null) {
            return 0;
        }
        return iLayerExt.getWidth();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public boolean isEnable() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.isEnable: 无参数");
        if (!this.useLiveCore || (iLayerExt = this.layer) == null) {
            return false;
        }
        return iLayerExt.isEnable();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public String name() {
        ILayerControlExt.ILayerExt iLayerExt;
        String strName;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.name: 无参数");
        if (!this.useLiveCore || (iLayerExt = this.layer) == null || (strName = iLayerExt.name()) == null) {
            return "";
        }
        return strName;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void pause() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.pause: 无参数");
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.pause();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void resume() {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.resume: 无参数");
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.resume();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public VideoMixer.VideoMixerDescription getLayerDescription() {
        VideoMixer.VideoMixerDescription layerDescription;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.getLayerDescription: 无参数");
        if (this.useLiveCore) {
            ILayerControlExt.ILayerExt iLayerExt = this.layer;
            if (iLayerExt != null && (layerDescription = iLayerExt.getLayerDescription()) != null) {
                return layerDescription;
            }
            return new VideoMixer.VideoMixerDescription();
        }
        return new VideoMixer.VideoMixerDescription();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public Canvas lockCanvas() {
        Canvas canvasLockCanvas;
        LiveStreamPrinter.INSTANCE.println("LayerImpl.lockCanvas: 无参数");
        if (this.useLiveCore) {
            ILayerControlExt.ILayerExt iLayerExt = this.layer;
            if (iLayerExt != null && (canvasLockCanvas = iLayerExt.lockCanvas()) != null) {
                return canvasLockCanvas;
            }
            return new Canvas();
        }
        return new Canvas();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
    public void renderFrame(VideoFrame videoFrame) {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerImpl.renderFrame: frame = ");
        sb.append(videoFrame);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.renderFrame(videoFrame);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setEnable(boolean z) {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerImpl.setEnable: b = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.setEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setVisibility(int i) {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerImpl.setVisibility: visibility = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.setVisibility(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerImpl.updateDescription: description = ");
        sb.append(videoMixerDescription);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.updateDescription(videoMixerDescription);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
    public void renderFrame(VideoMixer.VideoMixerTexture videoMixerTexture) {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerImpl.renderFrame: texture = ");
        sb.append(videoMixerTexture);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.renderFrame(videoMixerTexture);
        }
    }

    public LayerImpl(ILayerControlExt.ILayerExt iLayerExt, boolean z) {
        this.layer = iLayerExt;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void unlockCanvasAndPost(Canvas canvas, long j) {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerImpl.unlockCanvasAndPost: canvas = ");
        sb.append(canvas);
        sb.append(", timestampNs = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.unlockCanvasAndPost(canvas, j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setAnimationMode(int i, long j, RectF rectF) {
        ILayerControlExt.ILayerExt iLayerExt;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerImpl.setAnimationMode: animationType = ");
        sb.append(i);
        sb.append(", durationTimeMs = ");
        sb.append(j);
        sb.append(", targetRect = ");
        sb.append(rectF);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iLayerExt = this.layer) != null) {
            iLayerExt.setAnimationMode(i, j, rectF);
        }
    }
}
