package com.ss.android.ugc.aweme.services.external;

import X.C0TDA;
import X.C0TFA;
import X.C1DBC;
import X.C748030TFu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public interface IPublishPrivacyPermissionBizService {
    void clearSaveSettings();

    boolean enableHighQualityVideo();

    String getEditBottomText(BaseShortVideoContext baseShortVideoContext);

    List<User> getExcludeUserListAndRelease();

    C0TDA getPrivacySettingUtilProxy();

    C1DBC getPrivacySettingsKevaProxy();

    C748030TFu getPublishKevaProxy();

    boolean isDataFriendsDailyPermissionIllegal(BaseShortVideoContext baseShortVideoContext);

    boolean isImagesPublishFragment(Fragment fragment);

    boolean isOnlySaveToDouyin();

    boolean isSaveToLocalAndDouyin();

    void recordSaveSettingsDialogShowed();

    void setSavePath(int i);

    boolean shouldNeedCleanCloudSaveSettings(String str);

    void showSaveSettingsPanel(FragmentManager fragmentManager, int i, String str, Function1<Boolean, Unit> function1);

    void showShareToDailyPermissionDialog(FragmentManager fragmentManager, String str, List<C0TFA> list, Function1<C0TFA, Unit> function1);

    void startExcludeActivity(Fragment fragment, List<User> list, String str);

    boolean waterMaskEnable();
}
