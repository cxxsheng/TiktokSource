package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769302si;
import com.ss.android.ugc.aweme.im.IMProxy;

/* loaded from: classes12.dex */
public final class SwitchSendMsgNlRegistry extends AbstractC769302si {
    public static volatile SwitchSendMsgNlRegistry LJFF;
    public final String LIZLLL = "switch_send_msg_nl";
    public final String LJ = "switch_send_msg_nl";

    public static SwitchSendMsgNlRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchSendMsgNlRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchSendMsgNlRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return IMProxy.get().getExperimentService().LJJJJ();
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (IMProxy.get().getExperimentService().LJJL() && !IMProxy.get().isImReduction()) {
            return true;
        }
        return false;
    }
}
