package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public class VoiceLiveTheme implements Serializable, Parcelable {
    public static final Parcelable.Creator<VoiceLiveTheme> CREATOR = new C445510HSg(VoiceLiveTheme.class);

    @SerializedName("imageAnimatedBG")
    public LiveImageModel animatedBackground;

    @SerializedName("animateInfo")
    public AnimatedBgInfo animatedBgInfo;

    @SerializedName("bg_type")
    public int bgType;

    @SerializedName("colorMicLine")
    public String colorMicLine;

    @SerializedName("colorMicText")
    public String colorMicText;

    @SerializedName("imageStartupAvatar")
    public LiveImageModel effectAvatarStartTalk;

    @SerializedName("imageNormalAvatar")
    public LiveImageModel effectAvatarTalk;

    @SerializedName("empty_end_color")
    public String emptyEndColor;

    @SerializedName("empty_start_color")
    public String emptyStartColor;

    @SerializedName("iconMicLock")
    public LiveImageModel iconMicLock;

    @SerializedName("iconMicNormals")
    public List<LiveImageModel> iconMicNormals;

    @SerializedName("id")
    public long id;
    public LiveImageModel imageColdBg;

    @SerializedName("img_type")
    public int imageType;

    @SerializedName("image_uri")
    public String imageUri;

    @SerializedName("micBGColorValue")
    public String micBGColorValue;

    @SerializedName("public_screen_color_value")
    public String publicScreenColorValue;

    @SerializedName("imageChatJoinIcon")
    public LiveImageModel seatIcon;

    @SerializedName("imageStaticBG")
    public LiveImageModel singleStaticBackground;

    @SerializedName("speakingImageList")
    public AudioSpeakingImageList speakImageList;

    @SerializedName("image")
    public LiveImageModel staticBackground;

    @SerializedName("status_color_value")
    public String statusColorValue;

    @SerializedName("imageThumbnail")
    public LiveImageModel thumbnailBackground;

    @SerializedName("time_limit")
    public int timeLimit;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.imageUri);
        parcel.writeInt(this.imageType);
        parcel.writeParcelable(this.staticBackground, i);
        parcel.writeParcelable(this.animatedBackground, i);
        parcel.writeParcelable(this.effectAvatarTalk, i);
        parcel.writeParcelable(this.effectAvatarStartTalk, i);
        parcel.writeParcelable(this.seatIcon, i);
        parcel.writeParcelable(this.thumbnailBackground, i);
        parcel.writeParcelable(this.singleStaticBackground, i);
        parcel.writeParcelable(this.speakImageList, i);
        parcel.writeString(this.statusColorValue);
        parcel.writeString(this.publicScreenColorValue);
        parcel.writeInt(this.timeLimit);
        parcel.writeInt(this.bgType);
        parcel.writeString(this.emptyStartColor);
        parcel.writeString(this.emptyEndColor);
        parcel.writeParcelable(this.imageColdBg, i);
        parcel.writeString(this.micBGColorValue);
        parcel.writeTypedList(this.iconMicNormals);
        parcel.writeParcelable(this.iconMicLock, i);
        parcel.writeString(this.colorMicText);
        parcel.writeString(this.colorMicLine);
        parcel.writeParcelable(this.animatedBgInfo, i);
    }

    public VoiceLiveTheme() {
    }

    public boolean isUgcImage() {
        if (this.imageType == 1) {
            return true;
        }
        return false;
    }

    public boolean isVoiceAnimInvalid() {
        AudioSpeakingImageList audioSpeakingImageList = this.speakImageList;
        if (audioSpeakingImageList != null && audioSpeakingImageList.isInvalide()) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Theme{imageUri='");
        sb.append(this.imageUri);
        sb.append('\'');
        sb.append(", imageType=");
        sb.append(this.imageType);
        sb.append(", staticBackground=");
        sb.append(this.staticBackground);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static boolean isImageModelValid(LiveImageModel liveImageModel) {
        List<String> list;
        if (liveImageModel != null && (list = liveImageModel.urlList) != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    public static boolean isValid(VoiceLiveTheme voiceLiveTheme) {
        LiveImageModel liveImageModel;
        List<String> list;
        if (voiceLiveTheme != null && (liveImageModel = voiceLiveTheme.staticBackground) != null && (list = liveImageModel.urlList) != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    public VoiceLiveTheme(Parcel parcel) {
        this.id = parcel.readLong();
        this.imageUri = parcel.readString();
        this.imageType = parcel.readInt();
        this.staticBackground = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.animatedBackground = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.effectAvatarTalk = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.effectAvatarStartTalk = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.seatIcon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.thumbnailBackground = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.singleStaticBackground = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.speakImageList = (AudioSpeakingImageList) parcel.readParcelable(AudioSpeakingImageList.class.getClassLoader());
        this.statusColorValue = parcel.readString();
        this.publicScreenColorValue = parcel.readString();
        this.timeLimit = parcel.readInt();
        this.bgType = parcel.readInt();
        this.emptyStartColor = parcel.readString();
        this.emptyEndColor = parcel.readString();
        this.imageColdBg = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.micBGColorValue = parcel.readString();
        this.iconMicNormals = parcel.createTypedArrayList(LiveImageModel.CREATOR);
        this.iconMicLock = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.colorMicText = parcel.readString();
        this.colorMicLine = parcel.readString();
        this.animatedBgInfo = (AnimatedBgInfo) parcel.readParcelable(AnimatedBgInfo.class.getClassLoader());
    }

    public LiveImageModel getVolumeAnim(int i, int i2, int i3) {
        LiveImageModel liveImageModel = this.effectAvatarTalk;
        AudioSpeakingImageList audioSpeakingImageList = this.speakImageList;
        if (audioSpeakingImageList == null) {
            return liveImageModel;
        }
        if (i == 1) {
            return audioSpeakingImageList.getSizeImage(i2);
        }
        if (i == 2) {
            return audioSpeakingImageList.getGenderImage(i3);
        }
        if (i != 3) {
            return liveImageModel;
        }
        return audioSpeakingImageList.getGenderSizeImage(i3, i2);
    }
}
