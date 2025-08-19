package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769302si;
import X.C03BS;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchRtcEnhanceRegistry extends AbstractC769302si {
    public static volatile SwitchRtcEnhanceRegistry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static SwitchRtcEnhanceRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchRtcEnhanceRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchRtcEnhanceRegistry();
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

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return XrtcProxyServiceImpl.LJJIJ().LJJIIJZLJL();
    }

    public SwitchRtcEnhanceRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117f5b);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "switch_rtc_enhance";
        this.LJ = title;
    }
}
