package com.ss.android.ugc.aweme.awemepaas_adapt.service;

import X.C1679050tga;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;

/* loaded from: classes50.dex */
public interface ISettingsUiFlavorService {
    void cachePushSettings(PushSettings pushSettings);

    void changeSettingProtocolNotificationSectionTitle(DmtTextView dmtTextView);

    boolean defaultNotificationRelatedRegistryShouldRegister();

    boolean duoshanNotificationRelatedRegistryShouldRegister();

    Fragment generateNoticeSettingManagerFragment();

    String getChatSectionTitle();

    String getCloseFriendsMomentTitle();

    String getMuteOpenDouyinTitle();

    C1679050tga getPlayUiResource();

    int getVersionContentResId();

    void setCloseFriendsMomentUiStatus(CommonItemView commonItemView);
}
