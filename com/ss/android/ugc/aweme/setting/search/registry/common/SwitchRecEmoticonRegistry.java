package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;

/* loaded from: classes12.dex */
public final class SwitchRecEmoticonRegistry extends AbstractC761502rS {
    public static volatile SwitchRecEmoticonRegistry LJ;
    public final String LIZJ = "switch_rec_emoticon_in_common";
    public final String LIZLLL = "switch_rec_emoticon";

    public static SwitchRecEmoticonRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchRecEmoticonRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchRecEmoticonRegistry();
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

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!IMProxy.get().isImReduction()) {
            IMProxy.get().getExperimentService().LJIIJ();
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        if (IMProxy.get().getExperimentService().LJJLIIIJJIZ()) {
            return C03BS.LIZ(R.string.__res_0x7f117c6a);
        }
        return C03BS.LIZ(R.string.__res_0x7f117c6b);
    }
}
