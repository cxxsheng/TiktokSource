package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.common.utility.Lists;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes8.dex */
public interface IVoiceLiveTheme extends FlexModel<IVoiceLiveTheme> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAnimatedBackground();

    IAnimatedBgInfo getAnimatedBgInfo();

    int getBgStatus();

    int getBgType();

    boolean getChangeByAnchor();

    boolean getChoosing();

    String getColorMicBG();

    String getColorMicLine();

    String getColorMicText();

    IImageModel getEffectAvatarStartTalk();

    IImageModel getEffectAvatarTalk();

    String getEmptyEndColor();

    String getEmptyStartColor();

    long getEndTime();

    int getFormatType();

    boolean getFromPush();

    IImageModel getIconMicLock();

    List<IImageModel> getIconMicNormals();

    long getId();

    IImageModel getImageColdBg();

    int getImageType();

    String getImageUri();

    String getLocalPath();

    String getMicBGColorValue();

    int getPlayMode();

    String getPublicScreenColorValue();

    IImageModel getSeatIcon();

    IImageModel getSingleStaticBackground();

    IAudioSpeakingImageList getSpeakImageList();

    IAudioSpeakingImageList getSpeakImageListV2();

    long getStartTime();

    IImageModel getStaticBackground();

    String getStatusColorValue();

    String getThemeLabel();

    String getThemeTag();

    IImageModel getThumbnailBackground();

    int getTimeLimit();

    boolean isRealTimeChorusTheme();

    boolean isUgcImage();

    void setAnimatedBackground(IImageModel iImageModel);

    void setAnimatedBgInfo(IAnimatedBgInfo iAnimatedBgInfo);

    void setBgStatus(int i);

    void setBgType(int i);

    void setChangeByAnchor(boolean z);

    void setChoosing(boolean z);

    void setEffectAvatarTalk(IImageModel iImageModel);

    void setFormatType(int i);

    void setFromPush(boolean z);

    void setImageType(int i);

    void setImageUri(String str);

    void setLocalPath(String str);

    void setPublicScreenColorValue(String str);

    void setSingleStaticBackground(IImageModel iImageModel);

    void setSpeakImageList(IAudioSpeakingImageList iAudioSpeakingImageList);

    void setSpeakImageListV2(IAudioSpeakingImageList iAudioSpeakingImageList);

    void setStaticBackground(IImageModel iImageModel);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final boolean isImageModelValid(IImageModel iImageModel) {
            if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
                return true;
            }
            return false;
        }
    }
}
