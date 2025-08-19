package com.ss.avframework.livestreamv2.filter;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class VideoFrameDispatcher {
    public LiveStreamBuilder builder;
    public final Map<SinkType, VideoSink> map = new HashMap(2);

    public enum SinkType {
        TYPE_PREVIEW_RENDER_SINK,
        TYPE_INTERACT_RENDER_SINK
    }

    public Map<SinkType, VideoSink> getSinksMap() {
        return new HashMap(this.map);
    }

    public boolean isEnabled() {
        if (!this.builder.getPreviewRenderSinkSkipJni() && !this.builder.getInteractRenderSinkSkipJni()) {
            return false;
        }
        return true;
    }

    public void setBuilder(LiveStreamBuilder liveStreamBuilder) {
        this.builder = liveStreamBuilder;
    }

    public void removeVideoSink(SinkType sinkType) {
        this.map.remove(sinkType);
    }

    public void dispatchFrame(VideoFrame videoFrame) {
        if (videoFrame == null) {
            return;
        }
        if (this.builder.getPreviewRenderSinkSkipJni()) {
            dispatchFrame(SinkType.TYPE_PREVIEW_RENDER_SINK, videoFrame);
        }
        if (this.builder.getInteractRenderSinkSkipJni()) {
            dispatchFrame(SinkType.TYPE_INTERACT_RENDER_SINK, videoFrame);
        }
    }

    public void addVideoSink(SinkType sinkType, VideoSink videoSink) {
        this.map.put(sinkType, videoSink);
    }

    private void dispatchFrame(SinkType sinkType, VideoFrame videoFrame) {
        VideoSink videoSink = this.map.get(sinkType);
        if (videoSink == null) {
            return;
        }
        videoSink.onFrameOnJava(videoFrame);
    }
}
