package com.ss.android.ugc.aweme.homepage_lite;

import X.C18C3;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes40.dex */
public final class HomePageOptServiceImpl implements IHomePageOptService {
    public static final C18C3 Companion = new Object() { // from class: X.18C3
    };
    public boolean isPrintOpenOptPendant = true;
    public boolean isPrintOpenOptLuckyBag = true;

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public String getIconFrameNitaViewTag() {
        return "dylite_icon_frame_nita_view";
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public AbsGlobalNitaView getIconFrameNitaView() {
        return new AbsGlobalNitaView() { // from class: X.1BEM
            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d14b0};
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return R.style.__res_0x7f1200b0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "dylite_icon_frame_nita_view";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                return C934170aJA.LIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public boolean isOpenOptPendant() {
        if (this.isPrintOpenOptPendant) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isOpenOptPendant = ");
            sb.append(this);
            ALog.i("HomePageOptServiceImpl", StringBuilderCache.release(sb));
            this.isPrintOpenOptPendant = false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public boolean isOpenOptLuckyBag() {
        boolean z;
        DyliteHomePageOptLuckyBagExperiment.LIZ.getClass();
        if (((Boolean) DyliteHomePageOptLuckyBagExperiment.LIZJ.getValue()).booleanValue() == DyliteHomePageOptLuckyBagExperiment.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (this.isPrintOpenOptLuckyBag) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isOpenOptLuckyBag = ");
            sb.append(z);
            ALog.i("HomePageOptServiceImpl", StringBuilderCache.release(sb));
            this.isPrintOpenOptLuckyBag = false;
        }
        return z;
    }
}
