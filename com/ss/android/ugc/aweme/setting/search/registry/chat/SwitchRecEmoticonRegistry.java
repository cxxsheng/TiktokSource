package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769302si;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;

/* loaded from: classes12.dex */
public final class SwitchRecEmoticonRegistry extends AbstractC769302si {
    public static volatile SwitchRecEmoticonRegistry LJ;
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

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return !IMProxy.get().isImReduction();
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        if (IMProxy.get().getExperimentService().LJJLIIIJJIZ()) {
            return C03BS.LIZ(R.string.__res_0x7f117c6a);
        }
        return C03BS.LIZ(R.string.__res_0x7f117c6b);
    }
}
