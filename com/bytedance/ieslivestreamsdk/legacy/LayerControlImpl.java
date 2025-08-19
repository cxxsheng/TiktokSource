package com.bytedance.ieslivestreamsdk.legacy;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.ILayerControlExt;
import com.ss.avframework.livestreamv2.core.LayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;

/* loaded from: classes8.dex */
public final class LayerControlImpl implements ILayerControlExt {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final ILayerControlExt getLayerControl() {
        ILayerControl layerControl;
        LiveCore liveCore = this.liveCore;
        ILayerControl iLayerControl = null;
        if (liveCore != null) {
            layerControl = liveCore.getLayerControl();
        } else {
            layerControl = null;
        }
        if (layerControl instanceof ILayerControlExt) {
            iLayerControl = layerControl;
        }
        return (ILayerControlExt) iLayerControl;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public int getCanvasHeight() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.getCanvasHeight()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return -1;
        }
        return layerControl.getCanvasHeight();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public int getCanvasWidth() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.getCanvasWidth()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return -1;
        }
        return layerControl.getCanvasWidth();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer[] getLayers() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.getLayers()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return null;
        }
        return layerControl.getLayers();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public float getRealRenderFps() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.getRealRenderFps()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return 0.0f;
        }
        return layerControl.getRealRenderFps();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public RenderVideoSink getRenderView() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.getRenderView()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return null;
        }
        return layerControl.getRenderView();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public VideoMixer getVideoMixer() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.getVideoMixer()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return null;
        }
        return layerControl.getVideoMixer();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public boolean isFitMode() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.isFitMode()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return false;
        }
        return layerControl.isFitMode();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public int layerSize() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.layerSize()");
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return -1;
        }
        return layerControl.layerSize();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void pause() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.pause()");
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.pause();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void reportLayerControlLayersInfo() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.reportLayerControlLayersInfo()");
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.reportLayerControlLayersInfo();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void resume() {
        ILayerControlExt layerControl;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.resume()");
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.resume();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer getLocalOriginLayer() {
        ILayerControl.ILayer localOriginLayer;
        LiveStreamPrinter.INSTANCE.println("LayerControlImpl.getLocalOriginLayer()");
        ILayerControlExt layerControl = getLayerControl();
        ILayerControl.ILayer iLayer = null;
        if (layerControl != null) {
            localOriginLayer = layerControl.getLocalOriginLayer();
        } else {
            localOriginLayer = null;
        }
        if (localOriginLayer instanceof ILayerControlExt.ILayerExt) {
            iLayer = localOriginLayer;
        }
        return new LayerImpl((ILayerControlExt.ILayerExt) iLayer, this.useLiveCore);
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer getLayer(String str) {
        ILayerControl.ILayer layer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.getLayer(name=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        ILayerControlExt layerControl = getLayerControl();
        ILayerControl.ILayer iLayer = null;
        if (layerControl != null) {
            layer = layerControl.getLayer(str);
        } else {
            layer = null;
        }
        if (layer instanceof ILayerControlExt.ILayerExt) {
            iLayer = layer;
        }
        return new LayerImpl((ILayerControlExt.ILayerExt) iLayer, this.useLiveCore);
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public boolean isMirror(boolean z) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.isMirror(isHorizontal=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (layerControl = getLayerControl()) == null) {
            return false;
        }
        return layerControl.isMirror(z);
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setBgBitmap(Bitmap bitmap) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setBgBitmap(bitmap=");
        sb.append(bitmap);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setBgBitmap(bitmap);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setEventListener(LayerControl.LayerEventListener layerEventListener) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setEventListener(listener=");
        sb.append(layerEventListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setEventListener(layerEventListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void setFitMode(boolean z) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setFitMode(b=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setFitMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void setLocalOrigin(String str) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setLocalOrigin(name=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setLocalOrigin(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setOriginTriggering(String str) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setOriginTriggering(name=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setOriginTriggering(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setPreViewFps(int i) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setPreViewFps(fps=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setPreViewFps(i);
        }
    }

    public LayerControlImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setCropAndDisplayRect(cropRect=");
        sb.append(rectF);
        sb.append(", displayRect=");
        sb.append(rectF2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setCropAndDisplayRect(rectF, rectF2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void setMirror(boolean z, boolean z2) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setMirror(mirror=");
        sb.append(z);
        sb.append(", isHorizontal=");
        sb.append(z2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setMirror(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setTargetFixedMaxSize(int i, int i2) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.setTargetFixedMaxSize(width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.setTargetFixedMaxSize(i, i2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer createLayer(String str, VideoMixer.VideoMixerDescription videoMixerDescription, int i, int i2) {
        ILayerControl.ILayer iLayerCreateLayer;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.createLayer(name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(videoMixerDescription);
        sb.append(", w=");
        sb.append(i);
        sb.append(", h=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        ILayerControlExt layerControl = getLayerControl();
        ILayerControl.ILayer iLayer = null;
        if (layerControl != null) {
            iLayerCreateLayer = layerControl.createLayer(str, videoMixerDescription, i, i2);
        } else {
            iLayerCreateLayer = null;
        }
        if (iLayerCreateLayer instanceof ILayerControlExt.ILayerExt) {
            iLayer = iLayerCreateLayer;
        }
        return new LayerImpl((ILayerControlExt.ILayerExt) iLayer, this.useLiveCore);
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public ILayerControlExt.ILayerExt createLayerExt(String str, VideoMixer.VideoMixerDescription videoMixerDescription, int i, int i2, int i3) {
        ILayerControlExt layerControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerControlImpl.createLayerExt(name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(videoMixerDescription);
        sb.append(", w=");
        sb.append(i);
        sb.append(", h=");
        sb.append(i2);
        sb.append(", type=");
        sb.append(i3);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (layerControl = getLayerControl()) != null) {
            layerControl.createLayerExt(str, videoMixerDescription, i, i2, i3);
            return null;
        }
        return null;
    }
}
