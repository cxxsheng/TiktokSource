package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import X.C03BS;
import X.C1679050tga;
import X.C2401061IsH;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SettingsUiFlavorServiceImpl implements ISettingsUiFlavorService {
    public static volatile SettingsUiFlavorServiceImpl LIZ;

    public static SettingsUiFlavorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SettingsUiFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SettingsUiFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final void cachePushSettings(PushSettings pushSettings) {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final boolean defaultNotificationRelatedRegistryShouldRegister() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final boolean duoshanNotificationRelatedRegistryShouldRegister() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final int getVersionContentResId() {
        return R.string.__res_0x7f117f87;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final Fragment generateNoticeSettingManagerFragment() {
        return C2401061IsH.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final String getChatSectionTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117bb4);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final String getCloseFriendsMomentTitle() {
        return C2401061IsH.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final String getMuteOpenDouyinTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117cc3);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final C1679050tga getPlayUiResource() {
        return C2401061IsH.LIZJ();
    }

    public static ISettingsUiFlavorService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISettingsUiFlavorService.class, false);
        if (serviceFromMap != null) {
            return (ISettingsUiFlavorService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final void setCloseFriendsMomentUiStatus(CommonItemView commonItemView) {
        C2401061IsH.LIZLLL(commonItemView);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final void changeSettingProtocolNotificationSectionTitle(DmtTextView titleView) {
        Intrinsics.checkNotNullParameter(titleView, "titleView");
    }
}
