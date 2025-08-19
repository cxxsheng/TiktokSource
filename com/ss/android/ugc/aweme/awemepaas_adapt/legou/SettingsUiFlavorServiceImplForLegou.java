package com.ss.android.ugc.aweme.awemepaas_adapt.legou;

import X.C03BS;
import X.C1679050tga;
import X.C2401061IsH;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SettingsUiFlavorServiceImplForLegou implements ISettingsUiFlavorService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public void cachePushSettings(PushSettings pushSettings) {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public boolean defaultNotificationRelatedRegistryShouldRegister() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public boolean duoshanNotificationRelatedRegistryShouldRegister() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public int getVersionContentResId() {
        return R.string.__res_0x7f117f88;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public Fragment generateNoticeSettingManagerFragment() {
        return C2401061IsH.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public String getChatSectionTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117bb4);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public String getCloseFriendsMomentTitle() {
        return C2401061IsH.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public String getMuteOpenDouyinTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117cc3);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public C1679050tga getPlayUiResource() {
        return C2401061IsH.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public void setCloseFriendsMomentUiStatus(CommonItemView commonItemView) {
        C2401061IsH.LIZLLL(commonItemView);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public void changeSettingProtocolNotificationSectionTitle(DmtTextView titleView) {
        Intrinsics.checkNotNullParameter(titleView, "titleView");
    }
}
