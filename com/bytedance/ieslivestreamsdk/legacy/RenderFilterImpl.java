package com.bytedance.ieslivestreamsdk.legacy;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.opengl.RenderVideoSink;

/* loaded from: classes8.dex */
public final class RenderFilterImpl implements IRenderFilter {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final IRenderFilter getRenderFilter() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getRenderFilter();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean isSingleInputMode() {
        IRenderFilter renderFilter;
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return false;
        }
        return renderFilter.isSingleInputMode();
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public int getStatus() {
        IRenderFilter renderFilter;
        LiveStreamPrinter.INSTANCE.println("RenderFilterImpl.getStatus: 无参数");
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return -1;
        }
        return renderFilter.getStatus();
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public IVideoEffectProcessor getVideoEffectManager() {
        IRenderFilter renderFilter;
        LiveStreamPrinter.INSTANCE.println("RenderFilterImpl.getVideoEffectManager: 无参数");
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return null;
        }
        return renderFilter.getVideoEffectManager();
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean isEnable() {
        IRenderFilter renderFilter;
        LiveStreamPrinter.INSTANCE.println("RenderFilterImpl.isEnable: 无参数");
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return false;
        }
        return renderFilter.isEnable();
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void release() {
        IRenderFilter renderFilter;
        LiveStreamPrinter.INSTANCE.println("RenderFilterImpl.release: 无参数");
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean addFrameCallBack(IRenderFilter.FrameCallBack frameCallBack) {
        IRenderFilter renderFilter;
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return false;
        }
        return renderFilter.addFrameCallBack(frameCallBack);
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean pushVideoFrameInSingleInputMode(VideoFrame videoFrame) {
        IRenderFilter renderFilter;
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return false;
        }
        return renderFilter.pushVideoFrameInSingleInputMode(videoFrame);
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean removeFrameCallBack(IRenderFilter.FrameCallBack frameCallBack) {
        IRenderFilter renderFilter;
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return false;
        }
        return renderFilter.removeFrameCallBack(frameCallBack);
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void setSingleInputMode(boolean z) {
        IRenderFilter renderFilter;
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.setSingleInputMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void init(IRenderFilter.RenderFilterConfig renderFilterConfig) {
        IRenderFilter renderFilter;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderFilterImpl.init: config = ");
        sb.append(renderFilterConfig);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.init(renderFilterConfig);
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void requireNewLayoutUpdate(IRenderFilter.RequireLayoutUpdate requireLayoutUpdate) {
        IRenderFilter renderFilter;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderFilterImpl.requireNewLayoutUpdate: update = ");
        sb.append(requireLayoutUpdate);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.requireNewLayoutUpdate(requireLayoutUpdate);
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void setEnable(boolean z) {
        IRenderFilter renderFilter;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderFilterImpl.setEnable: enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.setEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void setIProcessorForRenderFilter(IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter) {
        IRenderFilter renderFilter;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderFilterImpl.setIProcessorForRenderFilter: processor = ");
        sb.append(iProcessorForRenderFilter);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.setIProcessorForRenderFilter(iProcessorForRenderFilter);
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void unRegisterVideoFrameRender(String str) {
        IRenderFilter renderFilter;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderFilterImpl.unRegisterVideoFrameRender: id = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.unRegisterVideoFrameRender(str);
        }
    }

    public RenderFilterImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
        getRenderFilter();
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void setMixOutput(int i, int i2) {
        IRenderFilter renderFilter;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderFilterImpl.setMixOutput: width = ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (renderFilter = getRenderFilter()) != null) {
            renderFilter.setMixOutput(i, i2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public int registerVideoFrameRender(String str, RenderVideoSink renderVideoSink, RectF rectF) {
        IRenderFilter renderFilter;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderFilterImpl.registerVideoFrameRender: id = ");
        sb.append(str);
        sb.append(", renderer = ");
        sb.append(renderVideoSink);
        sb.append(", rect = ");
        sb.append(rectF);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (renderFilter = getRenderFilter()) == null) {
            return -1;
        }
        return renderFilter.registerVideoFrameRender(str, renderVideoSink, rectF);
    }
}
