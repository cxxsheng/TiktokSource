package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769302si;
import com.ss.android.ugc.aweme.im.IMProxy;

/* loaded from: classes12.dex */
public final class SwitchRecentDelMsgRegistry extends AbstractC769302si {
    public static volatile SwitchRecentDelMsgRegistry LJFF;
    public final String LIZLLL = "switch_recent_delete_msg";
    public final String LJ = "switch_recent_delete_msg";

    public static SwitchRecentDelMsgRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchRecentDelMsgRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchRecentDelMsgRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return "最近删除的聊天记录";
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (IMProxy.get().getExperimentService().LJIJJ() && !IMProxy.get().isImReduction()) {
            return true;
        }
        return false;
    }
}
