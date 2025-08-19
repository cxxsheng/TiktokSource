package com.ss.android.ugc.aweme.services.settings;

import X.InterfaceC1783480wP1;
import com.google.gson.JsonObject;

/* loaded from: classes44.dex */
public interface IAVSettingsService {
    InterfaceC1783480wP1<Boolean> bubbleGuideShown();

    boolean duetSupportChangeLayout();

    boolean enableEditPageTitleEntry();

    boolean enableFeedbackLog();

    boolean enableImageTemplate();

    boolean enablePreUploadByUser();

    boolean enableReact();

    boolean enableTaskDegradationOpti();

    String getCloudAlbumVersion();

    String getEffectVersion();

    String getILASDKVersion();

    boolean getPostDownloadSetting();

    int getSettingItemBeautyModel();

    boolean getSettingItemPrivateAvailable();

    String getVESDKVersion();

    boolean isEnableGetThumbsWithEffect();

    boolean isEnableUseVEGetThumbs();

    boolean isFrontMusicAutoLoop();

    boolean isLongVideoPermitted();

    boolean isRearMusicAutoLoop();

    boolean isSupportH5CutSame();

    boolean needLoginBeforeRecord();

    boolean originTextShowInProfileDefaultValue();

    void setDefaultFilterForCamera(int i, int i2);

    void setEnablePreUploadByUser(boolean z);

    boolean shouldShowFriendDialog();

    boolean shouldShowPrivateDialog();

    boolean showMvThemeRecordMode();

    boolean supportOriginTextShowInProfileFromHotspot();

    boolean supportOriginTextShowInProfileFromSearch();

    void updateABTestModel(JsonObject jsonObject);

    void updateUserSettings(JsonObject jsonObject);
}
