package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769402sj;
import X.C194921117s;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.SettingsUiFlavorServiceImpl;

/* loaded from: classes12.dex */
public final class CloseFriendsMomentRegistry extends AbstractC769402sj {
    public static volatile CloseFriendsMomentRegistry LJ;
    public final String LIZLLL = "close_friends_moment";

    public static CloseFriendsMomentRegistry LJI() {
        if (LJ == null) {
            synchronized (CloseFriendsMomentRegistry.class) {
                if (LJ == null) {
                    LJ = new CloseFriendsMomentRegistry();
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
        return C194921117s.LIZIZ.isExperimentOn();
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return SettingsUiFlavorServiceImpl.LIZ().getCloseFriendsMomentTitle();
    }
}
