package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.setting.ab.IMOfflinePushShowDetailAb;

/* loaded from: classes12.dex */
public final class SwitchImPushShowDetailRegistry extends AbstractC761502rS {
    public static volatile SwitchImPushShowDetailRegistry LJ;
    public final String LIZJ = "switch_im_push_show_detail_in_common";
    public final String LIZLLL = "switch_im_push_show_detail";

    public static SwitchImPushShowDetailRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchImPushShowDetailRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchImPushShowDetailRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117cfb);
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (IMOfflinePushShowDetailAb.a.LIZ()) {
            IMProxy.get().getExperimentService().LJIIJ();
            return false;
        }
        return false;
    }
}
