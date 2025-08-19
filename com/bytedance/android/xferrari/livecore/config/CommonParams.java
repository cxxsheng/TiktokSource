package com.bytedance.android.xferrari.livecore.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CommonParams {

    @SerializedName("rtc_audio_codec")
    public String audioCodec;

    @SerializedName("rtc_audio_profile")
    public String audioProfile;

    @SerializedName("rtc_base")
    public String base;

    @SerializedName("rtc_number_of_channels")
    public int channels;

    @SerializedName("rtc_fps")
    public int fps;

    @SerializedName("rtc_bitrate")
    public int rtcBitrate;

    @SerializedName("rtc_height")
    public int rtcHeight;

    @SerializedName("rtc_width")
    public int rtcWidth;

    @SerializedName("rtc_video_codec")
    public String videoCodec;

    @SerializedName("rtc_video_profile")
    public String videoProfile;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.rtcBitrate), Integer.valueOf(this.rtcWidth), Integer.valueOf(this.rtcHeight), Integer.valueOf(this.channels), this.audioCodec, this.audioProfile, this.videoCodec, this.videoProfile, Integer.valueOf(this.fps), this.base};
    }

    public final CommonParams copy(int i, int i2, int i3, int i4, String audioCodec, String audioProfile, String videoCodec, String videoProfile, int i5, String base) {
        Intrinsics.checkNotNullParameter(audioCodec, "audioCodec");
        Intrinsics.checkNotNullParameter(audioProfile, "audioProfile");
        Intrinsics.checkNotNullParameter(videoCodec, "videoCodec");
        Intrinsics.checkNotNullParameter(videoProfile, "videoProfile");
        Intrinsics.checkNotNullParameter(base, "base");
        return new CommonParams(i, i2, i3, i4, audioCodec, audioProfile, videoCodec, videoProfile, i5, base);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonParams) {
            return CheckNpe.checkEqual(((CommonParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAudioCodec() {
        return this.audioCodec;
    }

    public final String getAudioProfile() {
        return this.audioProfile;
    }

    public final String getBase() {
        return this.base;
    }

    public final int getChannels() {
        return this.channels;
    }

    public final int getFps() {
        return this.fps;
    }

    public final int getRtcBitrate() {
        return this.rtcBitrate;
    }

    public final int getRtcHeight() {
        return this.rtcHeight;
    }

    public final int getRtcWidth() {
        return this.rtcWidth;
    }

    public final String getVideoCodec() {
        return this.videoCodec;
    }

    public final String getVideoProfile() {
        return this.videoProfile;
    }

    public CommonParams() {
        this(1000000, 540, 960, 2, "AAC", "AAC-LC", "h264", "high", 15, "");
    }

    public final void setChannels(int i) {
        this.channels = i;
    }

    public final void setFps(int i) {
        this.fps = i;
    }

    public final void setRtcBitrate(int i) {
        this.rtcBitrate = i;
    }

    public final void setRtcHeight(int i) {
        this.rtcHeight = i;
    }

    public final void setRtcWidth(int i) {
        this.rtcWidth = i;
    }

    public final void setAudioCodec(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioCodec = str;
    }

    public final void setAudioProfile(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioProfile = str;
    }

    public final void setBase(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.base = str;
    }

    public final void setVideoCodec(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoCodec = str;
    }

    public final void setVideoProfile(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoProfile = str;
    }

    public CommonParams(int i, int i2, int i3, int i4, String audioCodec, String audioProfile, String videoCodec, String videoProfile, int i5, String base) {
        Intrinsics.checkNotNullParameter(audioCodec, "audioCodec");
        Intrinsics.checkNotNullParameter(audioProfile, "audioProfile");
        Intrinsics.checkNotNullParameter(videoCodec, "videoCodec");
        Intrinsics.checkNotNullParameter(videoProfile, "videoProfile");
        Intrinsics.checkNotNullParameter(base, "base");
        this.rtcBitrate = i;
        this.rtcWidth = i2;
        this.rtcHeight = i3;
        this.channels = i4;
        this.audioCodec = audioCodec;
        this.audioProfile = audioProfile;
        this.videoCodec = videoCodec;
        this.videoProfile = videoProfile;
        this.fps = i5;
        this.base = base;
    }
}
