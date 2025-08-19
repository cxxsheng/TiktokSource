package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import X.C8386039h;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchFeedProductCardSiyuRegistry extends AbstractC761502rS {
    public static volatile SwitchFeedProductCardSiyuRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchFeedProductCardSiyuRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchFeedProductCardSiyuRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchFeedProductCardSiyuRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C8386039h.LIZIZ() != -1) {
            return true;
        }
        return false;
    }

    public SwitchFeedProductCardSiyuRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117cb4);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_feed_product_card_siyu";
        this.LIZLLL = title;
    }
}
