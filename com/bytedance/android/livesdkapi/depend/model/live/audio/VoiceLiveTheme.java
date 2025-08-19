package com.bytedance.android.livesdkapi.depend.model.live.audio;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class VoiceLiveTheme extends FlexModelBase<IVoiceLiveTheme> implements IVoiceLiveTheme {
    public static String TAG = "VoiceLiveTheme";

    @SerializedName("imageAnimatedBG")
    public IImageModel animatedBackground;

    @SerializedName("animateInfo")
    public AnimatedBgInfo animatedBgInfo;

    @SerializedName("bgStatus")
    public int bgStatus;

    @SerializedName("bg_type")
    public int bgType;

    @IgnoreProtoFieldCheck
    public boolean changeByAnchor;

    @IgnoreProtoFieldCheck
    public boolean choosing;

    @SerializedName("colorMicBG")
    public String colorMicBG;

    @SerializedName("colorMicLine")
    public String colorMicLine;

    @SerializedName("colorMicText")
    public String colorMicText;

    @SerializedName("imageStartupAvatar")
    public IImageModel effectAvatarStartTalk;

    @SerializedName("imageNormalAvatar")
    public IImageModel effectAvatarTalk;

    @SerializedName("empty_end_color")
    public String emptyEndColor;

    @SerializedName("empty_start_color")
    public String emptyStartColor;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("format_type")
    public int formatType;

    @IgnoreProtoFieldCheck
    public boolean fromPush;

    @SerializedName("iconMicLock")
    public IImageModel iconMicLock;

    @SerializedName("iconMicNormals")
    public List<IImageModel> iconMicNormals;

    @SerializedName("id")
    public long id;

    @SerializedName("imageColdBG")
    public IImageModel imageColdBg;

    @SerializedName("img_type")
    public int imageType;

    @SerializedName("image_uri")
    public String imageUri;

    @IgnoreProtoFieldCheck
    public String localPath;

    @SerializedName("micBGColorValue")
    public String micBGColorValue;

    @SerializedName("play_mode")
    public int playMode;

    @SerializedName("public_screen_color_value")
    public String publicScreenColorValue;

    @SerializedName("imageChatJoinIcon")
    public IImageModel seatIcon;

    @SerializedName("imageStaticBG")
    public IImageModel singleStaticBackground;

    @SerializedName("speakingImageList")
    public AudioSpeakingImageList speakImageList;

    @SerializedName("speaking_image_v2")
    public AudioSpeakingImageList speakImageListV2;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("image")
    public IImageModel staticBackground;

    @SerializedName("status_color_value")
    public String statusColorValue;

    @SerializedName("themeLabel")
    public String themeLabel;

    @SerializedName("theme_tag")
    public String themeTag;

    @SerializedName("imageThumbnail")
    public IImageModel thumbnailBackground;

    @SerializedName("time_limit")
    public int timeLimit;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getAnimatedBackground() {
        return this.animatedBackground;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public AnimatedBgInfo getAnimatedBgInfo() {
        return this.animatedBgInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public int getBgStatus() {
        return this.bgStatus;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public int getBgType() {
        return this.bgType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public boolean getChangeByAnchor() {
        return this.changeByAnchor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public boolean getChoosing() {
        return this.choosing;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getColorMicBG() {
        return this.colorMicBG;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getColorMicLine() {
        return this.colorMicLine;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getColorMicText() {
        return this.colorMicText;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getEffectAvatarStartTalk() {
        return this.effectAvatarStartTalk;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getEffectAvatarTalk() {
        return this.effectAvatarTalk;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getEmptyEndColor() {
        return this.emptyEndColor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getEmptyStartColor() {
        return this.emptyStartColor;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public long getEndTime() {
        return this.endTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public int getFormatType() {
        return this.formatType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public boolean getFromPush() {
        return this.fromPush;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getIconMicLock() {
        return this.iconMicLock;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public List<IImageModel> getIconMicNormals() {
        return this.iconMicNormals;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getImageColdBg() {
        return this.imageColdBg;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public int getImageType() {
        return this.imageType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getImageUri() {
        return this.imageUri;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getLocalPath() {
        return this.localPath;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getMicBGColorValue() {
        return this.micBGColorValue;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public int getPlayMode() {
        return this.playMode;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getPublicScreenColorValue() {
        return this.publicScreenColorValue;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getSeatIcon() {
        return this.seatIcon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getSingleStaticBackground() {
        return this.singleStaticBackground;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IAudioSpeakingImageList getSpeakImageList() {
        return this.speakImageList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public AudioSpeakingImageList getSpeakImageListV2() {
        return this.speakImageListV2;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getStaticBackground() {
        return this.staticBackground;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getStatusColorValue() {
        return this.statusColorValue;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getThemeLabel() {
        return this.themeLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public String getThemeTag() {
        return this.themeTag;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public IImageModel getThumbnailBackground() {
        return this.thumbnailBackground;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public int getTimeLimit() {
        return this.timeLimit;
    }

    public VoiceLiveTheme() {
        super(IVoiceLiveTheme.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public boolean isUgcImage() {
        if (this.imageType == 1) {
            return true;
        }
        return false;
    }

    public boolean isAddImage() {
        if (this.imageType == -1) {
            return true;
        }
        return false;
    }

    public boolean isConfig() {
        if (this.imageType == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public boolean isRealTimeChorusTheme() {
        if (this.imageType == 5 && this.playMode == 36) {
            return true;
        }
        return false;
    }

    public boolean isSendBag() {
        if (this.imageType == 3) {
            return true;
        }
        return false;
    }

    public boolean isLocalUgcTheme() {
        if (isUgcImage() && this.staticBackground == null && !TextUtils.isEmpty(this.localPath)) {
            return true;
        }
        return false;
    }

    public boolean isVoiceAnimInvalid() {
        AudioSpeakingImageList audioSpeakingImageList = this.speakImageList;
        if (audioSpeakingImageList == null || !audioSpeakingImageList.isInvalide()) {
            AudioSpeakingImageList audioSpeakingImageList2 = this.speakImageListV2;
            if (audioSpeakingImageList2 != null && audioSpeakingImageList2.isV2Invalide()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean isUgcVideoTheme() {
        AnimatedBgInfo animatedBgInfo;
        if (this.imageType == 1 && (animatedBgInfo = this.animatedBgInfo) != null && animatedBgInfo.getAnimatedBg() != null && this.animatedBgInfo.getAnimatedBg().getUri() != null && "mp4".equals(this.animatedBgInfo.getFileFormat())) {
            return true;
        }
        return false;
    }

    public boolean isVideoTheme() {
        AnimatedBgInfo animatedBgInfo = this.animatedBgInfo;
        if (animatedBgInfo != null && animatedBgInfo.getAnimatedBg() != null && this.animatedBgInfo.getAnimatedBg().getUri() != null && "mp4".equals(this.animatedBgInfo.getFileFormat())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.id), this.imageUri, Integer.valueOf(this.imageType), Integer.valueOf(this.bgType), Integer.valueOf(this.playMode), Long.valueOf(this.startTime), Long.valueOf(this.endTime), Integer.valueOf(this.bgStatus)});
    }

    public String toString() {
        String uri;
        IImageModel iImageModel = this.staticBackground;
        if (iImageModel == null) {
            uri = this.localPath;
        } else {
            uri = iImageModel.getUri();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Theme{imageUri='");
        sb.append(this.imageUri);
        sb.append('\'');
        sb.append(", imageType=");
        sb.append(this.imageType);
        sb.append(", staticBg=");
        sb.append(uri);
        sb.append(", bgType=");
        sb.append(this.bgType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setAnimatedBackground(IImageModel iImageModel) {
        this.animatedBackground = iImageModel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setBgStatus(int i) {
        this.bgStatus = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setBgType(int i) {
        this.bgType = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setChangeByAnchor(boolean z) {
        this.changeByAnchor = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setChoosing(boolean z) {
        this.choosing = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setEffectAvatarTalk(IImageModel iImageModel) {
        this.effectAvatarTalk = iImageModel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setFormatType(int i) {
        this.formatType = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setFromPush(boolean z) {
        this.fromPush = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setImageType(int i) {
        this.imageType = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setImageUri(String str) {
        this.imageUri = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setLocalPath(String str) {
        this.localPath = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setPublicScreenColorValue(String str) {
        this.publicScreenColorValue = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setSingleStaticBackground(IImageModel iImageModel) {
        this.singleStaticBackground = iImageModel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setStaticBackground(IImageModel iImageModel) {
        this.staticBackground = iImageModel;
    }

    public static boolean isValid(IVoiceLiveTheme iVoiceLiveTheme) {
        return isValid((VoiceLiveTheme) iVoiceLiveTheme);
    }

    public boolean isSourceEqual(VoiceLiveTheme voiceLiveTheme) {
        return IVoiceLiveThemeKt.isSourceEqual(this, voiceLiveTheme);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setAnimatedBgInfo(IAnimatedBgInfo iAnimatedBgInfo) {
        this.animatedBgInfo = (AnimatedBgInfo) iAnimatedBgInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setSpeakImageList(IAudioSpeakingImageList iAudioSpeakingImageList) {
        this.speakImageList = (AudioSpeakingImageList) iAudioSpeakingImageList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme
    public void setSpeakImageListV2(IAudioSpeakingImageList iAudioSpeakingImageList) {
        this.speakImageListV2 = (AudioSpeakingImageList) iAudioSpeakingImageList;
    }

    public static boolean isImageModelValid(IImageModel iImageModel) {
        if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
            return true;
        }
        return false;
    }

    public static boolean isValid(VoiceLiveTheme voiceLiveTheme) {
        if (voiceLiveTheme != null) {
            IImageModel iImageModel = voiceLiveTheme.staticBackground;
            if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
                return true;
            }
            IImageModel iImageModel2 = voiceLiveTheme.singleStaticBackground;
            if (iImageModel2 != null && !Lists.isEmpty(iImageModel2.getUrls())) {
                return true;
            }
            AnimatedBgInfo animatedBgInfo = voiceLiveTheme.animatedBgInfo;
            if (animatedBgInfo != null && animatedBgInfo.getAnimatedBg() != null && !Lists.isEmpty(voiceLiveTheme.animatedBgInfo.getAnimatedBg().getUrls())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) obj;
        if (this.id == voiceLiveTheme.id) {
            String str = this.imageUri;
            String str2 = voiceLiveTheme.imageUri;
            if ((str == str2 || (str != null && str.equals(str2))) && this.imageType == voiceLiveTheme.imageType && this.bgStatus == voiceLiveTheme.bgStatus && this.bgType == voiceLiveTheme.bgType && this.playMode == voiceLiveTheme.playMode && this.startTime == voiceLiveTheme.startTime && this.endTime == voiceLiveTheme.endTime) {
                return true;
            }
            return false;
        }
        return false;
    }

    public IImageModel getVolumeAnim(int i, int i2, int i3, int i4) {
        SpeakingImage speakingImage;
        IImageModel iImageModel = this.effectAvatarTalk;
        if (i4 == 1) {
            AudioSpeakingImageList audioSpeakingImageList = this.speakImageListV2;
            if (audioSpeakingImageList != null && (speakingImage = audioSpeakingImageList.unknownImage) != null) {
                return speakingImage.medium;
            }
            AudioSpeakingImageList audioSpeakingImageList2 = this.speakImageList;
            if (audioSpeakingImageList2 != null) {
                return audioSpeakingImageList2.getSizeImage(2);
            }
            return iImageModel;
        }
        if (i4 == 2) {
            AudioSpeakingImageList audioSpeakingImageList3 = this.speakImageListV2;
            if (audioSpeakingImageList3 != null && audioSpeakingImageList3.isV2Invalide()) {
                return this.speakImageListV2.getGenderImage(i3);
            }
            AudioSpeakingImageList audioSpeakingImageList4 = this.speakImageList;
            if (audioSpeakingImageList4 != null) {
                return audioSpeakingImageList4.getGenderImage(i3);
            }
            return iImageModel;
        }
        AudioSpeakingImageList audioSpeakingImageList5 = this.speakImageList;
        if (audioSpeakingImageList5 == null) {
            return iImageModel;
        }
        if (i == 1) {
            return audioSpeakingImageList5.getSizeImage(i2);
        }
        if (i == 2) {
            return audioSpeakingImageList5.getGenderImage(i3);
        }
        if (i != 3) {
            return iImageModel;
        }
        return audioSpeakingImageList5.getGenderSizeImage(i3, i2);
    }
}
