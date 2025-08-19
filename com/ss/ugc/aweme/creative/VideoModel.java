package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.VideoModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class VideoModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoModel> CREATOR = new Parcelable.Creator<VideoModel>() { // from class: X.0T76
        @Override // android.os.Parcelable.Creator
        public final VideoModel[] newArray(int i) {
            return new VideoModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Integer numValueOf;
            boolean z4;
            Boolean boolValueOf;
            Integer numValueOf2;
            boolean z5;
            Boolean boolValueOf2;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf = Boolean.valueOf(z4);
            }
            AspectRatioData aspectRatioData = (AspectRatioData) parcel.readParcelable(VideoModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf2 = Boolean.valueOf(z5);
            }
            int i = parcel.readInt();
            long j = parcel.readLong();
            int i2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolValueOf3 = Boolean.valueOf(z10);
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i3 = parcel.readInt();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            long j2 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            return new VideoModel(z, z2, z3, numValueOf, boolValueOf, aspectRatioData, numValueOf2, boolValueOf2, i, j, i2, z6, boolValueOf3, z7, string, string2, string3, i3, string4, z8, j2, z9);
        }
    };

    @SerializedName("aspect_ratio_data")
    public AspectRatioData aspectRatioData;

    @SerializedName("audio_aec_delay_time")
    public long audioAecDelayTime;

    @SerializedName("auto_enhance_on")
    public boolean autoEnhanceOn;

    @SerializedName("auto_enhance_type")
    public int autoEnhanceType;

    @SerializedName("canvas_enable_gesture")
    public boolean canvasEnableGesture;

    @SerializedName("canvas_type")
    public Integer canvasType;

    @SerializedName("duration")
    public int duration;

    @SerializedName("durationMode")
    public Boolean durationmode;

    @SerializedName("encode_audio_output_file")
    public String encodeAudioOutputFile;

    @SerializedName("hard_encode")
    public int hardEncode;

    @SerializedName("is_dynamic_recorder")
    public boolean isDynamicRecorder;

    @SerializedName("is_fast_import_video")
    public boolean isFastImportVideo;

    @SerializedName("is_new_comer_video")
    public boolean isNewComerVideo;

    @SerializedName("is_recommend_clip")
    public boolean isRecommendClip;

    @SerializedName("is_vocal_music_mixing")
    public Boolean isVocalMusicMixing;

    @SerializedName("microphone_bar_state")
    public Integer microphoneBarState;

    @SerializedName("need_expand_compiled_size")
    public Boolean needExpandCompiledSize;

    @SerializedName("output_file")
    public String outputFile;

    @SerializedName("parallel_upload_output_file")
    public String parallelUploadOutputFile;

    @SerializedName("video_length")
    public long videoLength;

    @SerializedName("video_muted")
    public boolean videoMuted;

    @SerializedName("video_part_metadata")
    public String videoPartMetadata;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.videoMuted ? 1 : 0);
        dest.writeInt(this.isFastImportVideo ? 1 : 0);
        dest.writeInt(this.autoEnhanceOn ? 1 : 0);
        Integer num = this.canvasType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.needExpandCompiledSize;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.aspectRatioData, i);
        Integer num2 = this.microphoneBarState;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool2 = this.isVocalMusicMixing;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.autoEnhanceType);
        dest.writeLong(this.audioAecDelayTime);
        dest.writeInt(this.duration);
        dest.writeInt(this.isNewComerVideo ? 1 : 0);
        Boolean bool3 = this.durationmode;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isRecommendClip ? 1 : 0);
        dest.writeString(this.encodeAudioOutputFile);
        dest.writeString(this.outputFile);
        dest.writeString(this.parallelUploadOutputFile);
        dest.writeInt(this.hardEncode);
        dest.writeString(this.videoPartMetadata);
        dest.writeInt(this.canvasEnableGesture ? 1 : 0);
        dest.writeLong(this.videoLength);
        dest.writeInt(this.isDynamicRecorder ? 1 : 0);
    }

    public final AspectRatioData getAspectRatioData() {
        return this.aspectRatioData;
    }

    public final long getAudioAecDelayTime() {
        return this.audioAecDelayTime;
    }

    public final boolean getAutoEnhanceOn() {
        return this.autoEnhanceOn;
    }

    public final int getAutoEnhanceType() {
        return this.autoEnhanceType;
    }

    public final boolean getCanvasEnableGesture() {
        return this.canvasEnableGesture;
    }

    public final Integer getCanvasType() {
        return this.canvasType;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final Boolean getDurationmode() {
        return this.durationmode;
    }

    public final String getEncodeAudioOutputFile() {
        return this.encodeAudioOutputFile;
    }

    public final int getHardEncode() {
        return this.hardEncode;
    }

    public final Integer getMicrophoneBarState() {
        return this.microphoneBarState;
    }

    public final Boolean getNeedExpandCompiledSize() {
        return this.needExpandCompiledSize;
    }

    public final String getOutputFile() {
        return this.outputFile;
    }

    public final String getParallelUploadOutputFile() {
        return this.parallelUploadOutputFile;
    }

    public final long getVideoLength() {
        return this.videoLength;
    }

    public final boolean getVideoMuted() {
        return this.videoMuted;
    }

    public final String getVideoPartMetadata() {
        return this.videoPartMetadata;
    }

    public final boolean isDynamicRecorder() {
        return this.isDynamicRecorder;
    }

    public final boolean isFastImportVideo() {
        return this.isFastImportVideo;
    }

    public final boolean isNewComerVideo() {
        return this.isNewComerVideo;
    }

    public final boolean isRecommendClip() {
        return this.isRecommendClip;
    }

    public final Boolean isVocalMusicMixing() {
        return this.isVocalMusicMixing;
    }

    public VideoModel() {
        this(false, false, false, null, null, null, null, null, 0, 0L, 0, false, null, false, null, null, null, 0, null, false, 0L, false);
    }

    public final void setAspectRatioData(AspectRatioData aspectRatioData) {
        this.aspectRatioData = aspectRatioData;
    }

    public final void setAudioAecDelayTime(long j) {
        this.audioAecDelayTime = j;
    }

    public final void setAutoEnhanceOn(boolean z) {
        this.autoEnhanceOn = z;
    }

    public final void setAutoEnhanceType(int i) {
        this.autoEnhanceType = i;
    }

    public final void setCanvasEnableGesture(boolean z) {
        this.canvasEnableGesture = z;
    }

    public final void setCanvasType(Integer num) {
        this.canvasType = num;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setDurationmode(Boolean bool) {
        this.durationmode = bool;
    }

    public final void setDynamicRecorder(boolean z) {
        this.isDynamicRecorder = z;
    }

    public final void setEncodeAudioOutputFile(String str) {
        this.encodeAudioOutputFile = str;
    }

    public final void setFastImportVideo(boolean z) {
        this.isFastImportVideo = z;
    }

    public final void setHardEncode(int i) {
        this.hardEncode = i;
    }

    public final void setMicrophoneBarState(Integer num) {
        this.microphoneBarState = num;
    }

    public final void setNeedExpandCompiledSize(Boolean bool) {
        this.needExpandCompiledSize = bool;
    }

    public final void setNewComerVideo(boolean z) {
        this.isNewComerVideo = z;
    }

    public final void setOutputFile(String str) {
        this.outputFile = str;
    }

    public final void setParallelUploadOutputFile(String str) {
        this.parallelUploadOutputFile = str;
    }

    public final void setRecommendClip(boolean z) {
        this.isRecommendClip = z;
    }

    public final void setVideoLength(long j) {
        this.videoLength = j;
    }

    public final void setVideoMuted(boolean z) {
        this.videoMuted = z;
    }

    public final void setVideoPartMetadata(String str) {
        this.videoPartMetadata = str;
    }

    public final void setVocalMusicMixing(Boolean bool) {
        this.isVocalMusicMixing = bool;
    }

    public VideoModel(boolean z, boolean z2, boolean z3, Integer num, Boolean bool, AspectRatioData aspectRatioData, Integer num2, Boolean bool2, int i, long j, int i2, boolean z4, Boolean bool3, boolean z5, String str, String str2, String str3, int i3, String str4, boolean z6, long j2, boolean z7) {
        this.videoMuted = z;
        this.isFastImportVideo = z2;
        this.autoEnhanceOn = z3;
        this.canvasType = num;
        this.needExpandCompiledSize = bool;
        this.aspectRatioData = aspectRatioData;
        this.microphoneBarState = num2;
        this.isVocalMusicMixing = bool2;
        this.autoEnhanceType = i;
        this.audioAecDelayTime = j;
        this.duration = i2;
        this.isNewComerVideo = z4;
        this.durationmode = bool3;
        this.isRecommendClip = z5;
        this.encodeAudioOutputFile = str;
        this.outputFile = str2;
        this.parallelUploadOutputFile = str3;
        this.hardEncode = i3;
        this.videoPartMetadata = str4;
        this.canvasEnableGesture = z6;
        this.videoLength = j2;
        this.isDynamicRecorder = z7;
    }
}
