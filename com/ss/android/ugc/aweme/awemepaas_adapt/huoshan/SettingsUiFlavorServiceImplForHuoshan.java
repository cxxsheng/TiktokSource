package com.ss.android.ugc.aweme.awemepaas_adapt.huoshan;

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
public final class SettingsUiFlavorServiceImplForHuoshan implements ISettingsUiFlavorService {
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
        return R.string.__res_0x7f117f8a;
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
        return C03BS.LIZ(R.string.__res_0x7f117d74);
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
                i = R.string.__res_0x7f117b48;
            } else {
                i = R.string.__res_0x7f117b53;
            }
            strLIZ = C03BS.LIZ(i);
        }
        String strLIZ3 = C03BS.LIZ(R.string.__res_0x7f117b4f);
        if (BgPlaySwitchOptConfig.LIZ() && BgPIPPlayOptConfig.LIZ()) {
            strLIZ2 = C03BS.LIZ(R.string.__res_0x7f117c99);
        } else {
            if (BgPIPPlayOptConfig.LIZ()) {
                i2 = R.string.__res_0x7f113019;
            } else {
                i2 = R.string.__res_0x7f113018;
            }
            strLIZ2 = C03BS.LIZ(i2);
        }
        if (BgPIPPlayOptConfig.LIZ()) {
            i3 = R.string.__res_0x7f113017;
        } else {
            i3 = R.string.__res_0x7f113016;
        }
        String strLIZ4 = C03BS.LIZ(i3);
        if (BgPIPPlayOptConfig.LIZ()) {
            i4 = R.string.__res_0x7f11302d;
        } else {
            i4 = R.string.__res_0x7f11302c;
        }
        String strLIZ5 = C03BS.LIZ(i4);
        if (BgPIPPlayOptConfig.LIZ()) {
            i5 = R.string.__res_0x7f11302a;
        } else {
            i5 = R.string.__res_0x7f113029;
        }
        String strLIZ6 = C03BS.LIZ(i5);
        String strLIZ7 = C03BS.LIZ(R.string.__res_0x7f117d74);
        C2401071IsI c2401071IsI = new C2401071IsI();
        c2401071IsI.LIZ = strLIZ;
        c2401071IsI.LIZIZ = strLIZ3;
        c2401071IsI.LIZJ = strLIZ2;
        c2401071IsI.LIZLLL = strLIZ4;
        c2401071IsI.LJ = strLIZ5;
        c2401071IsI.LJFF = strLIZ6;
        c2401071IsI.LJI = strLIZ7;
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
