package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import X.C03BS;
import X.C1679050tga;
import X.C1ISK;
import X.C2401071IsI;
import X.C437401gH;
import X.C821720W5f;
import X.InterfaceC1658650t9g;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SettingsUiFlavorServiceImplForMaya implements ISettingsUiFlavorService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public boolean defaultNotificationRelatedRegistryShouldRegister() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public boolean duoshanNotificationRelatedRegistryShouldRegister() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public int getVersionContentResId() {
        return R.string.__res_0x7f117f8c;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public Fragment generateNoticeSettingManagerFragment() {
        return new C821720W5f();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public String getChatSectionTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117bb2);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public String getMuteOpenDouyinTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117d73);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public String getCloseFriendsMomentTitle() {
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        return brandService.getString(R.string.__res_0x7f117c61, BrandService.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public C1679050tga getPlayUiResource() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (BgAudioPlayOptConfig.LIZIZ()) {
            i = R.string.__res_0x7f117b46;
        } else {
            i = R.string.__res_0x7f117b51;
        }
        String strLIZ = C03BS.LIZ(i);
        String strLIZ2 = C03BS.LIZ(R.string.__res_0x7f117b4d);
        if (BgPIPPlayOptConfig.LIZ()) {
            i2 = R.string.__res_0x7f117c96;
        } else {
            i2 = R.string.__res_0x7f117c9f;
        }
        String strLIZ3 = C03BS.LIZ(i2);
        if (BgPIPPlayOptConfig.LIZ()) {
            i3 = R.string.__res_0x7f117c93;
        } else {
            i3 = R.string.__res_0x7f117c9c;
        }
        String strLIZ4 = C03BS.LIZ(i3);
        if (BgPIPPlayOptConfig.LIZ()) {
            i4 = R.string.__res_0x7f117cb1;
        } else {
            i4 = R.string.__res_0x7f117cab;
        }
        String strLIZ5 = C03BS.LIZ(i4);
        if (BgPIPPlayOptConfig.LIZ()) {
            i5 = R.string.__res_0x7f117caa;
        } else {
            i5 = R.string.__res_0x7f117ca4;
        }
        String strLIZ6 = C03BS.LIZ(i5);
        String strLIZ7 = C03BS.LIZ(R.string.__res_0x7f117d73);
        String strLIZ8 = C03BS.LIZ(R.string.__res_0x7f117d98);
        String strLIZ9 = C03BS.LIZ(R.string.__res_0x7f117d97);
        C2401071IsI c2401071IsI = new C2401071IsI();
        c2401071IsI.LIZ = strLIZ;
        c2401071IsI.LIZIZ = strLIZ2;
        c2401071IsI.LIZJ = strLIZ3;
        c2401071IsI.LIZLLL = strLIZ4;
        c2401071IsI.LJ = strLIZ5;
        c2401071IsI.LJFF = strLIZ6;
        c2401071IsI.LJI = strLIZ7;
        c2401071IsI.LJII = strLIZ8;
        c2401071IsI.LJIIIIZZ = strLIZ9;
        return c2401071IsI.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public void cachePushSettings(PushSettings pushSettings) {
        if (pushSettings != null) {
            C437401gH.LIZJ(pushSettings);
        }
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public void changeSettingProtocolNotificationSectionTitle(DmtTextView titleView) {
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        titleView.setText(C03BS.LIZ(R.string.__res_0x7f117bb2));
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public void setCloseFriendsMomentUiStatus(CommonItemView itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            itemView.setLeftText(interfaceC1658650t9gLJIILIIL.LIZJ(brandService.getString(R.string.__res_0x7f117c61, BrandService.LIZIZ)));
            itemView.setRightUIMode(1);
        }
        itemView.setVisibility(8);
    }
}
