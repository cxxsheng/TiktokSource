package com.tt.miniapp.media.base;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class MediaEditParams {
    public List<AudioElement> audioList;
    public int bitRate;
    public int fps;
    public String outputPath;
    public Size outputSize;
    public List<StickerElement> stickerList;
    public List<String> transitionList;
    public List<VideoElement> videoList;

    public static class Transition {
    }

    public List<AudioElement> getAudioList() {
        return this.audioList;
    }

    public int getBitRate() {
        return this.bitRate;
    }

    public int getFps() {
        return this.fps;
    }

    public String getOutputPath() {
        return this.outputPath;
    }

    public Size getOutputSize() {
        return this.outputSize;
    }

    public List<StickerElement> getStickerList() {
        return this.stickerList;
    }

    public List<String> getTransitionList() {
        return this.transitionList;
    }

    public List<VideoElement> getVideoList() {
        return this.videoList;
    }

    public static class Builder {
        public int outBitRate;
        public int outFps;
        public String outputPath;
        public Size outputSize;
        public List<VideoElement> videos = new ArrayList();
        public List<AudioElement> audios = new ArrayList();
        public List<StickerElement> stickers = new ArrayList();
        public List<String> transitions = new ArrayList();

        public MediaEditParams build() {
            return new MediaEditParams(this);
        }

        public Builder outBitRate(int i) {
            this.outBitRate = i;
            return this;
        }

        public Builder outFps(int i) {
            this.outFps = i;
            return this;
        }

        public Builder outputPath(String str) {
            this.outputPath = str;
            return this;
        }

        public Builder outputSize(Size size) {
            this.outputSize = size;
            return this;
        }

        public Builder addAudioElement(AudioElement audioElement) {
            this.audios.add(audioElement);
            return this;
        }

        public Builder addStickerElement(StickerElement stickerElement) {
            this.stickers.add(stickerElement);
            return this;
        }

        public Builder addTransition(String str) {
            this.transitions.add(str);
            return this;
        }

        public Builder addVideoElement(VideoElement videoElement) {
            this.videos.add(videoElement);
            return this;
        }
    }

    public static class VideoElement {
        public int endTime;
        public String path;
        public float speed;
        public int startTime;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoElement{path='");
            sb.append(this.path);
            sb.append('\'');
            sb.append(", startTime=");
            sb.append(this.startTime);
            sb.append(", endTime=");
            sb.append(this.endTime);
            sb.append(", speed=");
            sb.append(this.speed);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public VideoElement(String str, int i, int i2, float f) {
            this.path = str;
            this.startTime = i;
            this.endTime = i2;
            this.speed = f;
        }
    }

    public static class AudioElement {
        public int endTime;
        public String path;
        public int seqInTime;
        public int seqOutTime;
        public int startTime;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioElement{path='");
            sb.append(this.path);
            sb.append('\'');
            sb.append(", startTime=");
            sb.append(this.startTime);
            sb.append(", endTime=");
            sb.append(this.endTime);
            sb.append(", seqInTime=");
            sb.append(this.seqInTime);
            sb.append(", seqOutTime=");
            sb.append(this.seqOutTime);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public AudioElement(String str, int i, int i2, int i3, int i4) {
            this.path = str;
            this.startTime = i;
            this.endTime = i2;
            this.seqInTime = i3;
            this.seqOutTime = i4;
        }
    }

    public MediaEditParams(Builder builder) {
        this.outputPath = builder.outputPath;
        this.outputSize = builder.outputSize;
        this.fps = builder.outFps;
        this.bitRate = builder.outBitRate;
        this.videoList = builder.videos;
        this.audioList = builder.audios;
        this.stickerList = builder.stickers;
        this.transitionList = builder.transitions;
    }

    public static class StickerElement {
        public float height;
        public String path;
        public float width;
        public float x;
        public float y;

        public StickerElement(String str, float f, float f2, float f3, float f4) {
            this.path = str;
            this.x = f;
            this.y = f2;
            this.width = f3;
            this.height = f4;
        }
    }
}
