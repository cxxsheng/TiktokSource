package com.ss.avframework.engine;

import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.mixer.VideoMixer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class MediaEditorStream {
    public boolean isSharedNativeObj;
    public AudioMixer mAudioMixer;
    public AudioSink mAudioSink;
    public long mNativeObj;
    public final ArrayList<MediaTrack> mTracks = new ArrayList<>();
    public VideoMixer mVideoMixer;
    public VideoSink mVideoSink;

    private native void nativeAddTrack(long j, MediaTrack mediaTrack);

    private native long nativeGetAudioMixer(long j);

    private native long nativeGetVideoMixer(long j);

    private native void nativeRelease(long j);

    private native void nativeRemoveTrack(long j, MediaTrack mediaTrack);

    private native boolean nativeSetAudioMixerDescription(long j, String str, AudioMixer.AudioMixerDescription audioMixerDescription);

    private native void nativeSetOriginAudioTrack(long j, String str);

    private native void nativeSetOriginVideoTrack(long j, String str);

    private native boolean nativeSetVideoMixerDescription(long j, String str, VideoMixer.VideoMixerDescription videoMixerDescription);

    private native long nativeToAudioSink(long j);

    private native long nativeToVideoSink(long j);

    public AudioMixer getAudioMixer() {
        AudioMixer audioMixer = this.mAudioMixer;
        if (audioMixer == null) {
            AudioMixer audioMixer2 = new AudioMixer(nativeGetAudioMixer(this.mNativeObj));
            this.mAudioMixer = audioMixer2;
            return audioMixer2;
        }
        return audioMixer;
    }

    public synchronized AudioSink getAudioSink() {
        AudioSink nativeAudioSink;
        nativeAudioSink = this.mAudioSink;
        if (nativeAudioSink == null) {
            nativeAudioSink = new AudioSink.NativeAudioSink(nativeToAudioSink(this.mNativeObj));
            this.mAudioSink = nativeAudioSink;
        }
        return nativeAudioSink;
    }

    public VideoMixer getVideoMixer() {
        VideoMixer videoMixer = this.mVideoMixer;
        if (videoMixer == null) {
            VideoMixer videoMixer2 = new VideoMixer(nativeGetVideoMixer(this.mNativeObj));
            this.mVideoMixer = videoMixer2;
            return videoMixer2;
        }
        return videoMixer;
    }

    public synchronized VideoSink getVideoSink() {
        VideoSink nativeVideoSink;
        nativeVideoSink = this.mVideoSink;
        if (nativeVideoSink == null) {
            nativeVideoSink = new VideoSink.NativeVideoSink(nativeToVideoSink(this.mNativeObj));
            this.mVideoSink = nativeVideoSink;
        }
        return nativeVideoSink;
    }

    public synchronized void release() {
        if (this.mNativeObj == 0) {
            return;
        }
        Iterator<MediaTrack> it = this.mTracks.iterator();
        while (it.hasNext()) {
            MediaTrack next = it.next();
            nativeRemoveTrack(this.mNativeObj, next);
            next.release();
            it.remove();
        }
        VideoMixer videoMixer = this.mVideoMixer;
        if (videoMixer != null) {
            videoMixer.release();
            this.mVideoMixer = null;
        }
        AudioMixer audioMixer = this.mAudioMixer;
        if (audioMixer != null) {
            audioMixer.release();
            this.mAudioMixer = null;
        }
        if (!this.isSharedNativeObj) {
            nativeRelease(this.mNativeObj);
        }
        this.mNativeObj = 0L;
    }

    public boolean containTrack(MediaTrack mediaTrack) {
        return this.mTracks.contains(mediaTrack);
    }

    public void setOriginAudioTrack(String str) {
        nativeSetOriginAudioTrack(this.mNativeObj, str);
    }

    public void setOriginVideoTrack(String str) {
        nativeSetOriginVideoTrack(this.mNativeObj, str);
    }

    public MediaEditorStream(long j) {
        this.mNativeObj = j;
    }

    public void removeTrack(MediaTrack mediaTrack) {
        if (this.mTracks.remove(mediaTrack)) {
            nativeRemoveTrack(this.mNativeObj, mediaTrack);
        }
    }

    public void addTrack(MediaTrack mediaTrack) {
        if (!this.mTracks.contains(mediaTrack)) {
            nativeAddTrack(this.mNativeObj, mediaTrack);
            this.mTracks.add(mediaTrack);
        }
    }

    public boolean setAudioMixerDescription(String str, AudioMixer.AudioMixerDescription audioMixerDescription) {
        return nativeSetAudioMixerDescription(this.mNativeObj, str, audioMixerDescription);
    }

    public boolean setVideoMixerDescription(String str, VideoMixer.VideoMixerDescription videoMixerDescription) {
        return nativeSetVideoMixerDescription(this.mNativeObj, str, videoMixerDescription);
    }
}
