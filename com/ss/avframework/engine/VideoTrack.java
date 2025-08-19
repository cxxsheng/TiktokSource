package com.ss.avframework.engine;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public class VideoTrack extends MediaTrack {
    public VideoProcessor mVideoProcessor;

    private native int nativeCreateAssistTrack(VideoMixer.VideoMixerDescription videoMixerDescription);

    private native void nativeOnAssistFrame(int i, VideoFrame videoFrame);

    private native void nativeRemoveAssistTrack(int i);

    private native void nativeSetBindVideoSourceStable(boolean z);

    private native void nativeSetEnableDetect(boolean z);

    private native void nativeSetEnablePreMix(boolean z);

    private native void nativeSetPreMixOutputSize(int i, int i2);

    private native void nativeSetPreMixParams(TEBundle tEBundle);

    private native void nativeUpdateAssistTrackDescription(int i, VideoMixer.VideoMixerDescription videoMixerDescription);

    public native double nativeGetStaticsInfoWithKey(String str);

    public native void nativeSetVideoProcessor(VideoProcessor videoProcessor);

    @Override // com.ss.avframework.engine.MediaTrack
    public synchronized void release() {
        super.release();
        VideoProcessor videoProcessor = this.mVideoProcessor;
        if (videoProcessor != null) {
            videoProcessor.release();
        }
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public void addVideoSink(VideoSink videoSink) {
        super.addVideoSink(videoSink);
    }

    public void removeAssistTrack(int i) {
        nativeRemoveAssistTrack(i);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public void removeVideoSink(VideoSink videoSink) {
        super.removeVideoSink(videoSink);
    }

    public void setBindVideoSourceStable(boolean z) {
        nativeSetBindVideoSourceStable(z);
    }

    public void setEnableDetect(boolean z) {
        nativeSetEnableDetect(z);
    }

    public void setEnablePreMix(boolean z) {
        nativeSetEnablePreMix(z);
    }

    public void setPreMixOpt(TEBundle tEBundle) {
        nativeSetPreMixParams(tEBundle);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public boolean containVideoSink(VideoSink videoSink) {
        return super.containVideoSink(videoSink);
    }

    public int createAssistTrack(VideoMixer.VideoMixerDescription videoMixerDescription) {
        return nativeCreateAssistTrack(videoMixerDescription);
    }

    public double getStaticsInfoWithKey(String str) {
        return nativeGetStaticsInfoWithKey(str);
    }

    public void setVideoProcessor(VideoProcessor videoProcessor) {
        this.mVideoProcessor = videoProcessor;
        nativeSetVideoProcessor(videoProcessor);
    }

    public VideoTrack(long j, MediaSource mediaSource) {
        super(j, mediaSource);
    }

    public void onAssistFrame(int i, VideoFrame videoFrame) {
        nativeOnAssistFrame(i, videoFrame);
    }

    public void setPreMixOutputSize(int i, int i2) {
        nativeSetPreMixOutputSize(i, i2);
    }

    public void updateAssistTrackDescription(int i, VideoMixer.VideoMixerDescription videoMixerDescription) {
        nativeUpdateAssistTrackDescription(i, videoMixerDescription);
    }
}
