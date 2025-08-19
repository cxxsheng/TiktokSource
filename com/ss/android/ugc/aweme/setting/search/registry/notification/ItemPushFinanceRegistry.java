package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC761002rN;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushFinanceRegistry extends AbstractC761002rN {
    public static volatile ItemPushFinanceRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemPushFinanceRegistry LJI() {
        if (LJFF == null) {
            synchronized (ItemPushFinanceRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ItemPushFinanceRegistry();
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

    public ItemPushFinanceRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d23);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_push_finance";
        this.LIZLLL = "finance_push";
        this.LJ = title;
    }
}
