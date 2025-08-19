package com.ss.android.ugc.aweme.setting.search.registry.player;

import X.C034G;
import X.C03BS;
import X.C1683230tnK;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes12.dex */
public final class PadMsgPipRegistry extends C034G {
    public static volatile PadMsgPipRegistry LIZLLL;
    public final String LIZJ = "pad_msg_pip";

    public static PadMsgPipRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (PadMsgPipRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PadMsgPipRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C034G, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C1683230tnK.LIZIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C03BS.LIZ(R.string.__res_0x7f117d96);
    }
}
