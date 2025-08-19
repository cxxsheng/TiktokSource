package com.ss.avframework.livestreamv2.render;

import android.graphics.RectF;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.render.RenderFilter;
import com.ss.avframework.opengl.RenderVideoSink;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IRenderFilter {

    public interface FrameCallBack {
        void onFrameAfterEffect(VideoFrame videoFrame);
    }

    public static class RenderFilterConfig {
        public String effectPlatformConfig = "";
        public JSONObject effectABInfo = new JSONObject();
        public String effectABLicense = "live";
    }

    public interface RequireLayoutUpdate {
        long updateLayout(Map<String, RenderFilter.LayerRectDescription> map, int i);
    }

    boolean addFrameCallBack(FrameCallBack frameCallBack);

    int getStatus();

    IVideoEffectProcessor getVideoEffectManager();

    void init(RenderFilterConfig renderFilterConfig);

    boolean isEnable();

    boolean isSingleInputMode();

    boolean pushVideoFrameInSingleInputMode(VideoFrame videoFrame);

    int registerVideoFrameRender(String str, RenderVideoSink renderVideoSink, RectF rectF);

    void release();

    boolean removeFrameCallBack(FrameCallBack frameCallBack);

    void requireNewLayoutUpdate(RequireLayoutUpdate requireLayoutUpdate);

    void setEnable(boolean z);

    void setIProcessorForRenderFilter(IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter);

    void setMixOutput(int i, int i2);

    void setSingleInputMode(boolean z);

    void unRegisterVideoFrameRender(String str);
}
