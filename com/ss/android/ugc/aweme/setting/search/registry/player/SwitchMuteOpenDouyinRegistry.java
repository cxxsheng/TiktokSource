package com.ss.android.ugc.aweme.setting.search.registry.player;

import X.C034G;
import X.C2401081IsJ;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;

/* loaded from: classes12.dex */
public final class SwitchMuteOpenDouyinRegistry extends C034G {
    public static volatile SwitchMuteOpenDouyinRegistry LJ;
    public final String LIZJ = "switch_mute_open_douyin";
    public final String LIZLLL = "mute_open_douyin";

    public static SwitchMuteOpenDouyinRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchMuteOpenDouyinRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchMuteOpenDouyinRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.C034G, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C2401081IsJ.LIZIZ.getMuteOpenDouyinTitle();
    }

    @Override // X.C034G, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return MuteModeServiceImpl.LJJ().isMuteExperimentOpen();
    }
}
