package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AnonymousClass0354;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemFollowPageRegistry extends AnonymousClass0354 {
    public static volatile ItemFollowPageRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemFollowPageRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemFollowPageRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemFollowPageRegistry();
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

    public ItemFollowPageRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117cbb);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_follow_page";
        this.LIZJ = "follow_tab_yellow_point";
        this.LIZLLL = title;
    }
}
