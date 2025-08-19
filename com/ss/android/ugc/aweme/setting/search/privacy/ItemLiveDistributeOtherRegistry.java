package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759302r6;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemLiveDistributeOtherRegistry extends AbstractC759302r6 {
    public static volatile ItemLiveDistributeOtherRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemLiveDistributeOtherRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemLiveDistributeOtherRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemLiveDistributeOtherRegistry();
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

    public ItemLiveDistributeOtherRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e23);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_live_distribute_other";
        this.LIZLLL = title;
    }
}
