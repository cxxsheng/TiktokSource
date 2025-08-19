package com.ss.android.ugc.aweme.awemepaas_adapt.jingxuan;

import X.C03BS;
import X.C1679050tga;
import X.C2401061IsH;
import X.C2401071IsI;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwitchOptConfig;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SettingsUiFlavorServiceImplForJingxuan implements ISettingsUiFlavorService {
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
        return R.string.__res_0x7f117f8b;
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
        int i;
        String strLIZ;
        int i2;
        String strLIZ2;
        int i3;
        int i4;
        int i5;
        if (BgPlaySwitchOptConfig.LIZ()) {
            strLIZ = C03BS.LIZ(R.string.__res_0x7f117b4a);
        } else {
            if (BgAudioPlayOptConfig.LIZIZ()) {
                i = R.string.__res_0x7f117b49;
            } else {
                i = R.string.__res_0x7f117b54;
            }
            strLIZ = C03BS.LIZ(i);
        }
        String strLIZ3 = C03BS.LIZ(R.string.__res_0x7f117b50);
        if (BgPlaySwitchOptConfig.LIZ() && BgPIPPlayOptConfig.LIZ()) {
            strLIZ2 = C03BS.LIZ(R.string.__res_0x7f117c99);
        } else {
            if (BgPIPPlayOptConfig.LIZ()) {
                i2 = R.string.__res_0x7f117c98;
            } else {
                i2 = R.string.__res_0x7f117ca1;
            }
            strLIZ2 = C03BS.LIZ(i2);
        }
        if (BgPIPPlayOptConfig.LIZ()) {
            i3 = R.string.__res_0x7f117c95;
        } else {
            i3 = R.string.__res_0x7f117c9e;
        }
        String strLIZ4 = C03BS.LIZ(i3);
        if (BgPIPPlayOptConfig.LIZ()) {
            i4 = R.string.__res_0x7f117caf;
        } else {
            i4 = R.string.__res_0x7f117cae;
        }
        String strLIZ5 = C03BS.LIZ(i4);
        if (BgPIPPlayOptConfig.LIZ()) {
            i5 = R.string.__res_0x7f117ca8;
        } else {
            i5 = R.string.__res_0x7f117ca7;
        }
        String strLIZ6 = C03BS.LIZ(i5);
        C2401071IsI c2401071IsI = new C2401071IsI();
        c2401071IsI.LIZ = strLIZ;
        c2401071IsI.LIZIZ = strLIZ3;
        c2401071IsI.LIZJ = strLIZ2;
        c2401071IsI.LIZLLL = strLIZ4;
        c2401071IsI.LJ = strLIZ5;
        c2401071IsI.LJFF = strLIZ6;
        return c2401071IsI.LIZ();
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
