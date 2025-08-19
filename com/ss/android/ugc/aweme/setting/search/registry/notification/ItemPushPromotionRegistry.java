package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768402sZ;
import X.C03BS;
import X.C768902se;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushPromotionRegistry extends AbstractC768402sZ {
    public static volatile ItemPushPromotionRegistry LJFF;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushPromotionRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushPromotionRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushPromotionRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C768902se.LIZ();
    }

    public ItemPushPromotionRegistry() {
        String sectionTitle = C03BS.LIZ(R.string.__res_0x7f117f4b);
        String title = C03BS.LIZ(R.string.__res_0x7f117d22);
        Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_push_promotion";
        this.LIZJ = "activity_push";
        this.LIZLLL = sectionTitle;
        this.LJ = title;
    }
}
