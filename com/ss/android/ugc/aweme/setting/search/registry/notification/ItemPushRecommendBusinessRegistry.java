package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC760902rM;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushRecommendBusinessRegistry extends AbstractC760902rM {
    public static volatile ItemPushRecommendBusinessRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushRecommendBusinessRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushRecommendBusinessRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushRecommendBusinessRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public ItemPushRecommendBusinessRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d27);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_push_recommend_business";
        this.LIZLLL = "recommend_business_push";
        this.LJ = title;
    }
}
