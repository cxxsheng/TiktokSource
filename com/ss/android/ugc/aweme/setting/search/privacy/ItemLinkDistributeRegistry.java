package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759302r6;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemLinkDistributeRegistry extends AbstractC759302r6 {
    public static volatile ItemLinkDistributeRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemLinkDistributeRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemLinkDistributeRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemLinkDistributeRegistry();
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

    public ItemLinkDistributeRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e21);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_link_distribute";
        this.LIZLLL = title;
    }
}
