package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769602sl;
import X.C03BS;
import X.C855730Xaq;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMSettingPigeonSwitchStatus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchContactCustomerServiceRegistry extends AbstractC769602sl {
    public static volatile SwitchContactCustomerServiceRegistry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static SwitchContactCustomerServiceRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchContactCustomerServiceRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchContactCustomerServiceRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public SwitchContactCustomerServiceRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d04);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "chat_im_settings";
        this.LJ = title;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        IMSettingPigeonSwitchStatus iMSettingPigeonSwitchStatus = IMSettingPigeonSwitchStatus.HIDE;
        if (c855730Xaq.LIZ(iMSettingPigeonSwitchStatus.getValue(), "im_to_pigeon_switch") != iMSettingPigeonSwitchStatus.getValue()) {
            return true;
        }
        return false;
    }
}
