package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AnonymousClass0354;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemTopBannerNoticeRegistry extends AnonymousClass0354 {
    public static volatile ItemTopBannerNoticeRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemTopBannerNoticeRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemTopBannerNoticeRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemTopBannerNoticeRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemTopBannerNoticeRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117f78);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_top_banner_notice";
        this.LIZJ = "when_to_push";
        this.LIZLLL = title;
    }
}
